package p000;

/* JADX INFO: loaded from: classes.dex */
public final class nk1 extends xj1 implements vc2 {

    /* JADX INFO: renamed from: a */
    public final Object f8516a;

    public nk1(Object obj) {
        this.f8516a = obj;
    }

    @Override // p000.xj1
    /* JADX INFO: renamed from: c */
    public final void mo234c(pk1 pk1Var) {
        pk1Var.mo2747b(ff0.f3909a);
        pk1Var.onSuccess(this.f8516a);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f8516a;
    }
}
