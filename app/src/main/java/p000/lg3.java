package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class lg3 extends u93 implements List, RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final tf3 f7235d = new tf3(gh3.f4523m, 0);

    /* JADX INFO: renamed from: A */
    public static gh3 m5041A(Object[] objArr) {
        if (objArr.length == 0) {
            return gh3.f4523m;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        for (int i = 0; i < length; i++) {
            if (objArr2[i] == null) {
                C0933v1.m7865l(hl0.m3740e(i, "at index "));
                return null;
            }
        }
        return m5042z(length, objArr2);
    }

    /* JADX INFO: renamed from: z */
    public static gh3 m5042z(int i, Object[] objArr) {
        return i == 0 ? gh3.f4523m : new gh3(i, objArr);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final tf3 listIterator(int i) {
        int size = size();
        if (i >= 0 && i <= size) {
            return isEmpty() ? f7235d : new tf3(this, i);
        }
        p41.m6406e(AbstractC0694on.m6233B(i, size, "index"));
        return null;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: a */
    public int mo3390a(Object[] objArr) {
        int size = size();
        for (int i = 0; i < size; i++) {
            objArr[i] = get(i);
        }
        return size;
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
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (iw2.m4242N(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                tf3 tf3VarListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (tf3VarListIterator.hasNext()) {
                    if (it.hasNext() && iw2.m4242N(tf3VarListIterator.next(), it.next())) {
                    }
                }
                if (!it.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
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
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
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

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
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

    @Override // p000.u93
    /* JADX INFO: renamed from: u */
    public final AbstractC0878tk mo4104u() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: x */
    public lg3 mo4475x() {
        return size() <= 1 ? this : new jg3(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public lg3 subList(int i, int i2) {
        AbstractC0694on.m6258z(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? gh3.f4523m : new kg3(this, i, i3);
    }
}
