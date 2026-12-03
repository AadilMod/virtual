package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ok1 extends AtomicReference implements pk1, ra0, Runnable {

    /* JADX INFO: renamed from: a */
    public final pk1 f9109a;

    /* JADX INFO: renamed from: b */
    public final bd2 f9110b;

    /* JADX INFO: renamed from: c */
    public Object f9111c;

    /* JADX INFO: renamed from: d */
    public Throwable f9112d;

    public ok1(pk1 pk1Var, bd2 bd2Var) {
        this.f9109a = pk1Var;
        this.f9110b = bd2Var;
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public final void mo2746a() {
        ua0.m7667q(this, this.f9110b.m1017b(this));
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public final void mo2747b(ra0 ra0Var) {
        if (ua0.m7668s(this, ra0Var)) {
            this.f9109a.mo2747b(this);
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        ua0.m7665a(this);
    }

    @Override // p000.pk1, p000.gh2
    public final void onError(Throwable th) {
        this.f9112d = th;
        ua0.m7667q(this, this.f9110b.m1017b(this));
    }

    @Override // p000.pk1, p000.gh2
    public final void onSuccess(Object obj) {
        this.f9111c = obj;
        ua0.m7667q(this, this.f9110b.m1017b(this));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.f9112d;
        pk1 pk1Var = this.f9109a;
        if (th != null) {
            this.f9112d = null;
            pk1Var.onError(th);
            return;
        }
        Object obj = this.f9111c;
        if (obj == null) {
            pk1Var.mo2746a();
        } else {
            this.f9111c = null;
            pk1Var.onSuccess(obj);
        }
    }
}
