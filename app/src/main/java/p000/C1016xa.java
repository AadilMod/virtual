package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: xa */
/* JADX INFO: loaded from: classes.dex */
public final class C1016xa implements Collection, Set, ga1 {

    /* JADX INFO: renamed from: a */
    public int[] f14303a;

    /* JADX INFO: renamed from: b */
    public Object[] f14304b;

    /* JADX INFO: renamed from: c */
    public int f14305c;

    public C1016xa(int i) {
        this.f14303a = v41.f13139b;
        this.f14304b = v41.f13140c;
        if (i > 0) {
            this.f14303a = new int[i];
            this.f14304b = new Object[i];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iM6902m;
        int i2 = this.f14305c;
        if (obj == null) {
            iM6902m = r43.m6902m(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iM6902m = r43.m6902m(this, obj, iHashCode);
        }
        if (iM6902m >= 0) {
            return false;
        }
        int i3 = ~iM6902m;
        int[] iArr = this.f14303a;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.f14304b;
            int[] iArr2 = new int[i4];
            this.f14303a = iArr2;
            this.f14304b = new Object[i4];
            if (i2 != this.f14305c) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                AbstractC0380gb.m3309S(0, 0, iArr.length, iArr, iArr2);
                AbstractC0380gb.m3311U(0, objArr.length, 6, objArr, this.f14304b);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.f14303a;
            int i5 = i3 + 1;
            AbstractC0380gb.m3309S(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.f14304b;
            AbstractC0380gb.m3310T(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.f14305c;
        if (i2 == i6) {
            int[] iArr4 = this.f14303a;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.f14304b[i3] = obj;
                this.f14305c = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.f14305c;
        int i = this.f14305c;
        int[] iArr = this.f14303a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f14304b;
            int[] iArr2 = new int[size];
            this.f14303a = iArr2;
            this.f14304b = new Object[size];
            if (i > 0) {
                AbstractC0380gb.m3309S(0, 0, i, iArr, iArr2);
                AbstractC0380gb.m3311U(0, this.f14305c, 6, objArr, this.f14304b);
            }
        }
        if (this.f14305c != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f14305c != 0) {
            this.f14303a = v41.f13139b;
            this.f14304b = v41.f13140c;
            this.f14305c = 0;
        }
        if (this.f14305c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? r43.m6902m(this, null, 0) : r43.m6902m(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final Object m8515d(int i) {
        int i2 = this.f14305c;
        Object[] objArr = this.f14304b;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.f14303a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                AbstractC0380gb.m3309S(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.f14304b;
                AbstractC0380gb.m3310T(i, i4, i2, objArr2, objArr2);
            }
            this.f14304b[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.f14303a = iArr2;
            this.f14304b = new Object[i5];
            if (i > 0) {
                AbstractC0380gb.m3309S(0, 0, i, iArr, iArr2);
                AbstractC0380gb.m3311U(0, i, 6, objArr, this.f14304b);
            }
            if (i < i3) {
                int i6 = i + 1;
                AbstractC0380gb.m3309S(i, i6, i2, iArr, this.f14303a);
                AbstractC0380gb.m3310T(i, i6, i2, objArr, this.f14304b);
            }
        }
        if (i2 != this.f14305c) {
            throw new ConcurrentModificationException();
        }
        this.f14305c = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f14305c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.f14305c;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.f14304b[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f14303a;
        int i = this.f14305c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f14305c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0793ra(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM6902m = obj == null ? r43.m6902m(this, null, 0) : r43.m6902m(this, obj, obj.hashCode());
        if (iM6902m < 0) {
            return false;
        }
        m8515d(iM6902m);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.f14305c - 1; -1 < i; i--) {
            if (!collection.contains(this.f14304b[i])) {
                m8515d(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f14305c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i = this.f14305c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        AbstractC0380gb.m3310T(0, 0, this.f14305c, this.f14304b, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f14305c * 14);
        sb.append('{');
        int i = this.f14305c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f14304b[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC0380gb.m3313W(0, this.f14305c, this.f14304b);
    }
}
