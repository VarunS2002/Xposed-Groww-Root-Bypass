package defpackage;

import android.app.Application;
import android.os.Build;
import com.groww.ems.GobblerRootedDeviceDetected.GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes.dex */
public final class f040 {
    public final q7l a;
    public final jtz b;
    public final fx0 c;
    public final rni d;
    public final oh8 e;
    public final Application f;

    public f040(q7l q7lVar, jtz jtzVar, fx0 fx0Var, rni rniVar, oh8 oh8Var, Application application) {
        q7lVar.getClass();
        jtzVar.getClass();
        fx0Var.getClass();
        rniVar.getClass();
        oh8Var.getClass();
        application.getClass();
        this.a = q7lVar;
        this.b = jtzVar;
        this.c = fx0Var;
        this.d = rniVar;
        this.e = oh8Var;
        this.f = application;
    }

    public final boolean a() {
        boolean z = false;
        try {
            rz30 rz30Var = new rz30(this.f.getApplicationContext());
            if (!rz30Var.g()) {
                return false;
            }
            z = true;
            this.e.f.putBoolean(twk.ROOTED_DEVICE_ENABLED, true);
            c(rz30Var);
            return true;
        } catch (Exception e) {
            u1b0.a.e(e);
            return z;
        }
    }

    public final boolean b() {
        Object objF;
        List excludedDeviceIds;
        if (this.e.g()) {
            di8 di8Var = di8.BlockRootedDevice;
            y830 y830Var = t830.a;
            asn asnVarB = y830Var.b(qr3.class);
            if (asnVarB.equals(y830Var.b(String.class)) || asnVarB.equals(y830Var.b(Boolean.TYPE)) || asnVarB.equals(y830Var.b(Integer.TYPE)) || asnVarB.equals(y830Var.b(Float.TYPE)) || asnVarB.equals(y830Var.b(Double.TYPE))) {
                Object defValue = di8Var.getDefValue();
                if (defValue != null) {
                    objF = (qr3) defValue;
                } else {
                    ron.t("null cannot be cast to non-null type com.nextbillion.groww.network.hoist.models.BlockedRootedDeviceConfig");
                }
            } else {
                String featureName = di8Var.getFeatureName();
                Object defValue2 = di8Var.getDefValue();
                if (defValue2 == null) {
                    ron.t("null cannot be cast to non-null type com.nextbillion.groww.network.hoist.models.BlockedRootedDeviceConfig");
                    return false;
                }
                objF = q7l.f(this.a, featureName, (qr3) defValue2, qr3.class);
            }
            qr3 qr3Var = (qr3) objF;
            if (qr3Var.getBlockRootedDevice() && ((excludedDeviceIds = qr3Var.getExcludedDeviceIds()) == null || !excludedDeviceIds.contains(this.b.t()))) {
                return true;
            }
        }
        return false;
    }

    public final void c(rz30 rz30Var) {
        fx0.h(this.c, "Login", "RootedDeviceDetected", null, 12);
        hfj hfjVarNewBuilder = GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected.newBuilder();
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setEventCategory("Login");
        boolean zF = rz30Var.f(new ArrayList(Arrays.asList(zke0.a)));
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setRootManagementAppsDetected(zF);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(zke0.b));
        boolean zF2 = rz30Var.f(arrayList);
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setPotentiallyDangerousAppsDetected(zF2);
        boolean zA = rz30.a("su");
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setBinarySuDetected(zA);
        boolean zB = rz30.b();
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setDangerousPropsDetected(zB);
        boolean zC = rz30.c();
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setRwPathsDetected(zC);
        String str = Build.TAGS;
        boolean z = str != null && str.contains("test-keys");
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setTestKeysDetected(z);
        boolean zE = rz30.e();
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setSuExists(zE);
        boolean zD = rz30.d();
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setRootNativeDetected(zD);
        boolean zA2 = rz30.a("magisk");
        hfjVarNewBuilder.c();
        ((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.b).setMagiskBinaryDetected(zA2);
        this.d.a((GobblerRootedDeviceDetectedOuterClass$GobblerRootedDeviceDetected) hfjVarNewBuilder.a());
    }
}
