package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bb3 extends ob3 {

    /* JADX INFO: renamed from: e */
    public final transient ob3 f1232e;

    public bb3(ob3 ob3Var) {
        super(0);
        this.f1232e = ob3Var;
    }

    @Override // p000.ob3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f1232e.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        ob3 ob3Var = this.f1232e;
        e20.m2546g0(i, ob3Var.size());
        return ob3Var.get((ob3Var.size() - 1) - i);
    }

    @Override // p000.ob3, java.util.List
    public final int indexOf(Object obj) {
        ob3 ob3Var = this.f1232e;
        int iLastIndexOf = ob3Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (ob3Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p000.ob3, java.util.List
    public final int lastIndexOf(Object obj) {
        ob3 ob3Var = this.f1232e;
        int iIndexOf = ob3Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (ob3Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1232e.size();
    }

    @Override // p000.ob3
    /* JADX INFO: renamed from: x */
    public final ob3 mo1010x() {
        return this.f1232e;
    }

    @Override // p000.ob3, java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ob3 subList(int i, int i2) {
        ob3 ob3Var = this.f1232e;
        e20.m2552j0(i, i2, ob3Var.size());
        return ob3Var.subList(ob3Var.size() - i2, ob3Var.size() - i).mo1010x();
    }
}
