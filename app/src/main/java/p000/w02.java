package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class w02 extends AbstractC0932v0 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f13669d;

    /* JADX INFO: renamed from: e */
    public static final w02 f13670e;

    /* JADX INFO: renamed from: b */
    public Object[] f13671b;

    /* JADX INFO: renamed from: c */
    public int f13672c;

    static {
        Object[] objArr = new Object[0];
        f13669d = objArr;
        f13670e = new w02(objArr, 0, false);
    }

    public w02(Object[] objArr, int i, boolean z) {
        super(z);
        this.f13671b = objArr;
        this.f13672c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m7853a();
        if (i < 0 || i > (i2 = this.f13672c)) {
            p41.m6404c(this.f13672c, li2.m5072m("Index:", i, ", Size:"));
            return;
        }
        Object[] objArr = this.f13671b;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[ky2.m4901b(objArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f13671b, 0, objArr2, 0, i);
            System.arraycopy(this.f13671b, i, objArr2, i + 1, this.f13672c - i);
            this.f13671b = objArr2;
        }
        this.f13671b[i] = obj;
        this.f13672c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: c */
    public final x61 mo5804c(int i) {
        if (i >= this.f13672c) {
            return new w02(i == 0 ? f13669d : Arrays.copyOf(this.f13671b, i), this.f13672c, true);
        }
        pt1.m6578l();
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m8117d(int i) {
        if (i < 0 || i >= this.f13672c) {
            p41.m6404c(this.f13672c, li2.m5072m("Index:", i, ", Size:"));
        }
    }

    @Override // p000.AbstractC0932v0, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i = this.f13672c;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof w02)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.f13671b[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        w02 w02Var = (w02) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.f13671b[i3].equals(w02Var.f13671b[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m8117d(i);
        return this.f13671b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.f13672c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.f13671b[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // p000.AbstractC0932v0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m7853a();
        m8117d(i);
        Object[] objArr = this.f13671b;
        Object obj = objArr[i];
        int i2 = this.f13672c;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f13672c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m7853a();
        m8117d(i);
        Object[] objArr = this.f13671b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13672c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m7853a();
        int i = this.f13672c;
        Object[] objArr = this.f13671b;
        if (i == objArr.length) {
            this.f13671b = Arrays.copyOf(this.f13671b, ky2.m4901b(objArr.length, 3, 2, 1, 10));
        }
        Object[] objArr2 = this.f13671b;
        int i2 = this.f13672c;
        this.f13672c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
