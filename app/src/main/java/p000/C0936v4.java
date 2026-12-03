package p000;

import android.app.Application;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: renamed from: v4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0936v4 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13134a;

    /* JADX INFO: renamed from: b */
    public final b12 f13135b;

    public /* synthetic */ C0936v4(b12 b12Var, int i) {
        this.f13134a = i;
        this.f13135b = b12Var;
    }

    @Override // p000.e12
    public final Object get() {
        wh1 wh1Var;
        List list;
        switch (this.f13134a) {
            case 0:
                vq0 vq0Var = ((C0899u4) this.f13135b.get()).f12641b;
                zx0.m9290f(vq0Var);
                return vq0Var;
            case 1:
                return new C0899u4((j12) this.f13135b.get());
            case 2:
                return new t80((Executor) this.f13135b.get());
            case 3:
                Application application = (Application) this.f13135b.get();
                qr0 qr0Var = new qr0();
                C1060yh c1060yh = qr0Var.f11112e;
                c1060yh.getClass();
                qp0 qp0Var = new qp0(c1060yh, 3);
                int i = fp0.f4086a;
                xk1.m8572G(i, "capacity");
                vq0 vq0VarM3119c = new qq0(qp0Var, i).m3119c();
                vq0VarM3119c.m8029f();
                application.registerActivityLifecycleCallbacks(qr0Var);
                return vq0VarM3119c;
            case 4:
                String str = (String) this.f13135b.get();
                Logger logger = wh1.f13886c;
                synchronized (wh1.class) {
                    try {
                        int i2 = 0;
                        if (wh1.f13887d == null) {
                            try {
                                List<uh1> listM7895q = v41.m7895q(uh1.class, Arrays.asList(new ot1()).iterator(), new p41(23), new vh1(i2));
                                wh1.f13887d = new wh1();
                                for (uh1 uh1Var : listM7895q) {
                                    wh1.f13886c.fine("Service loader found " + uh1Var);
                                    wh1 wh1Var2 = wh1.f13887d;
                                    synchronized (wh1Var2) {
                                        uh1Var.getClass();
                                        wh1Var2.f13888a.add(uh1Var);
                                        break;
                                    }
                                }
                                wh1 wh1Var3 = wh1.f13887d;
                                synchronized (wh1Var3) {
                                    ArrayList arrayList = new ArrayList(wh1Var3.f13888a);
                                    Collections.sort(arrayList, Collections.reverseOrder(new kj2(14)));
                                    wh1Var3.f13889b = Collections.unmodifiableList(arrayList);
                                }
                            } catch (Throwable th) {
                                throw new ServiceConfigurationError(th.getMessage(), th);
                            }
                        }
                        wh1Var = wh1.f13887d;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                synchronized (wh1Var) {
                    list = wh1Var.f13889b;
                }
                if ((list.isEmpty() ? null : (uh1) list.get(0)) == null) {
                    throw new C0961vt("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact", 4);
                }
                ah1 ah1VarMo3612f = new nt1(str).mo3612f();
                zx0.m9290f(ah1VarMo3612f);
                return ah1VarMo3612f;
            case 5:
                return new t01((u41) this.f13135b.get());
            case 6:
                return new k41((r02) this.f13135b.get());
            case 7:
                return new r02((Application) this.f13135b.get(), "fiam_eligible_campaigns_cache_file");
            case 8:
                return new r02((Application) this.f13135b.get(), "fiam_impressions_store_file");
            case 9:
                return new r02((Application) this.f13135b.get(), "rate_limit_store_file");
            default:
                return new g12((Application) this.f13135b.get());
        }
    }

    public /* synthetic */ C0936v4(Object obj, b12 b12Var, int i) {
        this.f13134a = i;
        this.f13135b = b12Var;
    }
}
