package p000;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class jd1 implements ListIterator, ga1 {

    /* JADX INFO: renamed from: b */
    public int f6137b;

    /* JADX INFO: renamed from: d */
    public int f6139d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0858t0 f6140e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6136a = 0;

    /* JADX INFO: renamed from: c */
    public int f6138c = -1;

    public jd1(ld1 ld1Var, int i) {
        this.f6140e = ld1Var;
        this.f6137b = i;
        this.f6139d = ((AbstractList) ld1Var).modCount;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.f6136a;
        AbstractC0858t0 abstractC0858t0 = this.f6140e;
        switch (i) {
            case 0:
                m4452b();
                kd1 kd1Var = (kd1) abstractC0858t0;
                int i2 = this.f6137b;
                this.f6137b = i2 + 1;
                kd1Var.add(i2, obj);
                this.f6138c = -1;
                this.f6139d = ((AbstractList) kd1Var).modCount;
                break;
            default:
                m4453c();
                ld1 ld1Var = (ld1) abstractC0858t0;
                int i3 = this.f6137b;
                this.f6137b = i3 + 1;
                ld1Var.add(i3, obj);
                this.f6138c = -1;
                this.f6139d = ((AbstractList) ld1Var).modCount;
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4452b() {
        if (((AbstractList) ((kd1) this.f6140e).f6740e).modCount != this.f6139d) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4453c() {
        if (((AbstractList) ((ld1) this.f6140e)).modCount != this.f6139d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.f6136a;
        AbstractC0858t0 abstractC0858t0 = this.f6140e;
        switch (i) {
            case 0:
                return this.f6137b < ((kd1) abstractC0858t0).f6738c;
            default:
                return this.f6137b < ((ld1) abstractC0858t0).f7192b;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f6136a) {
            case 0:
                return this.f6137b > 0;
            default:
                return this.f6137b > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.f6136a;
        AbstractC0858t0 abstractC0858t0 = this.f6140e;
        switch (i) {
            case 0:
                m4452b();
                int i2 = this.f6137b;
                kd1 kd1Var = (kd1) abstractC0858t0;
                if (i2 >= kd1Var.f6738c) {
                    p41.m6411k();
                    return null;
                }
                this.f6137b = i2 + 1;
                this.f6138c = i2;
                return kd1Var.f6736a[kd1Var.f6737b + i2];
            default:
                m4453c();
                int i3 = this.f6137b;
                ld1 ld1Var = (ld1) abstractC0858t0;
                if (i3 >= ld1Var.f7192b) {
                    p41.m6411k();
                    return null;
                }
                this.f6137b = i3 + 1;
                this.f6138c = i3;
                return ld1Var.f7191a[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f6136a) {
            case 0:
                break;
        }
        return this.f6137b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.f6136a;
        AbstractC0858t0 abstractC0858t0 = this.f6140e;
        switch (i) {
            case 0:
                m4452b();
                int i2 = this.f6137b;
                if (i2 <= 0) {
                    p41.m6411k();
                    return null;
                }
                int i3 = i2 - 1;
                this.f6137b = i3;
                this.f6138c = i3;
                kd1 kd1Var = (kd1) abstractC0858t0;
                return kd1Var.f6736a[kd1Var.f6737b + i3];
            default:
                m4453c();
                int i4 = this.f6137b;
                if (i4 <= 0) {
                    p41.m6411k();
                    return null;
                }
                int i5 = i4 - 1;
                this.f6137b = i5;
                this.f6138c = i5;
                return ((ld1) abstractC0858t0).f7191a[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.f6136a) {
            case 0:
                i = this.f6137b;
                break;
            default:
                i = this.f6137b;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.f6136a;
        AbstractC0858t0 abstractC0858t0 = this.f6140e;
        switch (i) {
            case 0:
                kd1 kd1Var = (kd1) abstractC0858t0;
                m4452b();
                int i2 = this.f6138c;
                if (i2 == -1) {
                    C0933v1.m7860g("Call next() or previous() before removing element from the iterator.");
                } else {
                    kd1Var.mo3657q(i2);
                    this.f6137b = this.f6138c;
                    this.f6138c = -1;
                    this.f6139d = ((AbstractList) kd1Var).modCount;
                }
                break;
            default:
                ld1 ld1Var = (ld1) abstractC0858t0;
                m4453c();
                int i3 = this.f6138c;
                if (i3 == -1) {
                    C0933v1.m7860g("Call next() or previous() before removing element from the iterator.");
                } else {
                    ld1Var.mo3657q(i3);
                    this.f6137b = this.f6138c;
                    this.f6138c = -1;
                    this.f6139d = ((AbstractList) ld1Var).modCount;
                }
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.f6136a;
        AbstractC0858t0 abstractC0858t0 = this.f6140e;
        switch (i) {
            case 0:
                m4452b();
                int i2 = this.f6138c;
                if (i2 == -1) {
                    C0933v1.m7860g("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((kd1) abstractC0858t0).set(i2, obj);
                }
                break;
            default:
                m4453c();
                int i3 = this.f6138c;
                if (i3 == -1) {
                    C0933v1.m7860g("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((ld1) abstractC0858t0).set(i3, obj);
                }
                break;
        }
    }

    public jd1(kd1 kd1Var, int i) {
        this.f6140e = kd1Var;
        this.f6137b = i;
        this.f6139d = ((AbstractList) kd1Var).modCount;
    }
}
