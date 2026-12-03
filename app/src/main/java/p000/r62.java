package p000;

/* JADX INFO: loaded from: classes.dex */
public final class r62 extends a41 {

    /* JADX INFO: renamed from: c */
    public final transient t62 f11383c;

    /* JADX INFO: renamed from: d */
    public final transient s62 f11384d;

    public r62(t62 t62Var, s62 s62Var) {
        this.f11383c = t62Var;
        this.f11384d = s62Var;
    }

    @Override // p000.a41, p000.w31
    /* JADX INFO: renamed from: a */
    public final y31 mo57a() {
        return this.f11384d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11383c.get(obj) != null;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: d */
    public final int mo5808d(Object[] objArr) {
        return this.f11384d.mo5808d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f11383c.f12271f;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return true;
    }

    @Override // p000.a41
    /* JADX INFO: renamed from: z */
    public final AbstractC0878tk iterator() {
        return this.f11384d.listIterator(0);
    }
}
