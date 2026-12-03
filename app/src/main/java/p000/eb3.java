package p000;

/* JADX INFO: loaded from: classes.dex */
public final class eb3 extends ob3 {

    /* JADX INFO: renamed from: e */
    public final transient int f3402e;

    /* JADX INFO: renamed from: f */
    public final transient int f3403f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ob3 f3404m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb3(ob3 ob3Var, int i, int i2) {
        super(0);
        this.f3404m = ob3Var;
        this.f3402e = i;
        this.f3403f = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        e20.m2546g0(i, this.f3403f);
        return this.f3404m.get(i + this.f3402e);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: q */
    public final Object[] mo2218q() {
        return this.f3404m.mo2218q();
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: s */
    public final int mo2219s() {
        return this.f3404m.mo2219s() + this.f3402e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3403f;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: t */
    public final int mo2220t() {
        return this.f3404m.mo2219s() + this.f3402e + this.f3403f;
    }

    @Override // p000.ob3, java.util.List
    /* JADX INFO: renamed from: y */
    public final ob3 subList(int i, int i2) {
        e20.m2552j0(i, i2, this.f3403f);
        int i3 = this.f3402e;
        return this.f3404m.subList(i + i3, i2 + i3);
    }
}
