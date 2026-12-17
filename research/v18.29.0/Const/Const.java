package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import ch.qos.logback.core.CoreConstants;
import com.facebook.imageutils.JfifUtil;
import com.fingerprintjs.android.fingerprint.tools.threading.safe.ExecutionTimeoutException;
import com.nextbillion.groww.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zke0 {
    public static final String[] a = {"com.noshufou.android.su", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.topjohnwu.magisk", "com.kingroot.kinguser", "com.kingo.root", "com.smedialink.oneclickroot", "com.zhiqupk.root.global", "com.alephzain.framaroot"};
    public static final String[] b = {"com.koushikdutta.rommanager", "com.koushikdutta.rommanager.license", "com.dimonvideo.luckypatcher", "com.chelpus.lackypatch", "com.ramdroid.appquarantine", "com.ramdroid.appquarantinepro", "com.android.vending.billing.InAppBillingService.COIN", "com.android.vending.billing.InAppBillingService.LUCK", "com.chelpus.luckypatcher", "com.blackmartalpha", "org.blackmart.market", "com.allinone.free", "com.repodroid.app", "org.creeplays.hack", "com.baseappfull.fwd", "com.zmapp", "com.dv.marketmod.installer", "org.mobilism.android", "com.android.wp.net.log", "com.android.camera.update", "cc.madkite.freedom", "com.solohsu.android.edxp.manager", "org.meowcat.edxposed.manager", "com.xmodgame", "com.cih.game_cih", "com.charles.lpoqasert", "catch_.me_.if_.you_.can_"};
    public static final String[] c = {"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "de.robv.android.xposed.installer", "com.saurik.substrate", "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot", "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium", "com.formyhm.hideroot"};
    public static final String[] d = {"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/system_ext/bin/", "/cache/", "/data/", "/dev/"};
    public static final String[] e = {"/system", "/system/bin", "/system/sbin", "/system/xbin", "/vendor/bin", "/sbin", "/etc"};
    public static final mq0 f = new mq0(17);
    public static final mq0 g = new mq0(25);
    public static final n970 h = new n970(2);
    public static z0f0 i;

    public static String[] A() {
        ArrayList arrayList = new ArrayList(Arrays.asList(d));
        String str = System.getenv("PATH");
        if (str == null || "".equals(str)) {
            return (String[]) arrayList.toArray(new String[0]);
        }
        String[] strArrSplit = str.split(":");
        int length = strArrSplit.length;
        for (int i2 = 0; i2 < length; i2++) {
            String strConcat = strArrSplit[i2];
            if (!strConcat.endsWith("/")) {
                strConcat = strConcat.concat("/");
            }
            if (!arrayList.contains(strConcat)) {
                arrayList.add(strConcat);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static vt C(String str, String str2, String str3) {
        return new vt(str, str2, Boolean.TRUE, new i70(new xna(str3, Boolean.valueOf(!StringsKt.Y(str3)), null), null), null, null);
    }

    public static edy D(nu4... nu4VarArr) {
        if (nu4VarArr.length == 0) {
            return new edy(new nu4[0], new int[]{0, -1});
        }
        ArrayList arrayListK0 = ar1.k0(nu4VarArr);
        jq6.s(arrayListK0);
        int size = arrayListK0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int iC = 0; iC < size; iC = l4q.c(-1, iC, 1, arrayList)) {
        }
        int length = nu4VarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.set(eq6.e(arrayListK0, nu4VarArr[i2], 0, 6), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((nu4) arrayListK0.get(0)).f() <= 0) {
            c.l("the empty byte string is not a supported option");
            return null;
        }
        int i4 = 0;
        while (i4 < arrayListK0.size()) {
            nu4 nu4Var = (nu4) arrayListK0.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayListK0.size()) {
                nu4 nu4Var2 = (nu4) arrayListK0.get(i6);
                nu4Var2.getClass();
                nu4Var.getClass();
                if (!nu4Var2.n(0, nu4Var, nu4Var.f())) {
                    break;
                }
                if (nu4Var2.f() == nu4Var.f()) {
                    ron.s(nu4Var2, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayList.get(i6)).intValue() > ((Number) arrayList.get(i4)).intValue()) {
                    arrayListK0.remove(i6);
                    ((Number) arrayList.remove(i6)).intValue();
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        ko4 ko4Var = new ko4();
        l(0L, ko4Var, 0, arrayListK0, 0, arrayListK0.size(), arrayList);
        int i7 = (int) (ko4Var.b / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = ko4Var.readInt();
        }
        return new edy((nu4[]) Arrays.copyOf(nu4VarArr, nu4VarArr.length), iArr);
    }

    public static final Object E(dz30 dz30Var, boolean z, boolean z2, Function1 function1) {
        dz30Var.getClass();
        dz30Var.a();
        dz30Var.b();
        CoroutineContext coroutineContext = (CoroutineContext) dz30Var.i.get();
        if (coroutineContext == null) {
            coroutineContext = h.a;
        }
        return z0a.h0(new h40(coroutineContext, dz30Var, z2, z, function1, (gc8) null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object F(gc8 gc8Var, dz30 dz30Var, Function1 function1, boolean z, boolean z2) throws Throwable {
        zd9 zd9Var;
        dz30 dz30Var2;
        Function1 function2;
        boolean z3;
        boolean z4;
        if (gc8Var instanceof zd9) {
            zd9Var = (zd9) gc8Var;
            int i2 = zd9Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zd9Var.k = i2 - Integer.MIN_VALUE;
            } else {
                zd9Var = new zd9(gc8Var);
            }
        } else {
            zd9Var = new zd9(gc8Var);
        }
        zd9 zd9Var2 = zd9Var;
        Object obj = zd9Var2.j;
        mk8 mk8Var = mk8.COROUTINE_SUSPENDED;
        int i3 = zd9Var2.k;
        if (i3 == 0) {
            pv2.G(obj);
            if (dz30Var.s() && dz30Var.v() && dz30Var.t()) {
                ae9 ae9Var = new ae9(null, dz30Var, function1, z2, z);
                zd9Var2.k = 1;
                Object objY = dz30Var.y(z, ae9Var, zd9Var2);
                if (objY != mk8Var) {
                    return objY;
                }
            } else {
                zd9Var2.f = dz30Var;
                zd9Var2.g = function1;
                zd9Var2.h = z;
                zd9Var2.i = z2;
                zd9Var2.k = 2;
                CoroutineContext coroutineContextW = w(dz30Var, z2, zd9Var2);
                if (coroutineContextW != mk8Var) {
                    dz30Var2 = dz30Var;
                    function2 = function1;
                    z3 = z2;
                    obj = coroutineContextW;
                    z4 = z;
                }
            }
        }
        if (i3 == 1) {
            pv2.G(obj);
            return obj;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                pv2.G(obj);
                return obj;
            }
            up30.s("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = zd9Var2.i;
        boolean z6 = zd9Var2.h;
        Function1 function3 = zd9Var2.g;
        dz30 dz30Var3 = zd9Var2.f;
        pv2.G(obj);
        z3 = z5;
        z4 = z6;
        function2 = function3;
        dz30Var2 = dz30Var3;
        yd9 yd9Var = new yd9(null, dz30Var2, function2, z4, z3);
        zd9Var2.f = null;
        zd9Var2.g = null;
        zd9Var2.k = 3;
        Object objO = sp4.O((CoroutineContext) obj, yd9Var, zd9Var2);
        return objO == mk8Var ? mk8Var : objO;
    }

    public static final Cursor G(dz30 dz30Var, qca0 qca0Var) {
        dz30Var.getClass();
        dz30Var.a();
        dz30Var.b();
        return dz30Var.m().p0().B(qca0Var);
    }

    public static final Object H(long j, Function0 function0) {
        Object jq30Var;
        Object jq30Var2;
        StackTraceElement[] stackTrace;
        function0.getClass();
        List listC = null;
        AtomicReference atomicReference = new AtomicReference(null);
        Boolean bool = (Boolean) he40.a.get();
        if (bool == null ? false : bool.booleanValue()) {
            new IllegalStateException();
        }
        int i2 = 1;
        try {
            hq30 hq30Var = nq30.b;
            jq30Var = nt50.a.submit(new dqp(i2, atomicReference, function0));
            jq30Var.getClass();
        } catch (Throwable th) {
            hq30 hq30Var2 = nq30.b;
            jq30Var = new jq30(th);
        }
        Throwable thA = nq30.a(jq30Var);
        if (thA != null) {
            return new jq30(thA);
        }
        Future future = (Future) jq30Var;
        try {
            jq30Var2 = future.get(j, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            hq30 hq30Var3 = nq30.b;
            jq30Var2 = new jq30(th2);
        }
        Throwable thA2 = nq30.a(jq30Var2);
        if (thA2 != null) {
            try {
                if (!(thA2 instanceof TimeoutException)) {
                    throw thA2;
                }
                TimeoutException timeoutException = (TimeoutException) thA2;
                Thread thread = (Thread) atomicReference.get();
                if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
                    listC = ar1.C(stackTrace);
                }
                throw new ExecutionTimeoutException(timeoutException, listC);
            } catch (Throwable th3) {
                hq30 hq30Var4 = nq30.b;
                jq30Var2 = new jq30(th3);
            }
        }
        if (nq30.a(jq30Var2) != null) {
            try {
                future.cancel(true);
            } catch (Throwable unused) {
                hq30 hq30Var5 = nq30.b;
            }
        }
        return jq30Var2;
    }

    public static final void I(View view, hwo hwoVar) {
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, hwoVar);
    }

    public static int L(int i2) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i2) * (-862048943)), 15)) * 461845907);
    }

    public static final double M(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final String N(int i2, long j) {
        if (j >= 0) {
            du5.a(i2);
            String string = Long.toString(j, i2);
            string.getClass();
            return string;
        }
        long j2 = i2;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        du5.a(i2);
        String string2 = Long.toString(j3, i2);
        string2.getClass();
        du5.a(i2);
        String string3 = Long.toString(j4, i2);
        string3.getClass();
        return string2.concat(string3);
    }

    public static final fs7 a(Object obj) {
        fs7 fs7Var = new fs7();
        fs7Var.S(obj);
        return fs7Var;
    }

    public static final xj6 b(String str) {
        b9h b9hVar = tw60.a;
        return new xj6(tw60.h, dyw.e(str));
    }

    public static final xj6 c(String str) {
        b9h b9hVar = tw60.a;
        return new xj6(tw60.a, dyw.e(str));
    }

    public static final xj6 d(String str) {
        b9h b9hVar = tw60.a;
        return new xj6(tw60.c, dyw.e(str));
    }

    public static final void e(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iR = MapsKt.r(fq6.q(setEntrySet, 10));
        if (iR < 16) {
            iR = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iR);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = TuplesKt.to(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.a, pair.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(v0b0 v0b0Var, fqh fqhVar, Throwable th, ic8 ic8Var) {
        f2e f2eVar;
        if (ic8Var instanceof f2e) {
            f2eVar = (f2e) ic8Var;
            int i2 = f2eVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f2eVar.h = i2 - Integer.MIN_VALUE;
            } else {
                f2eVar = new f2e(ic8Var);
            }
        } else {
            f2eVar = new f2e(ic8Var);
        }
        Object obj = f2eVar.g;
        Object obj2 = mk8.COROUTINE_SUSPENDED;
        int i3 = f2eVar.h;
        try {
            if (i3 == 0) {
                pv2.G(obj);
                f2eVar.f = th;
                f2eVar.h = 1;
                if (fqhVar.invoke(v0b0Var, th, f2eVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    up30.s("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = f2eVar.f;
                pv2.G(obj);
            }
            return Unit.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                zwc.a(th2, th);
            }
            throw th2;
        }
    }

    public static final xj6 g(dyw dywVar) {
        b9h b9hVar = tw60.a;
        xj6 xj6Var = tw60.l;
        return new xj6(xj6Var.a, dyw.e(dywVar.c().concat(xj6Var.f().c())));
    }

    public static final xj6 h(String str) {
        b9h b9hVar = tw60.a;
        return new xj6(tw60.b, dyw.e(str));
    }

    public static final xj6 i(xj6 xj6Var) {
        b9h b9hVar = tw60.a;
        return new xj6(tw60.a, dyw.e("U".concat(xj6Var.f().c())));
    }

    public static Object j(int i2, Object obj) {
        if (i2 != Integer.MAX_VALUE) {
            if (obj instanceof List) {
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(j(i2, it.next()));
                }
                return arrayList;
            }
            if (obj instanceof String) {
                String str = (String) obj;
                return str.length() < i2 ? obj : str.substring(0, i2);
            }
        }
        return obj;
    }

    public static c82 k(c82 c82Var) {
        if (c82Var.isEmpty() || c82Var.size() <= 128) {
            return c82Var;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Map.Entry entry : c82Var.r().entrySet()) {
            if (i2 >= 128) {
                break;
            }
            p62 p62Var = (p62) entry.getKey();
            Object value = entry.getValue();
            if (p62Var != null && !((anm) p62Var).b.isEmpty() && value != null) {
                arrayList.add(p62Var);
                arrayList.add(value);
            }
            i2++;
        }
        return (arrayList.size() != 2 || arrayList.get(0) == null) ? pp1.u(arrayList.toArray()) : new pp1(arrayList.toArray());
    }

    public static void l(long j, ko4 ko4Var, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j2;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            c.l("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((nu4) arrayList4.get(i9)).f() < i8) {
                c.l("Failed requirement.");
                return;
            }
        }
        nu4 nu4Var = (nu4) arrayList.get(i3);
        nu4 nu4Var2 = (nu4) arrayList4.get(i4 - 1);
        if (i8 == nu4Var.f()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            nu4 nu4Var3 = (nu4) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            nu4Var = nu4Var3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (nu4Var.k(i8) == nu4Var2.k(i8)) {
            int iMin = Math.min(nu4Var.f(), nu4Var2.f());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && nu4Var.k(i12) == nu4Var2.k(i12); i12++) {
                i11++;
            }
            long j3 = (ko4Var.b / 4) + j + 2 + ((long) i11) + 1;
            ko4Var.o0(-i11);
            ko4Var.o0(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                ko4Var.o0(nu4Var.k(i8) & JfifUtil.MARKER_FIRST_BYTE);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((nu4) arrayList4.get(i5)).f()) {
                    ko4Var.o0(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    up30.s("Check failed.");
                    return;
                }
            }
            ko4 ko4Var2 = new ko4();
            ko4Var.o0(((int) ((ko4Var2.b / 4) + j3)) * (-1));
            l(j3, ko4Var2, i13, arrayList4, i5, i4, arrayList5);
            ko4Var.p(ko4Var2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((nu4) arrayList4.get(i15 - 1)).k(i8) != ((nu4) arrayList4.get(i15)).k(i8)) {
                i14++;
            }
        }
        long j4 = (ko4Var.b / 4) + j + 2 + ((long) (i14 * 2));
        ko4Var.o0(i14);
        ko4Var.o0(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int iK = ((nu4) arrayList4.get(i16)).k(i8);
            if (i16 == i5 || iK != ((nu4) arrayList4.get(i16 - 1)).k(i8)) {
                ko4Var.o0(iK & JfifUtil.MARKER_FIRST_BYTE);
            }
        }
        ko4 ko4Var3 = new ko4();
        int i17 = i5;
        while (i17 < i4) {
            byte bK = ((nu4) arrayList4.get(i17)).k(i8);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i4) {
                    i19 = i4;
                    break;
                } else if (bK != ((nu4) arrayList4.get(i19)).k(i8)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i8 + 1 == ((nu4) arrayList4.get(i17)).f()) {
                ko4Var.o0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i7 = i19;
            } else {
                ko4Var.o0(((int) ((ko4Var3.b / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i7 = i19;
                l(j2, ko4Var3, i8 + 1, arrayList, i17, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i17 = i7;
            arrayList5 = arrayList3;
        }
        ko4Var.p(ko4Var3);
    }

    public static final void m(xke0 xke0Var, String str) {
        hme0 hme0VarB;
        WorkDatabase workDatabase = xke0Var.c;
        workDatabase.getClass();
        sle0 sle0VarE = workDatabase.E();
        iha ihaVarZ = workDatabase.z();
        ArrayList arrayListL = eq6.l(str);
        arrayListL.addAll(cq6.s(ihaVarZ, str));
        ArrayList<String> arrayList = new ArrayList();
        Iterator it = arrayListL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            tke0 tke0VarD = sle0VarE.d((String) next);
            if (tke0VarD != null ? !tke0VarD.isFinished() : false) {
                arrayList.add(next);
            }
        }
        sle0 sle0VarE2 = xke0Var.c.E();
        for (String str2 : arrayList) {
            sle0VarE2.getClass();
            str2.getClass();
            ((Number) E(sle0VarE2.a, false, true, new x0l(str2, 27))).intValue();
        }
        b520 b520Var = xke0Var.f;
        b520Var.getClass();
        synchronized (b520Var.k) {
            pfx.h().getClass();
            b520Var.i.add(str);
            hme0VarB = b520Var.b(str);
        }
        b520.d(hme0VarB, 1);
        Iterator it2 = xke0Var.e.iterator();
        while (it2.hasNext()) {
            ((ln40) it2.next()).b(str);
        }
        xke0Var.b.getClass();
    }

    public static void n(boolean z) {
        if (z) {
            return;
        }
        up30.d();
    }

    public static void o(boolean z, String str) {
        if (z) {
            return;
        }
        c.l(str);
    }

    public static void p(String str, int i2, int i3, int i4) {
        if (i2 < i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too low)");
        }
        if (i2 <= i4) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too high)");
    }

    public static void q(int i2) {
        if (i2 >= 0) {
            return;
        }
        up30.d();
    }

    public static void r(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ron.t(str);
    }

    public static void s(String str, boolean z) {
        if (z) {
            return;
        }
        up30.s(str);
    }

    public static final xke0 t(Context context, f18 f18Var) {
        az30 az30VarQ;
        context.getClass();
        ale0 ale0Var = new ale0(f18Var.c);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ug50 ug50Var = ale0Var.a;
        ug50Var.getClass();
        blp blpVar = f18Var.d;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        blpVar.getClass();
        int i2 = 2;
        if (z) {
            az30VarQ = new az30(applicationContext, WorkDatabase.class, null);
            az30VarQ.i = true;
        } else {
            az30VarQ = sp4.q(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            az30VarQ.h = new v93(applicationContext, i2);
        }
        az30VarQ.f = ug50Var;
        az30VarQ.d.add(new wk6(blpVar));
        az30VarQ.a(zjv.h);
        az30VarQ.a(new xm30(applicationContext, 2, 3));
        az30VarQ.a(zjv.i);
        az30VarQ.a(zjv.j);
        az30VarQ.a(new xm30(applicationContext, 5, 6));
        az30VarQ.a(zjv.k);
        az30VarQ.a(zjv.l);
        az30VarQ.a(zjv.m);
        az30VarQ.a(new xm30(applicationContext));
        az30VarQ.a(new xm30(applicationContext, 10, 11));
        az30VarQ.a(zjv.d);
        az30VarQ.a(zjv.e);
        az30VarQ.a(zjv.f);
        az30VarQ.a(zjv.g);
        az30VarQ.a(new xm30(applicationContext, 21, 22));
        az30VarQ.p = false;
        az30VarQ.q = true;
        az30VarQ.r = true;
        WorkDatabase workDatabase = (WorkDatabase) az30VarQ.b();
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        yeb0 yeb0Var = new yeb0(applicationContext2, ale0Var);
        b520 b520Var = new b520(context.getApplicationContext(), f18Var, ale0Var, workDatabase);
        return new xke0(context.getApplicationContext(), f18Var, ale0Var, workDatabase, (List) yke0.a.invoke(context, f18Var, ale0Var, workDatabase, yeb0Var, b520Var), b520Var, yeb0Var);
    }

    public static String u(lu4 lu4Var) {
        StringBuilder sb = new StringBuilder(lu4Var.size());
        for (int i2 = 0; i2 < lu4Var.size(); i2++) {
            byte bA = lu4Var.a(i2);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final hwo v(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            hwo hwoVar = tag instanceof hwo ? (hwo) tag : null;
            if (hwoVar != null) {
                return hwoVar;
            }
            Object objD = h5c0.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        return null;
    }

    public static final CoroutineContext w(dz30 dz30Var, boolean z, ic8 ic8Var) {
        CoroutineContext coroutineContextPlus;
        nmb0 nmb0Var = (nmb0) ic8Var.getContext().get(nmb0.b);
        CoroutineContext coroutineContext = nmb0Var != null ? nmb0Var.a : null;
        if (!dz30Var.s()) {
            CoroutineContext coroutineContextN = dz30Var.n();
            if (coroutineContext == null) {
                coroutineContext = h.a;
            }
            coroutineContextPlus = coroutineContextN.plus(coroutineContext);
        } else if (coroutineContext != null) {
            coroutineContextPlus = dz30Var.n().plus(coroutineContext);
        } else {
            if (z) {
                CoroutineContext coroutineContext2 = dz30Var.b;
                if (coroutineContext2 != null) {
                    return coroutineContext2;
                }
                Intrinsics.n("transactionContext");
                throw null;
            }
            coroutineContextPlus = dz30Var.n();
        }
        return coroutineContextPlus;
    }

    public static final xvo x(nvo nvoVar) {
        nvoVar.getClass();
        dli dliVar = nvoVar.a;
        while (true) {
            xvo xvoVar = (xvo) ((AtomicReference) dliVar.a).get();
            if (xvoVar != null) {
                return xvoVar;
            }
            wba0 wba0VarB = pn8.b();
            a9a a9aVar = a4b.a;
            xvo xvoVar2 = new xvo(nvoVar, f.d(wba0VarB, g5q.a.f));
            AtomicReference atomicReference = (AtomicReference) dliVar.a;
            do {
                gc8 gc8Var = null;
                if (atomicReference.compareAndSet(null, xvoVar2)) {
                    a9a a9aVar2 = a4b.a;
                    sp4.G(xvoVar2, g5q.a.f, null, new pv4(xvoVar2, gc8Var, 3), 2);
                    return xvoVar2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static u830 y(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw uj8.f(it);
        }
        return u830.ALLOW;
    }

    public abstract boolean B();

    public abstract void J(boolean z);

    public abstract void K(boolean z);

    public abstract TransformationMethod O(TransformationMethod transformationMethod);

    public abstract InputFilter[] z(InputFilter[] inputFilterArr);
}
