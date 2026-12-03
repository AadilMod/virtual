package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kg3 extends lg3 {

    /* JADX INFO: renamed from: e */
    public final transient int f6778e;

    /* JADX INFO: renamed from: f */
    public final transient int f6779f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ lg3 f6780m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg3(lg3 lg3Var, int i, int i2) {
        super(1);
        this.f6780m = lg3Var;
        this.f6778e = i;
        this.f6779f = i2;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: d */
    public final int mo3391d() {
        return this.f6780m.mo2219s() + this.f6778e + this.f6779f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC0694on.m6251s(i, this.f6779f);
        return this.f6780m.get(i + this.f6778e);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: s */
    public final int mo2219s() {
        return this.f6780m.mo2219s() + this.f6778e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6779f;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: v */
    public final Object[] mo3392v() {
        return this.f6780m.mo3392v();
    }

    @Override // p000.lg3, java.util.List
    /* JADX INFO: renamed from: y */
    public final lg3 subList(int i, int i2) {
        AbstractC0694on.m6258z(i, i2, this.f6779f);
        int i3 = this.f6778e;
        return this.f6780m.subList(i + i3, i2 + i3);
    }
}
