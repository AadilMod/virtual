package p000;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class y31 extends w31 implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final zq0 f14711b = new zq0(o62.f8875e, 0);

    /* JADX INFO: renamed from: A */
    public static o62 m8727A(Object obj) {
        return m8730x(obj);
    }

    /* JADX INFO: renamed from: v */
    public static o62 m8728v(int i, Object[] objArr) {
        return i == 0 ? o62.f8875e : new o62(i, objArr);
    }

    /* JADX INFO: renamed from: w */
    public static C0477j m8729w() {
        C0477j c0477j = new C0477j();
        iw2.m4257g(4, "initialCapacity");
        c0477j.f5904c = new Object[4];
        c0477j.f5902a = 0;
        return c0477j;
    }

    /* JADX INFO: renamed from: x */
    public static o62 m8730x(Object... objArr) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (objArr[i] == null) {
                C0933v1.m7865l(hl0.m3740e(i, "at index "));
                return null;
            }
        }
        return m8728v(objArr.length, objArr);
    }

    /* JADX INFO: renamed from: y */
    public static y31 m8731y(AbstractList abstractList) {
        return m8730x(abstractList.toArray());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: B */
    public y31 subList(int i, int i2) {
        wx0.m8390n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? o62.f8875e : new x31(this, i, i3);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: d */
    public int mo5808d(Object[] objArr) {
        int size = size();
        for (int i = 0; i < size; i++) {
            objArr[i] = get(i);
        }
        return size;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && Objects.equals(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (Objects.equals(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final zq0 listIterator(int i) {
        wx0.m8389m(i, size());
        return isEmpty() ? f14711b : new zq0(this, i);
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: a */
    public final y31 mo57a() {
        return this;
    }
}
