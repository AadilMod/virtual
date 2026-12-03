package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class x02 extends AbstractList implements RandomAccess, y61 {

    /* JADX INFO: renamed from: d */
    public static final x02 f14187d = new x02(new Object[0], 0, false);

    /* JADX INFO: renamed from: a */
    public boolean f14188a;

    /* JADX INFO: renamed from: b */
    public Object[] f14189b;

    /* JADX INFO: renamed from: c */
    public int f14190c;

    public x02(Object[] objArr, int i, boolean z) {
        this.f14188a = z;
        this.f14189b = objArr;
        this.f14190c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m8430a(int i) {
        if (i < 0 || i >= this.f14190c) {
            p41.m6404c(this.f14190c, li2.m5072m("Index:", i, ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m8431d();
        if (i < 0 || i > (i2 = this.f14190c)) {
            p41.m6404c(this.f14190c, li2.m5072m("Index:", i, ", Size:"));
            return;
        }
        Object[] objArr = this.f14189b;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f14189b, i, objArr2, i + 1, this.f14190c - i);
            this.f14189b = objArr2;
        }
        this.f14189b[i] = obj;
        this.f14190c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m8431d();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m8431d();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m8431d() {
        if (this.f14188a) {
            return;
        }
        pt1.m6570b();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m8430a(i);
        return this.f14189b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: q */
    public final x02 m8432q(int i) {
        if (i >= this.f14190c) {
            return new x02(Arrays.copyOf(this.f14189b, i), this.f14190c, true);
        }
        pt1.m6578l();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m8431d();
        m8430a(i);
        Object[] objArr = this.f14189b;
        Object obj = objArr[i];
        int i2 = this.f14190c;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f14190c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        m8431d();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        m8431d();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m8431d();
        m8430a(i);
        Object[] objArr = this.f14189b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14190c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m8431d();
        return super.addAll(i, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m8431d();
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m8431d();
        int i = this.f14190c;
        Object[] objArr = this.f14189b;
        if (i == objArr.length) {
            this.f14189b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f14189b;
        int i2 = this.f14190c;
        this.f14190c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
