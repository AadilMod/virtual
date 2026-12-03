package p000;

import android.app.Application;
import com.aadil.virtual.helper.NativeBridge;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class t10 implements b12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12192a;

    /* JADX INFO: renamed from: b */
    public final y10 f12193b;

    public /* synthetic */ t10(y10 y10Var, int i) {
        this.f12192a = i;
        this.f12193b = y10Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f12192a;
        y10 y10Var = this.f12193b;
        switch (i) {
            case 0:
                j12 j12Var = (j12) y10Var.f14668j.get();
                zx0.m9289e(j12Var);
                return j12Var;
            case 1:
                C0899u4 c0899u4 = (C0899u4) y10Var.f14669k.get();
                zx0.m9289e(c0899u4);
                return c0899u4;
            case 2:
                vq0 vq0Var = (vq0) y10Var.f14665g.get();
                zx0.m9289e(vq0Var);
                return vq0Var;
            case 3:
                Application application = (Application) y10Var.f14659a.get();
                zx0.m9289e(application);
                return application;
            case 4:
                Executor executor = (Executor) y10Var.f14677s.get();
                zx0.m9289e(executor);
                return executor;
            case 5:
                C0841sl c0841sl = (C0841sl) y10Var.f14672n.get();
                zx0.m9289e(c0841sl);
                return c0841sl;
            case 6:
                t80 t80Var = (t80) y10Var.f14675q.get();
                zx0.m9289e(t80Var);
                return t80Var;
            case 7:
                km2 km2Var = (km2) y10Var.f14670l.get();
                zx0.m9289e(km2Var);
                return km2Var;
            case 8:
                AbstractC0538kn abstractC0538kn = (AbstractC0538kn) y10Var.f14661c.get();
                zx0.m9289e(abstractC0538kn);
                return abstractC0538kn;
            case 9:
                k41 k41Var = (k41) y10Var.f14673o.get();
                zx0.m9289e(k41Var);
                return k41Var;
            case 10:
                Executor executor2 = (Executor) y10Var.f14676r.get();
                zx0.m9289e(executor2);
                return executor2;
            case 11:
                vq0 vq0Var2 = (vq0) y10Var.f14666h.get();
                zx0.m9289e(vq0Var2);
                return vq0Var2;
            case 12:
                a02 a02Var = (a02) y10Var.f14667i.get();
                zx0.m9289e(a02Var);
                return a02Var;
            case 13:
                g12 g12Var = (g12) y10Var.f14660b.get();
                zx0.m9289e(g12Var);
                return g12Var;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                d42 d42Var = (d42) y10Var.f14674p.get();
                zx0.m9289e(d42Var);
                return d42Var;
            default:
                ld2 ld2Var = (ld2) y10Var.f14664f.get();
                zx0.m9289e(ld2Var);
                return ld2Var;
        }
    }
}
