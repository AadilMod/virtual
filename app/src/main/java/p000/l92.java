package p000;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class l92 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Collection f7148a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ x92 f7149b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f7150c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Future f7151d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f7152e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Future f7153f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ fh1 f7154m;

    public l92(fh1 fh1Var, Collection collection, x92 x92Var, boolean z, Future future, boolean z2, Future future2) {
        this.f7154m = fh1Var;
        this.f7148a = collection;
        this.f7149b = x92Var;
        this.f7150c = z;
        this.f7151d = future;
        this.f7152e = z2;
        this.f7153f = future2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ak2 ak2Var;
        for (x92 x92Var : this.f7148a) {
            if (x92Var != this.f7149b) {
                x92Var.f14299a.mo3070g(fh1.f3953G);
            }
        }
        if (this.f7150c) {
            Future future = this.f7151d;
            if (future != null) {
                future.cancel(false);
            }
            if (!this.f7152e && this.f7154m.f3977r.decrementAndGet() == Integer.MIN_VALUE) {
                this.f7154m.f3962c.execute(new RunnableC0479j1(this, 24));
            }
        }
        Future future2 = this.f7153f;
        if (future2 != null) {
            future2.cancel(false);
        }
        fh1 fh1Var = this.f7154m;
        if2 if2Var = ((qh1) fh1Var.f3959D.f5332a).f10934F;
        synchronized (if2Var.f5506b) {
            try {
                ((HashSet) if2Var.f5507c).remove(fh1Var);
                if (((HashSet) if2Var.f5507c).isEmpty()) {
                    ak2Var = (ak2) if2Var.f5508d;
                    if2Var.f5507c = new HashSet();
                } else {
                    ak2Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ak2Var != null) {
            ((qh1) if2Var.f5509e).f10933E.mo1059d(ak2Var);
        }
    }
}
