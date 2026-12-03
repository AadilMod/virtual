package p000;

import java.util.ListIterator;

/* JADX INFO: renamed from: k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0515k0 extends AbstractC0878tk implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f6463b;

    /* JADX INFO: renamed from: c */
    public int f6464c;

    public AbstractC0515k0(int i, int i2) {
        super(1);
        wx0.m8389m(i2, i);
        this.f6463b = i;
        this.f6464c = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo4615b(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6464c < this.f6463b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6464c > 0;
    }

    @Override // p000.AbstractC0878tk, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        int i = this.f6464c;
        this.f6464c = i + 1;
        return mo4615b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6464c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            p41.m6411k();
            return null;
        }
        int i = this.f6464c - 1;
        this.f6464c = i;
        return mo4615b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6464c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
