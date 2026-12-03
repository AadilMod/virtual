package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class ce3 extends cd3 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d */
    public static final Object[] f1672d;

    /* JADX INFO: renamed from: e */
    public static final ce3 f1673e;

    /* JADX INFO: renamed from: b */
    public Object[] f1674b;

    /* JADX INFO: renamed from: c */
    public int f1675c;

    static {
        Object[] objArr = new Object[0];
        f1672d = objArr;
        f1673e = new ce3(objArr, 0, false);
    }

    public ce3(Object[] objArr, int i, boolean z) {
        this.f1661a = z;
        this.f1674b = objArr;
        this.f1675c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m1379a();
        if (i < 0 || i > (i2 = this.f1675c)) {
            p41.m6406e(li2.m5065f("Index:", i, this.f1675c, ", Size:"));
            return;
        }
        int i3 = i + 1;
        Object[] objArr = this.f1674b;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((length * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f1674b, i, objArr2, i3, this.f1675c - i);
            this.f1674b = objArr2;
        }
        this.f1674b[i] = obj;
        this.f1675c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ ce3 m1381d(int i) {
        if (i >= this.f1675c) {
            return new ce3(i == 0 ? f1672d : Arrays.copyOf(this.f1674b, i), this.f1675c, true);
        }
        pt1.m6578l();
        return null;
    }

    @Override // p000.cd3, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i = this.f1675c;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof ce3)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.f1674b[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        ce3 ce3Var = (ce3) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.f1674b[i3].equals(ce3Var.f1674b[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m1382q(i);
        return this.f1674b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.f1675c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.f1674b[i2].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: q */
    public final void m1382q(int i) {
        if (i < 0 || i >= this.f1675c) {
            p41.m6406e(li2.m5065f("Index:", i, this.f1675c, ", Size:"));
        }
    }

    @Override // p000.cd3, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m1379a();
        m1382q(i);
        Object[] objArr = this.f1674b;
        Object obj = objArr[i];
        int i2 = this.f1675c;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f1675c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m1379a();
        m1382q(i);
        Object[] objArr = this.f1674b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1675c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m1379a();
        int i = this.f1675c;
        Object[] objArr = this.f1674b;
        int length = objArr.length;
        if (i == length) {
            this.f1674b = Arrays.copyOf(objArr, ((length * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f1674b;
        int i2 = this.f1675c;
        this.f1675c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
