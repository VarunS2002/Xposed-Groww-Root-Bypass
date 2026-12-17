package defpackage;

import com.groww.ems.GobblerUPIDebugEventOuterClass$GobblerUPIDebugEvent;
import com.nextbillion.groww.core.security.integrity.models.CustomAttributes;
import com.nextbillion.groww.core.security.integrity.models.PlayIntegrityResponse;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes.dex */
public final class l400 {
    public final b400 a;
    public final q7l b;
    public final wva c;
    public final rni d;
    public final a0l e;
    public final lka0 f;

    public l400(b400 b400Var, q7l q7lVar, wva wvaVar, rni rniVar, a0l a0lVar) {
        b400Var.getClass();
        q7lVar.getClass();
        wvaVar.getClass();
        rniVar.getClass();
        a0lVar.getClass();
        this.a = b400Var;
        this.b = q7lVar;
        this.c = wvaVar;
        this.d = rniVar;
        this.e = a0lVar;
        this.f = pqo.b(new nj1(this, 29));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(ic8 ic8Var) {
        j400 j400Var;
        String timestamp;
        String appRecognitionVerdict;
        String appLicensingVerdict;
        CustomAttributes customAttributes;
        String playProtectVerdict;
        CustomAttributes customAttributes2;
        List<String> deviceRecognitionVerdict;
        CustomAttributes customAttributes3;
        CustomAttributes customAttributes4;
        if (ic8Var instanceof j400) {
            j400Var = (j400) ic8Var;
            int i = j400Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                j400Var.h = i - Integer.MIN_VALUE;
            } else {
                j400Var = new j400(this, ic8Var);
            }
        } else {
            j400Var = new j400(this, ic8Var);
        }
        Object objA = j400Var.f;
        mk8 mk8Var = mk8.COROUTINE_SUSPENDED;
        int i2 = j400Var.h;
        lka0 lka0Var = this.f;
        if (i2 == 0) {
            pv2.G(objA);
            if (Intrinsics.g(((uva) lka0Var.getValue()).getIntegrityEnabled(), Boolean.TRUE)) {
                j400Var.h = 1;
                objA = this.a.a(j400Var);
                if (objA == mk8Var) {
                    return mk8Var;
                }
            }
            return zkm.a;
        }
        if (i2 != 1) {
            up30.s("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pv2.G(objA);
        PlayIntegrityResponse playIntegrityResponse = (PlayIntegrityResponse) objA;
        s1b0 s1b0Var = u1b0.a;
        Objects.toString(playIntegrityResponse);
        s1b0Var.getClass();
        dpj dpjVarNewBuilder = GobblerUPIDebugEventOuterClass$GobblerUPIDebugEvent.newBuilder();
        dpjVarNewBuilder.f("PlayIntegrityResponse");
        String str = "null";
        Object objValueOf = playIntegrityResponse != null ? Boolean.valueOf(playIntegrityResponse.isUserTrusted()) : "null";
        if (playIntegrityResponse == null || (timestamp = playIntegrityResponse.getTimestamp()) == null) {
            timestamp = "null";
        }
        if (playIntegrityResponse == null || (customAttributes4 = playIntegrityResponse.getCustomAttributes()) == null || (appRecognitionVerdict = customAttributes4.getAppRecognitionVerdict()) == null) {
            appRecognitionVerdict = "null";
        }
        if (playIntegrityResponse == null || (customAttributes3 = playIntegrityResponse.getCustomAttributes()) == null || (appLicensingVerdict = customAttributes3.getAppLicensingVerdict()) == null) {
            appLicensingVerdict = "null";
        }
        String strA0 = (playIntegrityResponse == null || (customAttributes2 = playIntegrityResponse.getCustomAttributes()) == null || (deviceRecognitionVerdict = customAttributes2.getDeviceRecognitionVerdict()) == null) ? "null" : CollectionsKt.a0(deviceRecognitionVerdict, "|", null, null, null, 62);
        if (playIntegrityResponse != null && (customAttributes = playIntegrityResponse.getCustomAttributes()) != null && (playProtectVerdict = customAttributes.getPlayProtectVerdict()) != null) {
            str = playProtectVerdict;
        }
        StringBuilder sb = new StringBuilder("isUserTrusted=");
        sb.append(objValueOf);
        sb.append(", timestamp=");
        sb.append(timestamp);
        sb.append(", appRecognitionVerdict=");
        ko8.C(sb, appRecognitionVerdict, ", appLicensingVerdict=", appLicensingVerdict, ", deviceRecognitionVerdict=");
        sb.append(strA0);
        sb.append(", playProtectVerdict=");
        sb.append(str);
        dpjVarNewBuilder.d(sb.toString());
        this.d.a(dpjVarNewBuilder.a());
        if (playIntegrityResponse != null && !playIntegrityResponse.isUserTrusted()) {
            CustomAttributes customAttributes5 = playIntegrityResponse.getCustomAttributes();
            blm blmVarA = ((uva) lka0Var.getValue()).getErrors();
            pm1 pm1Var = qm1.Companion;
            String appRecognitionVerdict2 = customAttributes5.getAppRecognitionVerdict();
            pm1Var.getClass();
            qm1 qm1VarA = pm1.a(appRecognitionVerdict2);
            pl1 pl1Var = ql1.Companion;
            String appLicensingVerdict2 = customAttributes5.getAppLicensingVerdict();
            pl1Var.getClass();
            ql1 ql1VarA = pl1.a(appLicensingVerdict2);
            m400 m400Var = n400.Companion;
            String playProtectVerdict2 = customAttributes5.getPlayProtectVerdict();
            m400Var.getClass();
            n400 n400VarA = m400.a(playProtectVerdict2);
            wwa wwaVar = xwa.Companion;
            List<String> deviceRecognitionVerdict2 = customAttributes5.getDeviceRecognitionVerdict();
            wwaVar.getClass();
            if (!wwa.a(deviceRecognitionVerdict2)) {
                return new pkm(blmVarA != null ? blmVarA.getDeviceUntrusted() : null);
            }
            if (qm1VarA == qm1.UNRECOGNIZED_VERSION) {
                return new xkm(blmVarA != null ? blmVarA.getUnrecognizedVersion() : null);
            }
            if (qm1VarA == qm1.UNEVALUATED) {
                return new okm(blmVarA != null ? blmVarA.getAppCheckFailed() : null);
            }
            if (ql1VarA == ql1.UNLICENSED) {
                return new wkm(blmVarA != null ? blmVarA.getUnlicensed() : null);
            }
            if (ql1VarA == ql1.UNEVALUATED) {
                return new skm(blmVarA != null ? blmVarA.getLicenseCheckFailed() : null);
            }
            if (n400VarA == n400.POSSIBLE_RISK) {
                return new tkm(blmVarA != null ? blmVarA.getPlayProtectOff() : null);
            }
            if (n400VarA == n400.MEDIUM_RISK || n400VarA == n400.HIGH_RISK) {
                return new qkm(blmVarA != null ? blmVarA.getHarmfulAppFound() : null);
            }
            return new rkm("Device verification failed.");
        }
        return zkm.a;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:126:0x020e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0219  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        if (r0 == r3) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.dlm r20, defpackage.ic8 r21) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l400.b(dlm, ic8):java.lang.Object");
    }
}
