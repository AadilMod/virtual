package p000;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ka1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ma1 f6701b;

    public /* synthetic */ ka1(ma1 ma1Var, int i) {
        this.f6700a = i;
        this.f6701b = ma1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ma1 ma1Var;
        boolean z;
        long jNextLong;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.f6700a) {
            case 0:
                synchronized (this.f6701b) {
                    try {
                        ma1Var = this.f6701b;
                        if (ma1Var.f7674d != 6) {
                            ma1Var.f7674d = 6;
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (z2) {
                    ((wt1) ma1Var.f7673c.f6097b).m8342r(ak2.f309n.m242h("Keepalive failed. The connection is likely gone"));
                    return;
                }
                return;
            default:
                synchronized (this.f6701b) {
                    try {
                        ma1 ma1Var2 = this.f6701b;
                        ma1Var2.f7676f = null;
                        int i = ma1Var2.f7674d;
                        if (i == 2) {
                            ma1Var2.f7674d = 4;
                            ma1Var2.f7675e = ma1Var2.f7671a.schedule(ma1Var2.f7677g, ma1Var2.f7680j, TimeUnit.NANOSECONDS);
                            z = true;
                        } else {
                            if (i == 3) {
                                ma1Var2.f7676f = ma1Var2.f7671a.schedule(ma1Var2.f7678h, ma1Var2.f7679i - ma1Var2.f7672b.m3732a(), TimeUnit.NANOSECONDS);
                                this.f6701b.f7674d = 2;
                            }
                            z = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z) {
                    ja2 ja2Var = this.f6701b.f7673c;
                    wt1 wt1Var = (wt1) ja2Var.f6097b;
                    la1 la1Var = new la1(ja2Var);
                    l90 l90Var = l90.f7146a;
                    synchronized (wt1Var.f14074m) {
                        try {
                            if (wt1Var.f14072k == null) {
                                throw new IllegalStateException();
                            }
                            if (wt1Var.f14042A) {
                                ak2 ak2VarM8337l = wt1Var.m8337l();
                                Logger logger = b31.f1128g;
                                try {
                                    l90Var.execute(new a31(la1Var, ak2VarM8337l));
                                    break;
                                } catch (Throwable th3) {
                                    b31.f1128g.log(Level.SEVERE, "Failed to execute PingCallback", th3);
                                }
                                return;
                            }
                            b31 b31Var = wt1Var.f14087z;
                            if (b31Var != null) {
                                jNextLong = 0;
                                z3 = false;
                            } else {
                                jNextLong = wt1Var.f14067f.nextLong();
                                hk2 hk2Var = (hk2) wt1Var.f14068g.get();
                                hk2Var.m3733b();
                                b31 b31Var2 = new b31(jNextLong, hk2Var);
                                wt1Var.f14087z = b31Var2;
                                wt1Var.f14057P.getClass();
                                b31Var = b31Var2;
                            }
                            if (z3) {
                                wt1Var.f14072k.m4479w((int) (jNextLong >>> 32), (int) jNextLong, false);
                            }
                            synchronized (b31Var) {
                                try {
                                    if (!b31Var.f1132d) {
                                        b31Var.f1131c.put(la1Var, l90Var);
                                        return;
                                    }
                                    ak2 ak2Var = b31Var.f1133e;
                                    a31 a31Var = ak2Var != null ? new a31(la1Var, ak2Var) : new a31(la1Var, b31Var.f1134f);
                                    try {
                                        l90Var.execute(a31Var);
                                        return;
                                    } catch (Throwable th4) {
                                        b31.f1128g.log(Level.SEVERE, "Failed to execute PingCallback", th4);
                                        return;
                                    }
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
                return;
        }
    }
}
