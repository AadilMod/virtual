package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ah0 extends ch0 {

    /* JADX INFO: renamed from: c */
    public final C0464im f273c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ eh0 f274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah0(eh0 eh0Var, long j, C0464im c0464im) {
        super(j);
        this.f274d = eh0Var;
        this.f273c = c0464im;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f273c.m4160D(this.f274d);
    }

    @Override // p000.ch0
    public final String toString() {
        return super.toString() + this.f273c;
    }
}
