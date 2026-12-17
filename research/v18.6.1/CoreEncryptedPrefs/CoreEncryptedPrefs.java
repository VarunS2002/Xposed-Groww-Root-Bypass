package p392hw;

import android.app.Application;
import com.nextbillion.tesseract.storage.prefs.UserPreferencesManager;
import com.tencent.mmkv.MMKV;
import ht2.Reflection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.conscrypt.BuildConfig;
import org.jetbrains.annotations.NotNull;
import rs2.Standard;

/* JADX INFO: renamed from: hw.e, reason: use source file name */
/* JADX INFO: compiled from: CoreEncryptedPrefs.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m152630d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0014J\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, m152631d2 = {"Lhw/e;", "Lhw/c;", "Lcom/nextbillion/tesseract/storage/prefs/UserPreferencesManager;", "Lhw/k;", "userPreferencesManager", "Landroid/app/Application;", "application", "<init>", "(Lcom/nextbillion/tesseract/storage/prefs/UserPreferencesManager;Landroid/app/Application;)V", BuildConfig.FLAVOR, "n", "()V", BuildConfig.FLAVOR, "oldKey", "newKey", BuildConfig.FLAVOR, "l", "(Ljava/lang/String;Lhw/k;)Z", "sessionId", "o", "(Ljava/lang/String;)V", "i", "()Ljava/lang/String;", "j", "natsAuth", "p", "k", "q", "m", "()Z", "isRooted", "r", "(Z)V", "g", "Lcom/nextbillion/tesseract/storage/prefs/UserPreferencesManager;", "h", "a", "core_prodRelease"}, m152632k = 1, m152633mv = {2, 2, 0}, m152635xi = 48)
public final class CoreEncryptedPrefs extends BaseEncryptedStorage {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreEncryptedPrefs(@NotNull UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager, @NotNull Application application) {
        super("core_encrypted_storage", application);
        Intrinsics.checkNotNullParameter(userPreferencesManager, "userPreferencesManager");
        Intrinsics.checkNotNullParameter(application, "application");
        this.userPreferencesManager = userPreferencesManager;
        m135736n();
    }

    /* JADX INFO: renamed from: l */
    private final boolean m135735l(String oldKey, GrowwUserPreferencesKey newKey) {
        return !this.userPreferencesManager.contains(newKey) && m135724f(oldKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    private final void m135736n() {
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        Boolean boolValueOf;
        String strM104130j;
        String strM104130j2;
        String strM104130j3;
        GrowwUserPreferencesKey growwUserPreferencesKey = GrowwUserPreferencesKey.TWO_FA_SESSION_ID;
        boolean zM135735l = m135735l("2FA_SESSION_ID", growwUserPreferencesKey);
        Class cls5 = Boolean.TYPE;
        Class cls6 = Double.TYPE;
        Class cls7 = Float.TYPE;
        Class cls8 = Long.TYPE;
        Class cls9 = Integer.TYPE;
        if (zM135735l) {
            UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager = this.userPreferencesManager;
            KClass kClassM135353b = Reflection.m135353b(String.class);
            if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls9))) {
                strM104130j3 = (String) Integer.valueOf(m135725g().m104128h("2FA_SESSION_ID", 0));
                cls = byte[].class;
                cls2 = cls5;
            } else if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls8))) {
                cls = byte[].class;
                cls2 = cls5;
                strM104130j3 = (String) Long.valueOf(m135725g().m104129i("2FA_SESSION_ID", 0L));
            } else {
                cls = byte[].class;
                cls2 = cls5;
                if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls7))) {
                    strM104130j3 = (String) Float.valueOf(m135725g().m104127g("2FA_SESSION_ID", 0.0f));
                } else {
                    if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls6))) {
                        cls3 = String.class;
                        cls4 = cls6;
                        strM104130j3 = (String) Double.valueOf(m135725g().m104126f("2FA_SESSION_ID", 0.0d));
                    } else {
                        cls3 = String.class;
                        cls4 = cls6;
                        if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls2))) {
                            strM104130j3 = (String) Boolean.valueOf(m135725g().m104124d("2FA_SESSION_ID", false));
                        } else if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls3))) {
                            strM104130j3 = m135725g().m104130j("2FA_SESSION_ID", BuildConfig.FLAVOR);
                            if (strM104130j3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else {
                            if (!Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(cls))) {
                                throw new Standard("No implementation found");
                            }
                            MMKV mmkvM135725g = m135725g();
                            byte[] bArr = BuildConfig.FLAVOR instanceof byte[] ? (byte[]) BuildConfig.FLAVOR : null;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            byte[] bArrM104125e = mmkvM135725g.m104125e("2FA_SESSION_ID", bArr);
                            if (bArrM104125e == 0) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strM104130j3 = (String) bArrM104125e;
                        }
                    }
                    userPreferencesManager.putString(growwUserPreferencesKey, strM104130j3);
                }
            }
            cls3 = String.class;
            cls4 = cls6;
            userPreferencesManager.putString(growwUserPreferencesKey, strM104130j3);
        } else {
            cls = byte[].class;
            cls2 = cls5;
            cls3 = String.class;
            cls4 = cls6;
        }
        GrowwUserPreferencesKey growwUserPreferencesKey2 = GrowwUserPreferencesKey.STORAGE_SECRET_RN_KEY;
        if (m135735l("STORAGE_SECRET_RN_KEY", growwUserPreferencesKey2)) {
            UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager2 = this.userPreferencesManager;
            KClass kClassM135353b2 = Reflection.m135353b(cls3);
            if (Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls9))) {
                strM104130j2 = (String) Integer.valueOf(m135725g().m104128h("STORAGE_SECRET_RN_KEY", 0));
            } else if (Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls8))) {
                strM104130j2 = (String) Long.valueOf(m135725g().m104129i("STORAGE_SECRET_RN_KEY", 0L));
            } else if (Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls7))) {
                strM104130j2 = (String) Float.valueOf(m135725g().m104127g("STORAGE_SECRET_RN_KEY", 0.0f));
            } else if (Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls4))) {
                strM104130j2 = (String) Double.valueOf(m135725g().m104126f("STORAGE_SECRET_RN_KEY", 0.0d));
            } else if (Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls2))) {
                strM104130j2 = (String) Boolean.valueOf(m135725g().m104124d("STORAGE_SECRET_RN_KEY", false));
            } else if (Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls3))) {
                strM104130j2 = m135725g().m104130j("STORAGE_SECRET_RN_KEY", BuildConfig.FLAVOR);
                if (strM104130j2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                if (!Intrinsics.m153104g(kClassM135353b2, Reflection.m135353b(cls))) {
                    throw new Standard("No implementation found");
                }
                MMKV mmkvM135725g2 = m135725g();
                byte[] bArr2 = BuildConfig.FLAVOR instanceof byte[] ? (byte[]) BuildConfig.FLAVOR : null;
                if (bArr2 == null) {
                    bArr2 = new byte[0];
                }
                byte[] bArrM104125e2 = mmkvM135725g2.m104125e("STORAGE_SECRET_RN_KEY", bArr2);
                if (bArrM104125e2 == 0) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strM104130j2 = (String) bArrM104125e2;
            }
            userPreferencesManager2.putString(growwUserPreferencesKey2, strM104130j2);
        }
        GrowwUserPreferencesKey growwUserPreferencesKey3 = GrowwUserPreferencesKey.NATS_AUTH;
        if (m135735l("NATS_AUTH", growwUserPreferencesKey3)) {
            UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager3 = this.userPreferencesManager;
            KClass kClassM135353b3 = Reflection.m135353b(cls3);
            if (Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls9))) {
                strM104130j = (String) Integer.valueOf(m135725g().m104128h("NATS_AUTH", 0));
            } else if (Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls8))) {
                strM104130j = (String) Long.valueOf(m135725g().m104129i("NATS_AUTH", 0L));
            } else if (Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls7))) {
                strM104130j = (String) Float.valueOf(m135725g().m104127g("NATS_AUTH", 0.0f));
            } else if (Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls4))) {
                strM104130j = (String) Double.valueOf(m135725g().m104126f("NATS_AUTH", 0.0d));
            } else if (Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls2))) {
                strM104130j = (String) Boolean.valueOf(m135725g().m104124d("NATS_AUTH", false));
            } else if (Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls3))) {
                strM104130j = m135725g().m104130j("NATS_AUTH", BuildConfig.FLAVOR);
                if (strM104130j == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                if (!Intrinsics.m153104g(kClassM135353b3, Reflection.m135353b(cls))) {
                    throw new Standard("No implementation found");
                }
                MMKV mmkvM135725g3 = m135725g();
                byte[] bArr3 = BuildConfig.FLAVOR instanceof byte[] ? (byte[]) BuildConfig.FLAVOR : null;
                if (bArr3 == null) {
                    bArr3 = new byte[0];
                }
                byte[] bArrM104125e3 = mmkvM135725g3.m104125e("NATS_AUTH", bArr3);
                if (bArrM104125e3 == 0) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strM104130j = (String) bArrM104125e3;
            }
            userPreferencesManager3.putString(growwUserPreferencesKey3, strM104130j);
        }
        GrowwUserPreferencesKey growwUserPreferencesKey4 = GrowwUserPreferencesKey.ROOTED_DEVICE_ENABLED;
        if (m135735l("ROOTED_DEVICE_ENABLED", growwUserPreferencesKey4)) {
            UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager4 = this.userPreferencesManager;
            Object obj = Boolean.FALSE;
            KClass kClassM135353b4 = Reflection.m135353b(Boolean.class);
            if (Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls9))) {
                boolValueOf = (Boolean) Integer.valueOf(m135725g().m104128h("ROOTED_DEVICE_ENABLED", 0));
            } else if (Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls8))) {
                boolValueOf = (Boolean) Long.valueOf(m135725g().m104129i("ROOTED_DEVICE_ENABLED", 0L));
            } else if (Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls7))) {
                boolValueOf = (Boolean) Float.valueOf(m135725g().m104127g("ROOTED_DEVICE_ENABLED", 0.0f));
            } else if (Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls4))) {
                boolValueOf = (Boolean) Double.valueOf(m135725g().m104126f("ROOTED_DEVICE_ENABLED", 0.0d));
            } else if (Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls2))) {
                boolValueOf = Boolean.valueOf(m135725g().m104124d("ROOTED_DEVICE_ENABLED", false));
            } else if (Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls3))) {
                Object objM104130j = m135725g().m104130j("ROOTED_DEVICE_ENABLED", BuildConfig.FLAVOR);
                if (objM104130j == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
                boolValueOf = (Boolean) objM104130j;
            } else {
                if (!Intrinsics.m153104g(kClassM135353b4, Reflection.m135353b(cls))) {
                    throw new Standard("No implementation found");
                }
                MMKV mmkvM135725g4 = m135725g();
                byte[] bArr4 = obj instanceof byte[] ? (byte[]) obj : null;
                byte[] bArrM104125e4 = mmkvM135725g4.m104125e("ROOTED_DEVICE_ENABLED", bArr4 == null ? new byte[0] : bArr4);
                if (bArrM104125e4 == 0) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
                boolValueOf = (Boolean) bArrM104125e4;
            }
            userPreferencesManager4.putBoolean(growwUserPreferencesKey4, boolValueOf.booleanValue());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final String m135737i() {
        return this.userPreferencesManager.getString(GrowwUserPreferencesKey.TWO_FA_SESSION_ID, BuildConfig.FLAVOR);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final String m135738j() {
        return this.userPreferencesManager.getString(GrowwUserPreferencesKey.NATS_AUTH, BuildConfig.FLAVOR);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final String m135739k() {
        return this.userPreferencesManager.getString(GrowwUserPreferencesKey.NATS_AUTH_V2, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m135740m() {
        return this.userPreferencesManager.getBoolean(GrowwUserPreferencesKey.ROOTED_DEVICE_ENABLED, false);
    }

    /* JADX INFO: renamed from: o */
    public final void m135741o(String sessionId) {
        UserPreferencesManager<GrowwUserPreferencesKey> userPreferencesManager = this.userPreferencesManager;
        GrowwUserPreferencesKey growwUserPreferencesKey = GrowwUserPreferencesKey.TWO_FA_SESSION_ID;
        if (sessionId == null) {
            sessionId = BuildConfig.FLAVOR;
        }
        userPreferencesManager.putString(growwUserPreferencesKey, sessionId);
    }

    /* JADX INFO: renamed from: p */
    public final void m135742p(@NotNull String natsAuth) {
        Intrinsics.checkNotNullParameter(natsAuth, "natsAuth");
        this.userPreferencesManager.putString(GrowwUserPreferencesKey.NATS_AUTH, natsAuth);
    }

    /* JADX INFO: renamed from: q */
    public final void m135743q(@NotNull String natsAuth) {
        Intrinsics.checkNotNullParameter(natsAuth, "natsAuth");
        this.userPreferencesManager.putString(GrowwUserPreferencesKey.NATS_AUTH_V2, natsAuth);
    }

    /* JADX INFO: renamed from: r */
    public final void m135744r(boolean isRooted) {
        this.userPreferencesManager.putBoolean(GrowwUserPreferencesKey.ROOTED_DEVICE_ENABLED, isRooted);
    }
}
