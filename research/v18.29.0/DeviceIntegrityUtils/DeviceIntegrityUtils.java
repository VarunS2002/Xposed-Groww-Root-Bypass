package defpackage;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes.dex */
public final class wva {
    public final Application a;
    public final rni b;
    public final q7l c;
    public final lka0 d;
    public final lka0 e;

    public wva(rni rniVar, q7l q7lVar, Application application) {
        application.getClass();
        rniVar.getClass();
        q7lVar.getClass();
        this.a = application;
        this.b = rniVar;
        this.c = q7lVar;
        final int i = 0;
        this.d = pqo.b(new Function0(this) { // from class: vva
            public final /* synthetic */ wva b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                wva wvaVar = this.b;
                switch (i2) {
                    case 0:
                        return new rz30(wvaVar.a.getApplicationContext());
                    default:
                        q7l q7lVar2 = wvaVar.c;
                        uva uvaVar = new uva(0);
                        q7lVar2.getClass();
                        return (uva) q7l.a("play_integrity_config", uvaVar, uva.class, null);
                }
            }
        });
        final int i2 = 1;
        this.e = pqo.b(new Function0(this) { // from class: vva
            public final /* synthetic */ wva b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                wva wvaVar = this.b;
                switch (i3) {
                    case 0:
                        return new rz30(wvaVar.a.getApplicationContext());
                    default:
                        q7l q7lVar2 = wvaVar.c;
                        uva uvaVar = new uva(0);
                        q7lVar2.getClass();
                        return (uva) q7l.a("play_integrity_config", uvaVar, uva.class, null);
                }
            }
        });
    }

    public final uva a() {
        return (uva) this.e.getValue();
    }
}
