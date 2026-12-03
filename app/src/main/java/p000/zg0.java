package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class zg0 extends AbstractC0256cy {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f15485f = 0;

    /* JADX INFO: renamed from: c */
    public long f15486c;

    /* JADX INFO: renamed from: d */
    public boolean f15487d;

    /* JADX INFO: renamed from: e */
    public C0416ha f15488e;

    /* JADX INFO: renamed from: A */
    public final void m9185A(boolean z) {
        this.f15486c = (z ? 4294967296L : 1L) + this.f15486c;
        if (z) {
            return;
        }
        this.f15487d = true;
    }

    /* JADX INFO: renamed from: B */
    public abstract long mo2703B();

    /* JADX INFO: renamed from: C */
    public final boolean m9186C() {
        C0416ha c0416ha = this.f15488e;
        if (c0416ha == null) {
            return false;
        }
        ha0 ha0Var = (ha0) (c0416ha.isEmpty() ? null : c0416ha.removeFirst());
        if (ha0Var == null) {
            return false;
        }
        ha0Var.run();
        return true;
    }

    public abstract void shutdown();

    /* JADX INFO: renamed from: z */
    public final void m9187z(boolean z) {
        long j = this.f15486c - (z ? 4294967296L : 1L);
        this.f15486c = j;
        if (j <= 0 && this.f15487d) {
            shutdown();
        }
    }
}
