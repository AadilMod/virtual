package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qh2 extends a41 {

    /* JADX INFO: renamed from: c */
    public final transient Object f10985c;

    public qh2(Object obj) {
        this.f10985c = obj;
    }

    @Override // p000.a41, p000.w31
    /* JADX INFO: renamed from: a */
    public final y31 mo57a() {
        return y31.m8727A(this.f10985c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f10985c.equals(obj);
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: d */
    public final int mo5808d(Object[] objArr) {
        objArr[0] = this.f10985c;
        return 1;
    }

    @Override // p000.a41, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f10985c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f10985c.toString() + ']';
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return false;
    }

    @Override // p000.a41
    /* JADX INFO: renamed from: z */
    public final AbstractC0878tk iterator() {
        return new t81(this.f10985c);
    }
}
