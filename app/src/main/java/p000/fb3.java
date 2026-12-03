package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fb3 extends pb3 {

    /* JADX INFO: renamed from: c */
    public final transient int f3868c;

    /* JADX INFO: renamed from: d */
    public final transient int f3869d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ pb3 f3870e;

    public fb3(pb3 pb3Var, int i, int i2) {
        this.f3870e = pb3Var;
        this.f3868c = i;
        this.f3869d = i2;
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: d */
    public final int mo151d() {
        return this.f3870e.mo152q() + this.f3868c + this.f3869d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ye3.m8830J(i, this.f3869d);
        return this.f3870e.get(i + this.f3868c);
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: q */
    public final int mo152q() {
        return this.f3870e.mo152q() + this.f3868c;
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: s */
    public final Object[] mo153s() {
        return this.f3870e.mo153s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3869d;
    }

    @Override // p000.pb3, java.util.List
    /* JADX INFO: renamed from: t */
    public final pb3 subList(int i, int i2) {
        ye3.m8832M(i, i2, this.f3869d);
        int i3 = this.f3868c;
        return this.f3870e.subList(i + i3, i2 + i3);
    }
}
