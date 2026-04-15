package lb1;

import android.app.Application;
import com.groww.ems.GobblerRootedDeviceDetected.C10148xae9771cd;
import dy1.CoreHoistFeature;
import ey1.BlockedRootedDeviceConfig;
import ht2.Reflection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import l60.AnalyticsManager2;
import ol2.RootBeer;
import org.conscrypt.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p392hw.CoreEncryptedPrefs;
import p392hw.PermanentPreferences;
import p644qv.GobblerAnalytics3;
import p808wv.HoistConfigProvider3;
import ty2.Timber;

/* JADX INFO: renamed from: lb1.o */
/* JADX INFO: compiled from: RootedDeviceUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m152630d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m152631d2 = {"Llb1/o;", BuildConfig.FLAVOR, "Lwv/d;", "hoistConfigProvider", "Lhw/l;", "permanentPreferences", "Ll60/h;", "analyticsManager", "Lqv/a;", "gobblerAnalytics", "Lhw/e;", "coreEncryptedPrefs", "Landroid/app/Application;", "app", "<init>", "(Lwv/d;Lhw/l;Ll60/h;Lqv/a;Lhw/e;Landroid/app/Application;)V", "Lol2/b;", "rootBeer", BuildConfig.FLAVOR, "d", "(Lol2/b;)V", BuildConfig.FLAVOR, "b", "()Z", "a", "c", "Lwv/d;", "getHoistConfigProvider", "()Lwv/d;", "Lhw/l;", "getPermanentPreferences", "()Lhw/l;", "Ll60/h;", "getAnalyticsManager", "()Ll60/h;", "Lqv/a;", "getGobblerAnalytics", "()Lqv/a;", "e", "Lhw/e;", "getCoreEncryptedPrefs", "()Lhw/e;", "f", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "Groww-18.6.1_prodRelease"}, m152632k = 1, m152633mv = {2, 2, 0}, m152635xi = 48)
public final class RootedDeviceUtil {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final HoistConfigProvider3 hoistConfigProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final PermanentPreferences permanentPreferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final AnalyticsManager2 analyticsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final GobblerAnalytics3 gobblerAnalytics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final CoreEncryptedPrefs coreEncryptedPrefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Application app;

    public RootedDeviceUtil(@NotNull HoistConfigProvider3 hoistConfigProvider, @NotNull PermanentPreferences permanentPreferences, @NotNull AnalyticsManager2 analyticsManager, @NotNull GobblerAnalytics3 gobblerAnalytics, @NotNull CoreEncryptedPrefs coreEncryptedPrefs, @NotNull Application app) {
        Intrinsics.checkNotNullParameter(hoistConfigProvider, "hoistConfigProvider");
        Intrinsics.checkNotNullParameter(permanentPreferences, "permanentPreferences");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(gobblerAnalytics, "gobblerAnalytics");
        Intrinsics.checkNotNullParameter(coreEncryptedPrefs, "coreEncryptedPrefs");
        Intrinsics.checkNotNullParameter(app, "app");
        this.hoistConfigProvider = hoistConfigProvider;
        this.permanentPreferences = permanentPreferences;
        this.analyticsManager = analyticsManager;
        this.gobblerAnalytics = gobblerAnalytics;
        this.coreEncryptedPrefs = coreEncryptedPrefs;
        this.app = app;
    }

    /* JADX INFO: renamed from: d */
    private final void m158882d(RootBeer rootBeer) {
        AnalyticsManager2.m158141J(this.analyticsManager, "Login", "RootedDeviceDetected", null, false, 12, null);
        C10148xae9771cd.a aVarNewBuilder = C10148xae9771cd.newBuilder();
        aVarNewBuilder.m41986w("Login");
        aVarNewBuilder.m41989z(rootBeer.m176132m());
        aVarNewBuilder.m41988y(rootBeer.m176128i());
        aVarNewBuilder.m41984q(rootBeer.m176121b("su"));
        aVarNewBuilder.m41985v(rootBeer.m176122c());
        aVarNewBuilder.m41981B(rootBeer.m176125f());
        aVarNewBuilder.m41983D(rootBeer.m176134o());
        aVarNewBuilder.m41982C(rootBeer.m176127h());
        aVarNewBuilder.m41980A(rootBeer.m176126g());
        aVarNewBuilder.m41987x(rootBeer.m176123d());
        C10148xae9771cd c10148xae9771cdBuild = aVarNewBuilder.build();
        GobblerAnalytics3 gobblerAnalytics3 = this.gobblerAnalytics;
        Intrinsics.m153106i(c10148xae9771cdBuild);
        gobblerAnalytics3.mo198088a(c10148xae9771cdBuild);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m158883a() {
        Object objM232514r;
        HoistConfigProvider3 hoistConfigProvider3 = this.hoistConfigProvider;
        CoreHoistFeature coreHoistFeature = CoreHoistFeature.BlockRootedDevice;
        KClass kClassM135353b = Reflection.m135353b(BlockedRootedDeviceConfig.class);
        if (Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(String.class)) || Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(Boolean.TYPE)) || Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(Integer.TYPE)) || Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(Float.TYPE)) || Intrinsics.m153104g(kClassM135353b, Reflection.m135353b(Double.TYPE))) {
            Object defValue = coreHoistFeature.getDefValue();
            if (defValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.nextbillion.groww.network.hoist.models.BlockedRootedDeviceConfig");
            }
            objM232514r = (BlockedRootedDeviceConfig) defValue;
        } else {
            String featureName = coreHoistFeature.getFeatureName();
            Object defValue2 = coreHoistFeature.getDefValue();
            if (defValue2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.nextbillion.groww.network.hoist.models.BlockedRootedDeviceConfig");
            }
            objM232514r = HoistConfigProvider3.m232514r(hoistConfigProvider3, featureName, (BlockedRootedDeviceConfig) defValue2, BlockedRootedDeviceConfig.class, null, 8, null);
        }
        BlockedRootedDeviceConfig blockedRootedDeviceConfig = (BlockedRootedDeviceConfig) objM232514r;
        if (!blockedRootedDeviceConfig.getBlockRootedDevice()) {
            return false;
        }
        List<String> listM120918b = blockedRootedDeviceConfig.m120918b();
        return listM120918b == null || !listM120918b.contains(this.permanentPreferences.m135800m());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m158884b() {
        boolean z13 = false;
        try {
            RootBeer rootBeer = new RootBeer(this.app.getApplicationContext());
            if (!rootBeer.m176135q()) {
                return false;
            }
            z13 = true;
            this.coreEncryptedPrefs.m135744r(true);
            m158882d(rootBeer);
            return true;
        } catch (Exception e13) {
            Timber.INSTANCE.mo214676e(e13);
            return z13;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m158885c() {
        return this.coreEncryptedPrefs.m135740m() && m158883a();
    }
}
