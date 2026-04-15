package co.hyperverge.hypersnapsdk.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import ct2.Closeable;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.conscrypt.BuildConfig;
import org.jetbrains.annotations.NotNull;
import rs2.Result2;
import rs2.Result3;

/* JADX INFO: compiled from: RootChecker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m152630d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, m152631d2 = {"Lco/hyperverge/hypersnapsdk/utils/RootChecker;", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isDeviceRooted", BuildConfig.FLAVOR, "isDeviceRooted$hypersnapsdk_release", "()Z", "checkRootFiles", "checkRootPackages", "checkSUExist", "checkTestKeys", "Companion", "hypersnapsdk_release"}, m152632k = 1, m152633mv = {1, 8, 0}, m152635xi = 48)
public final class RootChecker {
    private static final Charset UTF_8 = Charset.forName("UTF-8");

    @NotNull
    private static final String[] rootFiles = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"};

    @NotNull
    private static final String[] rootPackages = {"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"};

    @NotNull
    private final Context context;

    public RootChecker(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final boolean checkRootFiles() {
        for (String str : rootFiles) {
            try {
                Result2.Companion companion = Result2.INSTANCE;
            } catch (Throwable th3) {
                Result2.Companion companion2 = Result2.INSTANCE;
                Result2.m203584b(Result3.m203593a(th3));
            }
            if (new File(str).exists()) {
                return true;
            }
            Result2.m203584b(Unit.f141471a);
        }
        return false;
    }

    private final boolean checkRootPackages() {
        PackageManager packageManager = this.context.getPackageManager();
        if (packageManager != null) {
            for (String str : rootPackages) {
                try {
                    packageManager.getPackageInfo(str, 0);
                    return true;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        return false;
    }

    private final boolean checkSUExist() throws Throwable {
        Process processExec;
        Process process = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
        } catch (Exception unused) {
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), UTF_8));
            try {
                boolean z13 = bufferedReader.readLine() != null;
                Closeable.m105940a(bufferedReader, null);
                processExec.destroy();
                return z13;
            } finally {
            }
        } catch (Exception unused2) {
            process = processExec;
            if (process != null) {
                process.destroy();
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
            process = processExec;
            if (process != null) {
                process.destroy();
            }
            throw th;
        }
    }

    private final boolean checkTestKeys() {
        String str = Build.TAGS;
        return str != null && StringsKt.m154602i0(str, "test-keys", false, 2, null);
    }

    public final boolean isDeviceRooted$hypersnapsdk_release() {
        return checkTestKeys() || checkRootFiles() || checkSUExist() || checkRootPackages();
    }
}
