package ol2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.scottyab.rootbeer.RootBeerNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import org.conscrypt.BuildConfig;
import pl2.QLog;

/* JADX INFO: renamed from: ol2.b, reason: use source file name */
/* JADX INFO: compiled from: RootBeer.java */
/* JADX INFO: loaded from: classes.dex */
public class RootBeer {

    /* JADX INFO: renamed from: a */
    private final Context f167469a;

    /* JADX INFO: renamed from: b */
    private boolean f167470b = true;

    public RootBeer(Context context) {
        this.f167469a = context;
    }

    /* JADX INFO: renamed from: p */
    private boolean m176117p(List<String> list) {
        PackageManager packageManager = this.f167469a.getPackageManager();
        boolean z13 = false;
        for (String str : list) {
            try {
                packageManager.getPackageInfo(str, 0);
                QLog.m182135b(str + " ROOT management app detected!");
                z13 = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z13;
    }

    /* JADX INFO: renamed from: r */
    private String[] m176118r() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec("mount").getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
        } catch (IOException | NoSuchElementException e13) {
            QLog.m182134a(e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private String[] m176119s() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
        } catch (IOException | NoSuchElementException e13) {
            QLog.m182134a(e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m176120a() {
        return new RootBeerNative().m103802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m176121b(String str) {
        boolean z13 = false;
        for (String str2 : Const.m176116a()) {
            String str3 = str2 + str;
            if (new File(str2, str).exists()) {
                QLog.m182139f(str3 + " binary detected!");
                z13 = true;
            }
        }
        return z13;
    }

    /* JADX INFO: renamed from: c */
    public boolean m176122c() {
        HashMap map = new HashMap();
        map.put("ro.debuggable", "1");
        map.put("ro.secure", "0");
        String[] strArrM176119s = m176119s();
        if (strArrM176119s == null) {
            return false;
        }
        boolean z13 = false;
        for (String str : strArrM176119s) {
            for (String str2 : map.keySet()) {
                if (str.contains(str2)) {
                    String str3 = "[" + ((String) map.get(str2)) + "]";
                    if (str.contains(str3)) {
                        QLog.m182139f(str2 + " = " + str3 + " detected!");
                        z13 = true;
                    }
                }
            }
        }
        return z13;
    }

    /* JADX INFO: renamed from: d */
    public boolean m176123d() {
        return m176121b("magisk");
    }

    /* JADX INFO: renamed from: e */
    public boolean m176124e() {
        try {
            new RootBeerNative().setLogDebugMessages(this.f167470b);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m176125f() {
        String[] strArrM176118r = m176118r();
        int i13 = 0;
        if (strArrM176118r == null) {
            return false;
        }
        int length = strArrM176118r.length;
        int i14 = 0;
        boolean z13 = false;
        while (i14 < length) {
            String str = strArrM176118r[i14];
            String[] strArrSplit = str.split(" ");
            if (strArrSplit.length < 6) {
                QLog.m182135b("Error formatting mount line: " + str);
            } else {
                String str2 = strArrSplit[2];
                String strReplace = strArrSplit[5];
                String[] strArr = Const.f167468e;
                int length2 = strArr.length;
                int i15 = i13;
                while (i15 < length2) {
                    String str3 = strArr[i15];
                    if (str2.equalsIgnoreCase(str3)) {
                        strReplace = strReplace.replace("(", BuildConfig.FLAVOR).replace(")", BuildConfig.FLAVOR);
                        String[] strArrSplit2 = strReplace.split(",");
                        int length3 = strArrSplit2.length;
                        int i16 = i13;
                        while (true) {
                            if (i16 >= length3) {
                                break;
                            }
                            if (strArrSplit2[i16].equalsIgnoreCase("rw")) {
                                QLog.m182139f(str3 + " path is mounted with rw permissions! " + str);
                                z13 = true;
                                break;
                            }
                            i16++;
                        }
                    }
                    i15++;
                    i13 = 0;
                }
            }
            i14++;
            i13 = 0;
        }
        return z13;
    }

    /* JADX INFO: renamed from: g */
    public boolean m176126g() {
        if (!m176120a()) {
            QLog.m182135b("We could not load the native library to test for root");
            return false;
        }
        String[] strArrM176116a = Const.m176116a();
        int length = strArrM176116a.length;
        String[] strArr = new String[length];
        for (int i13 = 0; i13 < length; i13++) {
            strArr[i13] = strArrM176116a[i13] + "su";
        }
        RootBeerNative rootBeerNative = new RootBeerNative();
        try {
            rootBeerNative.setLogDebugMessages(this.f167470b);
        } catch (UnsatisfiedLinkError unused) {
        }
        return rootBeerNative.checkForRoot(strArr) > 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m176127h() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            boolean z13 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
            processExec.destroy();
            return z13;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m176128i() {
        return m176129j(null);
    }

    /* JADX INFO: renamed from: j */
    public boolean m176129j(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(Const.f167465b));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m176117p(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public boolean m176130k() {
        if (m176131l(null)) {
            return true;
        }
        return m176120a() && !m176124e();
    }

    /* JADX INFO: renamed from: l */
    public boolean m176131l(String[] strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(Const.f167466c));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m176117p(arrayList);
    }

    /* JADX INFO: renamed from: m */
    public boolean m176132m() {
        return m176133n(null);
    }

    /* JADX INFO: renamed from: n */
    public boolean m176133n(String[] strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(Const.f167464a));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m176117p(arrayList);
    }

    /* JADX INFO: renamed from: o */
    public boolean m176134o() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* JADX INFO: renamed from: q */
    public boolean m176135q() {
        return m176132m() || m176128i() || m176121b("su") || m176122c() || m176125f() || m176134o() || m176127h() || m176126g() || m176123d();
    }
}
