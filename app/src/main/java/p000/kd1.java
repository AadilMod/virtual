package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class kd1 extends AbstractC0858t0 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public Object[] f6736a;

    /* JADX INFO: renamed from: b */
    public final int f6737b;

    /* JADX INFO: renamed from: c */
    public int f6738c;

    /* JADX INFO: renamed from: d */
    public final kd1 f6739d;

    /* JADX INFO: renamed from: e */
    public final ld1 f6740e;

    public kd1(Object[] objArr, int i, int i2, kd1 kd1Var, ld1 ld1Var) {
        objArr.getClass();
        ld1Var.getClass();
        this.f6736a = objArr;
        this.f6737b = i;
        this.f6738c = i2;
        this.f6739d = kd1Var;
        this.f6740e = ld1Var;
        ((AbstractList) this).modCount = ((AbstractList) ld1Var).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m4716w();
        m4715v();
        int i2 = this.f6738c;
        if (i < 0 || i > i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        } else {
            m4714u(this.f6737b + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        m4716w();
        m4715v();
        int i2 = this.f6738c;
        if (i < 0 || i > i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return false;
        }
        int size = collection.size();
        m4713t(this.f6737b + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m4716w();
        m4715v();
        m4718y(this.f6737b, this.f6738c);
    }

    @Override // p000.AbstractC0858t0
    /* JADX INFO: renamed from: d */
    public final int mo3656d() {
        m4715v();
        return this.f6738c;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m4715v();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f6736a;
            int i = this.f6738c;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (mb1.m5298b(objArr[this.f6737b + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m4715v();
        int i2 = this.f6738c;
        if (i >= 0 && i < i2) {
            return this.f6736a[this.f6737b + i];
        }
        p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m4715v();
        Object[] objArr = this.f6736a;
        int i = this.f6738c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.f6737b + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m4715v();
        for (int i = 0; i < this.f6738c; i++) {
            if (mb1.m5298b(this.f6736a[this.f6737b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m4715v();
        return this.f6738c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m4715v();
        for (int i = this.f6738c - 1; i >= 0; i--) {
            if (mb1.m5298b(this.f6736a[this.f6737b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m4715v();
        int i2 = this.f6738c;
        if (i >= 0 && i <= i2) {
            return new jd1(this, i);
        }
        p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // p000.AbstractC0858t0
    /* JADX INFO: renamed from: q */
    public final Object mo3657q(int i) {
        m4716w();
        m4715v();
        int i2 = this.f6738c;
        if (i >= 0 && i < i2) {
            return m4717x(this.f6737b + i);
        }
        p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m4716w();
        m4715v();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo3657q(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        m4716w();
        m4715v();
        return m4719z(this.f6737b, this.f6738c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m4716w();
        m4715v();
        return m4719z(this.f6737b, this.f6738c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m4716w();
        m4715v();
        int i2 = this.f6738c;
        if (i < 0 || i >= i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return null;
        }
        Object[] objArr = this.f6736a;
        int i3 = this.f6737b;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        yx0.m8962c(i, i2, this.f6738c);
        return new kd1(this.f6736a, this.f6737b + i, i2 - i, this, this.f6740e);
    }

    /* JADX INFO: renamed from: t */
    public final void m4713t(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        ld1 ld1Var = this.f6740e;
        kd1 kd1Var = this.f6739d;
        if (kd1Var != null) {
            kd1Var.m4713t(i, collection, i2);
        } else {
            ld1 ld1Var2 = ld1.f7190d;
            ld1Var.m5016t(i, collection, i2);
        }
        this.f6736a = ld1Var.f7191a;
        this.f6738c += i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        m4715v();
        int length = objArr.length;
        int i = this.f6738c;
        Object[] objArr2 = this.f6736a;
        int i2 = this.f6737b;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        AbstractC0380gb.m3310T(0, i2, i + i2, objArr2, objArr);
        int i3 = this.f6738c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m4715v();
        return iw2.m4252a(this.f6736a, this.f6737b, this.f6738c, this);
    }

    /* JADX INFO: renamed from: u */
    public final void m4714u(int i, Object obj) {
        ((AbstractList) this).modCount++;
        ld1 ld1Var = this.f6740e;
        kd1 kd1Var = this.f6739d;
        if (kd1Var != null) {
            kd1Var.m4714u(i, obj);
        } else {
            ld1 ld1Var2 = ld1.f7190d;
            ld1Var.m5017u(i, obj);
        }
        this.f6736a = ld1Var.f7191a;
        this.f6738c++;
    }

    /* JADX INFO: renamed from: v */
    public final void m4715v() {
        if (((AbstractList) this.f6740e).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m4716w() {
        if (this.f6740e.f7193c) {
            pt1.m6570b();
        }
    }

    /* JADX INFO: renamed from: x */
    public final Object m4717x(int i) {
        Object objM5020x;
        ((AbstractList) this).modCount++;
        kd1 kd1Var = this.f6739d;
        if (kd1Var != null) {
            objM5020x = kd1Var.m4717x(i);
        } else {
            ld1 ld1Var = ld1.f7190d;
            objM5020x = this.f6740e.m5020x(i);
        }
        this.f6738c--;
        return objM5020x;
    }

    /* JADX INFO: renamed from: y */
    public final void m4718y(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        kd1 kd1Var = this.f6739d;
        if (kd1Var != null) {
            kd1Var.m4718y(i, i2);
        } else {
            ld1 ld1Var = ld1.f7190d;
            this.f6740e.m5021y(i, i2);
        }
        this.f6738c -= i2;
    }

    /* JADX INFO: renamed from: z */
    public final int m4719z(int i, int i2, Collection collection, boolean z) {
        int iM5022z;
        kd1 kd1Var = this.f6739d;
        if (kd1Var != null) {
            iM5022z = kd1Var.m4719z(i, i2, collection, z);
        } else {
            ld1 ld1Var = ld1.f7190d;
            iM5022z = this.f6740e.m5022z(i, i2, collection, z);
        }
        if (iM5022z > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f6738c -= iM5022z;
        return iM5022z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4716w();
        m4715v();
        m4714u(this.f6737b + this.f6738c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m4715v();
        Object[] objArr = this.f6736a;
        int i = this.f6738c;
        int i2 = this.f6737b;
        return AbstractC0380gb.m3313W(i2, i + i2, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m4716w();
        m4715v();
        int size = collection.size();
        m4713t(this.f6737b + this.f6738c, collection, size);
        return size > 0;
    }
}
