package p000;

import android.app.Application;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: p6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0714p6 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10164a;

    /* JADX INFO: renamed from: b */
    public final Object f10165b;

    /* JADX INFO: renamed from: c */
    public final b12 f10166c;

    /* JADX INFO: renamed from: d */
    public final b12 f10167d;

    public /* synthetic */ C0714p6(Object obj, b12 b12Var, b12 b12Var2, int i) {
        this.f10164a = i;
        this.f10165b = obj;
        this.f10166c = b12Var;
        this.f10167d = b12Var2;
    }

    @Override // p000.e12
    public final Object get() {
        boolean z;
        switch (this.f10164a) {
            case 0:
                o51 o51Var = (o51) this.f10165b;
                z42 z42Var = (z42) ((C0751q6) this.f10166c).get();
                km2 km2Var = (km2) ((t10) this.f10167d).get();
                hm0 hm0Var = (hm0) o51Var.f8859b;
                C0097c8 c0097c8 = new C0097c8(26, false);
                c0097c8.f1599b = z42Var;
                hm0Var.m3763b();
                d20 d20Var = (d20) hm0Var.f5072g.get();
                synchronized (d20Var) {
                    z = d20Var.f2832a;
                }
                c0097c8.f1600c = new AtomicBoolean(z);
                ((wg0) km2Var).m8261a(new C0933v1(13));
                return c0097c8;
            case 1:
                return new C0841sl((r02) ((b12) this.f10165b).get(), (Application) this.f10166c.get(), (no2) ((s01) this.f10167d).get());
            default:
                bd2 bd2Var = (bd2) ((b12) this.f10165b).get();
                return new ld2(bd2Var, (bd2) this.f10167d.get());
        }
    }
}
