package p000;

import android.R;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: qb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC0757qb implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10826a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10827b;

    public /* synthetic */ CallableC0757qb(Object obj, int i) {
        this.f10826a = i;
        this.f10827b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f10826a;
        Object obj = this.f10827b;
        switch (i) {
            case 0:
                ((Runnable) obj).run();
                return null;
            case 1:
                return ((C0841sl) obj).f12041d;
            case 2:
                ((TaskCompletionSource) obj).setResult(null);
                return null;
            default:
                C0865t7 c0865t7 = (C0865t7) obj;
                C0980wb c0980wb = (C0980wb) c0865t7.f12273b;
                Context context = (Context) c0865t7.f12276e;
                int i2 = 2;
                try {
                    h12.m3591a(context);
                    break;
                } catch (IllegalStateException | rz0 | sz0 e) {
                    xx0.m8677e(2, "GrpcCallProvider", "Failed to update ssl context: %s", e);
                }
                nt1 nt1Var = new nt1("firestore.googleapis.com");
                nt1Var.f8684E = 262144;
                nt1Var.f8682C = 30000000000L;
                long jMax = Math.max(30000000000L, 10000000000L);
                nt1Var.f8682C = jMax;
                if (jMax >= nt1.f8678J) {
                    nt1Var.f8682C = Long.MAX_VALUE;
                }
                nt1Var.f8685F = R.raw.loaderror;
                C0411h5 c0411h5 = new C0411h5(nt1Var);
                c0411h5.f4831w = context;
                ah1 ah1VarMo3612f = c0411h5.mo3612f();
                c0980wb.m8222c(new r01(c0865t7, (C0374g5) ah1VarMo3612f, i2));
                C0499jl c0499jlM4496d = C0499jl.f6240i.m4496d(AbstractC0043ar.f943c, EnumC1032xq.f14561b);
                xn0 xn0Var = (xn0) c0865t7.f12277f;
                C0463il c0463ilM4493c = C0499jl.m4493c(c0499jlM4496d);
                c0463ilM4493c.f5645c = xn0Var;
                C0499jl c0499jl = new C0499jl(c0463ilM4493c);
                ExecutorC0906ub executorC0906ub = c0980wb.f13803a;
                C0463il c0463ilM4493c2 = C0499jl.m4493c(c0499jl);
                c0463ilM4493c2.f5644b = executorC0906ub;
                c0865t7.f12274c = new C0499jl(c0463ilM4493c2);
                xx0.m8677e(1, "GrpcCallProvider", "Channel successfully reset.", new Object[0]);
                return ah1VarMo3612f;
        }
    }
}
