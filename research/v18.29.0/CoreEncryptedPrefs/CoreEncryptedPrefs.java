package defpackage;

import android.app.Application;
import com.nextbillion.tesseract.storage.prefs.UserPreferencesManager;
import com.tencent.mmkv.MMKV;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes.dex */
public final class oh8 extends w93 {
    public final UserPreferencesManager f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public oh8(Application application, UserPreferencesManager userPreferencesManager) {
        Class cls;
        String str;
        Boolean boolValueOf;
        String strI;
        String strI2;
        super(application, "core_encrypted_storage");
        userPreferencesManager.getClass();
        application.getClass();
        this.f = userPreferencesManager;
        twk twkVar = twk.TWO_FA_SESSION_ID;
        boolean zF = f("2FA_SESSION_ID", twkVar);
        Class cls2 = Boolean.TYPE;
        Class cls3 = Double.TYPE;
        Class cls4 = Float.TYPE;
        Class cls5 = Long.TYPE;
        Class cls6 = Integer.TYPE;
        if (zF) {
            y830 y830Var = t830.a;
            asn asnVarB = y830Var.b(String.class);
            str = "null cannot be cast to non-null type kotlin.String";
            if (asnVarB.equals(y830Var.b(cls6))) {
                strI2 = (String) Integer.valueOf(c().g(0, "2FA_SESSION_ID"));
                cls = cls6;
            } else if (asnVarB.equals(y830Var.b(cls5))) {
                cls = cls6;
                strI2 = (String) Long.valueOf(c().h(0L, "2FA_SESSION_ID"));
            } else {
                cls = cls6;
                if (asnVarB.equals(y830Var.b(cls4))) {
                    strI2 = (String) Float.valueOf(c().f("2FA_SESSION_ID", 0.0f));
                } else if (asnVarB.equals(y830Var.b(cls3))) {
                    strI2 = (String) Double.valueOf(c().e("2FA_SESSION_ID", 0.0d));
                } else if (asnVarB.equals(y830Var.b(cls2))) {
                    strI2 = (String) Boolean.valueOf(c().c("2FA_SESSION_ID", false));
                } else if (asnVarB.equals(y830Var.b(String.class))) {
                    strI2 = c().i("2FA_SESSION_ID", "");
                    if (strI2 == null) {
                        ron.t(str);
                        throw null;
                    }
                } else {
                    if (!asnVarB.equals(y830Var.b(byte[].class))) {
                        throw new smx("No implementation found");
                    }
                    MMKV mmkvC = c();
                    byte[] bArr = "" instanceof byte[] ? (byte[]) "" : null;
                    strI2 = (String) mmkvC.d("2FA_SESSION_ID", bArr == null ? new byte[0] : bArr);
                }
            }
            userPreferencesManager.putString(twkVar, strI2);
        } else {
            cls = cls6;
            str = "null cannot be cast to non-null type kotlin.String";
        }
        twk twkVar2 = twk.STORAGE_SECRET_RN_KEY;
        if (f("STORAGE_SECRET_RN_KEY", twkVar2)) {
            y830 y830Var2 = t830.a;
            asn asnVarB2 = y830Var2.b(String.class);
            Class cls7 = cls;
            if (asnVarB2.equals(y830Var2.b(cls7))) {
                strI = (String) Integer.valueOf(c().g(0, "STORAGE_SECRET_RN_KEY"));
                cls = cls7;
            } else if (asnVarB2.equals(y830Var2.b(cls5))) {
                cls = cls7;
                strI = (String) Long.valueOf(c().h(0L, "STORAGE_SECRET_RN_KEY"));
            } else {
                cls = cls7;
                if (asnVarB2.equals(y830Var2.b(cls4))) {
                    strI = (String) Float.valueOf(c().f("STORAGE_SECRET_RN_KEY", 0.0f));
                } else if (asnVarB2.equals(y830Var2.b(cls3))) {
                    strI = (String) Double.valueOf(c().e("STORAGE_SECRET_RN_KEY", 0.0d));
                } else if (asnVarB2.equals(y830Var2.b(cls2))) {
                    strI = (String) Boolean.valueOf(c().c("STORAGE_SECRET_RN_KEY", false));
                } else if (asnVarB2.equals(y830Var2.b(String.class))) {
                    strI = c().i("STORAGE_SECRET_RN_KEY", "");
                    if (strI == null) {
                        ron.t(str);
                        throw null;
                    }
                } else {
                    if (!asnVarB2.equals(y830Var2.b(byte[].class))) {
                        throw new smx("No implementation found");
                    }
                    MMKV mmkvC2 = c();
                    byte[] bArr2 = "" instanceof byte[] ? (byte[]) "" : null;
                    strI = (String) mmkvC2.d("STORAGE_SECRET_RN_KEY", bArr2 == null ? new byte[0] : bArr2);
                }
            }
            userPreferencesManager.putString(twkVar2, strI);
        }
        twk twkVar3 = twk.ROOTED_DEVICE_ENABLED;
        if (f("ROOTED_DEVICE_ENABLED", twkVar3)) {
            Object obj = Boolean.FALSE;
            y830 y830Var3 = t830.a;
            asn asnVarB3 = y830Var3.b(Boolean.class);
            if (asnVarB3.equals(y830Var3.b(cls))) {
                boolValueOf = (Boolean) Integer.valueOf(c().g(0, "ROOTED_DEVICE_ENABLED"));
            } else if (asnVarB3.equals(y830Var3.b(cls5))) {
                boolValueOf = (Boolean) Long.valueOf(c().h(0L, "ROOTED_DEVICE_ENABLED"));
            } else if (asnVarB3.equals(y830Var3.b(cls4))) {
                boolValueOf = (Boolean) Float.valueOf(c().f("ROOTED_DEVICE_ENABLED", 0.0f));
            } else if (asnVarB3.equals(y830Var3.b(cls3))) {
                boolValueOf = (Boolean) Double.valueOf(c().e("ROOTED_DEVICE_ENABLED", 0.0d));
            } else if (asnVarB3.equals(y830Var3.b(cls2))) {
                boolValueOf = Boolean.valueOf(c().c("ROOTED_DEVICE_ENABLED", false));
            } else if (asnVarB3.equals(y830Var3.b(String.class))) {
                Object objI = c().i("ROOTED_DEVICE_ENABLED", "");
                if (objI == null) {
                    ron.t("null cannot be cast to non-null type kotlin.Boolean");
                    throw null;
                }
                boolValueOf = (Boolean) objI;
            } else {
                if (!asnVarB3.equals(y830Var3.b(byte[].class))) {
                    throw new smx("No implementation found");
                }
                MMKV mmkvC3 = c();
                byte[] bArr3 = obj instanceof byte[] ? (byte[]) obj : null;
                boolValueOf = (Boolean) mmkvC3.d("ROOTED_DEVICE_ENABLED", bArr3 == null ? new byte[0] : bArr3);
            }
            userPreferencesManager.putBoolean(twkVar3, boolValueOf.booleanValue());
        }
    }

    public final String e() {
        return this.f.getString(twk.TWO_FA_SESSION_ID, "");
    }

    public final boolean f(String str, twk twkVar) {
        return !this.f.contains(twkVar) && c().contains(str);
    }

    public final boolean g() {
        return this.f.getBoolean(twk.ROOTED_DEVICE_ENABLED, false);
    }
}
