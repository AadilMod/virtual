package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ht1 extends lt2 implements vc2 {

    /* JADX INFO: renamed from: q */
    public final Object f5221q;

    public ht1(Object obj) {
        this.f5221q = obj;
    }

    @Override // p000.lt2
    /* JADX INFO: renamed from: L */
    public final void mo2391L(jt1 jt1Var) {
        it1 it1Var = new it1(jt1Var, this.f5221q);
        jt1Var.mo723b(it1Var);
        it1Var.run();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f5221q;
    }
}
