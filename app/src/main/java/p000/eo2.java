package p000;

/* JADX INFO: loaded from: classes.dex */
public final class eo2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f3595a;

    /* JADX INFO: renamed from: b */
    public boolean f3596b;

    /* JADX INFO: renamed from: c */
    public boolean f3597c;

    public eo2(Runnable runnable) {
        this.f3595a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3596b) {
            return;
        }
        this.f3597c = true;
        this.f3595a.run();
    }
}
