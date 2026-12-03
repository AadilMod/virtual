package p000;

/* JADX INFO: loaded from: classes.dex */
public final class hg0 implements j82 {

    /* JADX INFO: renamed from: a */
    public final boolean f4957a;

    /* JADX INFO: renamed from: b */
    public final boolean f4958b;

    /* JADX INFO: renamed from: c */
    public final j82 f4959c;

    /* JADX INFO: renamed from: d */
    public final bg0 f4960d;

    /* JADX INFO: renamed from: e */
    public final na1 f4961e;

    /* JADX INFO: renamed from: f */
    public int f4962f;

    /* JADX INFO: renamed from: m */
    public boolean f4963m;

    public hg0(j82 j82Var, boolean z, boolean z2, na1 na1Var, bg0 bg0Var) {
        f40.m2929f(j82Var, "Argument must not be null");
        this.f4959c = j82Var;
        this.f4957a = z;
        this.f4958b = z2;
        this.f4961e = na1Var;
        f40.m2929f(bg0Var, "Argument must not be null");
        this.f4960d = bg0Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3706a() {
        if (this.f4963m) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f4962f++;
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: b */
    public final int mo3707b() {
        return this.f4959c.mo3707b();
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: c */
    public final Class mo3708c() {
        return this.f4959c.mo3708c();
    }

    /* JADX INFO: renamed from: d */
    public final void m3709d() {
        boolean z;
        synchronized (this) {
            int i = this.f4962f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f4962f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f4960d.m1040e(this.f4961e, this);
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: e */
    public final synchronized void mo3710e() {
        if (this.f4962f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f4963m) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f4963m = true;
        if (this.f4958b) {
            this.f4959c.mo3710e();
        }
    }

    @Override // p000.j82
    public final Object get() {
        return this.f4959c.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f4957a + ", listener=" + this.f4960d + ", key=" + this.f4961e + ", acquired=" + this.f4962f + ", isRecycled=" + this.f4963m + ", resource=" + this.f4959c + '}';
    }
}
