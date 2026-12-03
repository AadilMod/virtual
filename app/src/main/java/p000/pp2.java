package p000;

/* JADX INFO: loaded from: classes.dex */
public final class pp2 extends np2 {

    /* JADX INFO: renamed from: c */
    public final Runnable f10435c;

    public pp2(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.f10435c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10435c.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f10435c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(f40.m2937l(runnable));
        sb.append(", ");
        sb.append(this.f8639a);
        sb.append(", ");
        sb.append(this.f8640b ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
