package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jg3 extends lg3 {

    /* JADX INFO: renamed from: e */
    public final transient lg3 f6179e;

    public jg3(lg3 lg3Var) {
        super(1);
        this.f6179e = lg3Var;
    }

    @Override // p000.lg3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f6179e.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        lg3 lg3Var = this.f6179e;
        AbstractC0694on.m6251s(i, lg3Var.size());
        return lg3Var.get((lg3Var.size() - 1) - i);
    }

    @Override // p000.lg3, java.util.List
    public final int indexOf(Object obj) {
        lg3 lg3Var = this.f6179e;
        int iLastIndexOf = lg3Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (lg3Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p000.lg3, java.util.List
    public final int lastIndexOf(Object obj) {
        lg3 lg3Var = this.f6179e;
        int iIndexOf = lg3Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (lg3Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6179e.size();
    }

    @Override // p000.lg3
    /* JADX INFO: renamed from: x */
    public final lg3 mo4475x() {
        return this.f6179e;
    }

    @Override // p000.lg3, java.util.List
    /* JADX INFO: renamed from: y */
    public final lg3 subList(int i, int i2) {
        lg3 lg3Var = this.f6179e;
        AbstractC0694on.m6258z(i, i2, lg3Var.size());
        return lg3Var.subList(lg3Var.size() - i2, lg3Var.size() - i).mo4475x();
    }
}
