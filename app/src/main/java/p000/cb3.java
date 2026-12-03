package p000;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class cb3 extends AbstractC0878tk implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f1642b;

    /* JADX INFO: renamed from: c */
    public int f1643c;

    /* JADX INFO: renamed from: d */
    public final pb3 f1644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb3(pb3 pb3Var, int i) {
        super(3);
        int size = pb3Var.size();
        ye3.m8831L(i, size);
        this.f1642b = size;
        this.f1643c = i;
        this.f1644d = pb3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m1373b(int i) {
        return this.f1644d.get(i);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f1643c < this.f1642b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1643c > 0;
    }

    @Override // p000.AbstractC0878tk, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        int i = this.f1643c;
        this.f1643c = i + 1;
        return m1373b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1643c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            p41.m6411k();
            return null;
        }
        int i = this.f1643c - 1;
        this.f1643c = i;
        return m1373b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1643c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
