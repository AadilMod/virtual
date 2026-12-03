package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lf1 implements j82, aj0 {

    /* JADX INFO: renamed from: e */
    public static final o51 f7216e = f40.m2954w(20, new po2(29));

    /* JADX INFO: renamed from: a */
    public final wj2 f7217a = new wj2();

    /* JADX INFO: renamed from: b */
    public j82 f7218b;

    /* JADX INFO: renamed from: c */
    public boolean f7219c;

    /* JADX INFO: renamed from: d */
    public boolean f7220d;

    /* JADX INFO: renamed from: a */
    public final synchronized void m5039a() {
        this.f7217a.m8282a();
        if (!this.f7219c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f7219c = false;
        if (this.f7220d) {
            mo3710e();
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: b */
    public final int mo3707b() {
        return this.f7218b.mo3707b();
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: c */
    public final Class mo3708c() {
        return this.f7218b.mo3708c();
    }

    @Override // p000.aj0
    /* JADX INFO: renamed from: d */
    public final wj2 mo231d() {
        return this.f7217a;
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: e */
    public final synchronized void mo3710e() {
        this.f7217a.m8282a();
        this.f7220d = true;
        if (!this.f7219c) {
            this.f7218b.mo3710e();
            this.f7218b = null;
            f7216e.mo5507c(this);
        }
    }

    @Override // p000.j82
    public final Object get() {
        return this.f7218b.get();
    }
}
