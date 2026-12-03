package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class ld1 extends AbstractC0858t0 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d */
    public static final ld1 f7190d;

    /* JADX INFO: renamed from: a */
    public Object[] f7191a;

    /* JADX INFO: renamed from: b */
    public int f7192b;

    /* JADX INFO: renamed from: c */
    public boolean f7193c;

    static {
        ld1 ld1Var = new ld1(0);
        ld1Var.f7193c = true;
        f7190d = ld1Var;
    }

    public ld1(int i) {
        if (i >= 0) {
            this.f7191a = new Object[i];
        } else {
            pt1.m6581o("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m5018v();
        int i2 = this.f7192b;
        if (i < 0 || i > i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        m5019w(i, 1);
        this.f7191a[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        m5018v();
        int i2 = this.f7192b;
        if (i < 0 || i > i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return false;
        }
        int size = collection.size();
        m5016t(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m5018v();
        m5021y(0, this.f7192b);
    }

    @Override // p000.AbstractC0858t0
    /* JADX INFO: renamed from: d */
    public final int mo3656d() {
        return this.f7192b;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f7191a;
            int i = this.f7192b;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (mb1.m5298b(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.f7192b;
        if (i >= 0 && i < i2) {
            return this.f7191a[i];
        }
        p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f7191a;
        int i = this.f7192b;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.f7192b; i++) {
            if (mb1.m5298b(this.f7191a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f7192b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.f7192b - 1; i >= 0; i--) {
            if (mb1.m5298b(this.f7191a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.f7192b;
        if (i >= 0 && i <= i2) {
            return new jd1(this, i);
        }
        p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // p000.AbstractC0858t0
    /* JADX INFO: renamed from: q */
    public final Object mo3657q(int i) {
        m5018v();
        int i2 = this.f7192b;
        if (i >= 0 && i < i2) {
            return m5020x(i);
        }
        p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m5018v();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo3657q(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        m5018v();
        return m5022z(0, this.f7192b, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m5018v();
        return m5022z(0, this.f7192b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m5018v();
        int i2 = this.f7192b;
        if (i < 0 || i >= i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return null;
        }
        Object[] objArr = this.f7191a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        yx0.m8962c(i, i2, this.f7192b);
        return new kd1(this.f7191a, i, i2 - i, null, this);
    }

    /* JADX INFO: renamed from: t */
    public final void m5016t(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        m5019w(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.f7191a[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.f7192b;
        Object[] objArr2 = this.f7191a;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        AbstractC0380gb.m3310T(0, 0, i, objArr2, objArr);
        int i2 = this.f7192b;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return iw2.m4252a(this.f7191a, 0, this.f7192b, this);
    }

    /* JADX INFO: renamed from: u */
    public final void m5017u(int i, Object obj) {
        ((AbstractList) this).modCount++;
        m5019w(i, 1);
        this.f7191a[i] = obj;
    }

    /* JADX INFO: renamed from: v */
    public final void m5018v() {
        if (this.f7193c) {
            pt1.m6570b();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m5019w(int i, int i2) {
        int i3 = this.f7192b + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f7191a;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.f7191a = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.f7191a;
        AbstractC0380gb.m3310T(i + i2, i, this.f7192b, objArr2, objArr2);
        this.f7192b += i2;
    }

    /* JADX INFO: renamed from: x */
    public final Object m5020x(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f7191a;
        Object obj = objArr[i];
        AbstractC0380gb.m3310T(i, i + 1, this.f7192b, objArr, objArr);
        Object[] objArr2 = this.f7191a;
        int i2 = this.f7192b - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.f7192b--;
        return obj;
    }

    /* JADX INFO: renamed from: y */
    public final void m5021y(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f7191a;
        AbstractC0380gb.m3310T(i, i + i2, this.f7192b, objArr, objArr);
        Object[] objArr2 = this.f7191a;
        int i3 = this.f7192b;
        iw2.m4233E(i3 - i2, i3, objArr2);
        this.f7192b -= i2;
    }

    /* JADX INFO: renamed from: z */
    public final int m5022z(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.f7191a;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.f7191a;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        AbstractC0380gb.m3310T(i + i4, i2 + i, this.f7192b, objArr, objArr);
        Object[] objArr3 = this.f7191a;
        int i7 = this.f7192b;
        iw2.m4233E(i7 - i6, i7, objArr3);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f7192b -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m5018v();
        int i = this.f7192b;
        ((AbstractList) this).modCount++;
        m5019w(i, 1);
        this.f7191a[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC0380gb.m3313W(0, this.f7192b, this.f7191a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m5018v();
        int size = collection.size();
        m5016t(this.f7192b, collection, size);
        return size > 0;
    }
}
