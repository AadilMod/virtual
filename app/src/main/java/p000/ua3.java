package p000;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class ua3 extends AbstractC0878tk implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f12719b;

    /* JADX INFO: renamed from: c */
    public int f12720c;

    /* JADX INFO: renamed from: d */
    public final ob3 f12721d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua3(ob3 ob3Var, int i) {
        super(2);
        int size = ob3Var.size();
        if (i < 0 || i > size) {
            p41.m6406e(e20.m2554k0(i, size, "index"));
            throw null;
        }
        this.f12719b = size;
        this.f12720c = i;
        this.f12721d = ob3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m7673b(int i) {
        return this.f12721d.get(i);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12720c < this.f12719b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12720c > 0;
    }

    @Override // p000.AbstractC0878tk, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        int i = this.f12720c;
        this.f12720c = i + 1;
        return m7673b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12720c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            p41.m6411k();
            return null;
        }
        int i = this.f12720c - 1;
        this.f12720c = i;
        return m7673b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12720c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
