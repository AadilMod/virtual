package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bh0 extends ch0 {

    /* JADX INFO: renamed from: c */
    public final ar2 f1290c;

    public bh0(long j, ar2 ar2Var) {
        super(j);
        this.f1290c = ar2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1290c.run();
    }

    @Override // p000.ch0
    public final String toString() {
        return super.toString() + this.f1290c;
    }
}
