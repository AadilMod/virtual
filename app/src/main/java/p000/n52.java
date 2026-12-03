package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n52 {

    /* JADX INFO: renamed from: a */
    public int f8220a;

    /* JADX INFO: renamed from: b */
    public int f8221b;

    /* JADX INFO: renamed from: c */
    public int f8222c;

    /* JADX INFO: renamed from: d */
    public int f8223d;

    /* JADX INFO: renamed from: e */
    public int f8224e;

    /* JADX INFO: renamed from: f */
    public boolean f8225f;

    /* JADX INFO: renamed from: g */
    public boolean f8226g;

    /* JADX INFO: renamed from: h */
    public boolean f8227h;

    /* JADX INFO: renamed from: i */
    public boolean f8228i;

    /* JADX INFO: renamed from: j */
    public boolean f8229j;

    /* JADX INFO: renamed from: k */
    public boolean f8230k;

    /* JADX INFO: renamed from: l */
    public int f8231l;

    /* JADX INFO: renamed from: m */
    public long f8232m;

    /* JADX INFO: renamed from: n */
    public int f8233n;

    /* JADX INFO: renamed from: a */
    public final void m5545a(int i) {
        if ((this.f8223d & i) != 0) {
            return;
        }
        pt1.m6576j("Layout state should be one of ", Integer.toBinaryString(i), " but it is ", Integer.toBinaryString(this.f8223d));
    }

    /* JADX INFO: renamed from: b */
    public final int m5546b() {
        return this.f8226g ? this.f8221b - this.f8222c : this.f8224e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f8220a + ", mData=null, mItemCount=" + this.f8224e + ", mIsMeasuring=" + this.f8228i + ", mPreviousLayoutItemCount=" + this.f8221b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f8222c + ", mStructureChanged=" + this.f8225f + ", mInPreLayout=" + this.f8226g + ", mRunSimpleAnimations=" + this.f8229j + ", mRunPredictiveAnimations=" + this.f8230k + '}';
    }
}
