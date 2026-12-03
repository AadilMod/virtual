package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class s92 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final x92 f11878m;

    /* JADX INFO: renamed from: n */
    public long f11879n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ fh1 f11880o;

    public s92(fh1 fh1Var, x92 x92Var) {
        this.f11880o = fh1Var;
        this.f11878m = x92Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: K */
    public final void mo768K(long j) {
        if (this.f11880o.f3974o.f13222f != null) {
            return;
        }
        synchronized (this.f11880o.f3968i) {
            try {
                if (this.f11880o.f3974o.f13222f == null) {
                    x92 x92Var = this.f11878m;
                    if (!x92Var.f14300b) {
                        long j2 = this.f11879n + j;
                        this.f11879n = j2;
                        fh1 fh1Var = this.f11880o;
                        long j3 = fh1Var.f3979t;
                        if (j2 <= j3) {
                            return;
                        }
                        if (j2 > fh1Var.f3970k) {
                            x92Var.f14301c = true;
                        } else {
                            long jAddAndGet = ((AtomicLong) fh1Var.f3969j.f1076a).addAndGet(j2 - j3);
                            fh1 fh1Var2 = this.f11880o;
                            fh1Var2.f3979t = this.f11879n;
                            if (jAddAndGet > fh1Var2.f3971l) {
                                this.f11878m.f14301c = true;
                            }
                        }
                        x92 x92Var2 = this.f11878m;
                        l92 l92VarM3075o = x92Var2.f14301c ? this.f11880o.m3075o(x92Var2) : null;
                        if (l92VarM3075o != null) {
                            l92VarM3075o.run();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
