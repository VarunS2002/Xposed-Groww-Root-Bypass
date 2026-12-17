package defpackage;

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
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes.dex */
public final class rz30 {
    public final Context a;

    public rz30(Context context) {
        this.a = context;
    }

    public static boolean a(String str) {
        boolean z = false;
        for (String str2 : zke0.A()) {
            String strN = ko8.n(str2, str);
            if (new File(str2, str).exists()) {
                mzt.M(strN.concat(" binary detected!"));
                z = true;
            }
        }
        return z;
    }

    public static boolean b() {
        HashMap map = new HashMap();
        map.put("ro.debuggable", "1");
        map.put("ro.secure", "0");
        String[] strArrSplit = null;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
            if (inputStream != null) {
                strArrSplit = new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
            }
        } catch (IOException | NoSuchElementException e) {
            mzt.s(e);
        }
        if (strArrSplit == null) {
            return false;
        }
        boolean z = false;
        for (String str : strArrSplit) {
            for (String str2 : map.keySet()) {
                if (str.contains(str2)) {
                    String strN = l4q.n("[", (String) map.get(str2), "]");
                    if (str.contains(strN)) {
                        mzt.M(str2 + " = " + strN + " detected!");
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static boolean c() {
        String[] strArrSplit = null;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("mount").getInputStream();
            if (inputStream != null) {
                strArrSplit = new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
            }
        } catch (IOException | NoSuchElementException e) {
            mzt.s(e);
        }
        if (strArrSplit == null) {
            return false;
        }
        boolean z = false;
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split(" ");
            if (strArrSplit2.length < 6) {
                mzt.r("Error formatting mount line: ".concat(str));
            } else {
                String str2 = strArrSplit2[2];
                String strReplace = strArrSplit2[5];
                String[] strArr = zke0.e;
                for (int i = 0; i < 7; i++) {
                    String str3 = strArr[i];
                    if (str2.equalsIgnoreCase(str3)) {
                        strReplace = strReplace.replace("(", "").replace(")", "");
                        for (String str4 : strReplace.split(",")) {
                            if (str4.equalsIgnoreCase("rw")) {
                                mzt.M(str3 + " path is mounted with rw permissions! " + str);
                                z = true;
                                break;
                            }
                        }
                    }
                }
            }
        }
        return z;
    }

    public static boolean d() {
        if (!RootBeerNative.a) {
            mzt.r("We could not load the native library to test for root");
            return false;
        }
        String[] strArrA = zke0.A();
        int length = strArrA.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = ik40.p(new StringBuilder(), strArrA[i], "su");
        }
        RootBeerNative rootBeerNative = new RootBeerNative();
        try {
            rootBeerNative.setLogDebugMessages(true);
            return rootBeerNative.checkForRoot(strArr) > 0;
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static boolean e() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            boolean z = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
            processExec.destroy();
            return z;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    public final boolean f(ArrayList arrayList) {
        PackageManager packageManager = this.a.getPackageManager();
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                mzt.r(str + " ROOT management app detected!");
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z;
    }

    public final boolean g() {
        if (f(new ArrayList(Arrays.asList(zke0.a)))) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(zke0.b));
        if (f(arrayList) || a("su") || b() || c()) {
            return true;
        }
        String str = Build.TAGS;
        return (str != null && str.contains("test-keys")) || e() || d() || a("magisk");
    }
}
