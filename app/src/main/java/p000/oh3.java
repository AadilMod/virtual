package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class oh3 extends qg3 {

    /* JADX INFO: renamed from: f */
    public final transient Object f9041f;

    public oh3(Object obj) {
        super(1);
        this.f9041f = obj;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: a */
    public final int mo3390a(Object[] objArr) {
        objArr[0] = this.f9041f;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f9041f.equals(obj);
    }

    @Override // p000.qg3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9041f.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new bh3(this.f9041f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return hl0.m3742g("[", this.f9041f.toString(), "]");
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: u */
    public final AbstractC0878tk mo4104u() {
        return new bh3(this.f9041f);
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: x */
    public final lg3 mo4789x() {
        Object[] objArr = {this.f9041f};
        for (int i = 0; i < 1; i++) {
            tf3 tf3Var = lg3.f7235d;
            if (objArr[i] == null) {
                C0933v1.m7865l(hl0.m3740e(i, "at index "));
                return null;
            }
        }
        return lg3.m5042z(1, objArr);
    }
}
