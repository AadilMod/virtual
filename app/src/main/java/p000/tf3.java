package p000;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class tf3 extends AbstractC0878tk implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f12371b;

    /* JADX INFO: renamed from: c */
    public int f12372c;

    /* JADX INFO: renamed from: d */
    public final lg3 f12373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf3(lg3 lg3Var, int i) {
        super(4);
        int size = lg3Var.size();
        if (i < 0 || i > size) {
            p41.m6406e(AbstractC0694on.m6233B(i, size, "index"));
            throw null;
        }
        this.f12371b = size;
        this.f12372c = i;
        this.f12373d = lg3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m7541b(int i) {
        return this.f12373d.get(i);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12372c < this.f12371b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12372c > 0;
    }

    @Override // p000.AbstractC0878tk, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        int i = this.f12372c;
        this.f12372c = i + 1;
        return m7541b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12372c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            p41.m6411k();
            return null;
        }
        int i = this.f12372c - 1;
        this.f12372c = i;
        return m7541b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12372c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
