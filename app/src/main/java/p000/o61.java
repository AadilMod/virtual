package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class o61 extends AbstractC0932v0 implements w61, RandomAccess, mz1 {

    /* JADX INFO: renamed from: d */
    public static final int[] f8871d;

    /* JADX INFO: renamed from: e */
    public static final o61 f8872e;

    /* JADX INFO: renamed from: b */
    public int[] f8873b;

    /* JADX INFO: renamed from: c */
    public int f8874c;

    static {
        int[] iArr = new int[0];
        f8871d = iArr;
        f8872e = new o61(iArr, 0, false);
    }

    public o61(int[] iArr, int i, boolean z) {
        super(z);
        this.f8873b = iArr;
        this.f8874c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        m7853a();
        if (i < 0 || i > (i2 = this.f8874c)) {
            p41.m6404c(this.f8874c, li2.m5072m("Index:", i, ", Size:"));
            return;
        }
        int[] iArr = this.f8873b;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[ky2.m4901b(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f8873b, 0, iArr2, 0, i);
            System.arraycopy(this.f8873b, i, iArr2, i + 1, this.f8874c - i);
            this.f8873b = iArr2;
        }
        this.f8873b[i] = iIntValue;
        this.f8874c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0932v0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m7853a();
        byte[] bArr = z61.f15270a;
        collection.getClass();
        if (!(collection instanceof o61)) {
            return super.addAll(collection);
        }
        o61 o61Var = (o61) collection;
        int i = o61Var.f8874c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f8874c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f8873b;
        if (i3 > iArr.length) {
            this.f8873b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(o61Var.f8873b, 0, this.f8873b, this.f8874c, o61Var.f8874c);
        this.f8874c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // p000.x61
    /* JADX INFO: renamed from: c */
    public final x61 mo5804c(int i) {
        if (i >= this.f8874c) {
            return new o61(i == 0 ? f8871d : Arrays.copyOf(this.f8873b, i), this.f8874c, true);
        }
        pt1.m6578l();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m5805d(int i) {
        m7853a();
        int i2 = this.f8874c;
        int[] iArr = this.f8873b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[ky2.m4901b(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f8873b, 0, iArr2, 0, this.f8874c);
            this.f8873b = iArr2;
        }
        int[] iArr3 = this.f8873b;
        int i3 = this.f8874c;
        this.f8874c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // p000.AbstractC0932v0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o61)) {
            return super.equals(obj);
        }
        o61 o61Var = (o61) obj;
        if (this.f8874c != o61Var.f8874c) {
            return false;
        }
        int[] iArr = o61Var.f8873b;
        for (int i = 0; i < this.f8874c; i++) {
            if (this.f8873b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return Integer.valueOf(m5807s(i));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f8874c; i2++) {
            i = (i * 31) + this.f8873b[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f8874c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f8873b[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public final void m5806q(int i) {
        if (i < 0 || i >= this.f8874c) {
            p41.m6404c(this.f8874c, li2.m5072m("Index:", i, ", Size:"));
        }
    }

    @Override // p000.AbstractC0932v0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m7853a();
        m5806q(i);
        int[] iArr = this.f8873b;
        int i2 = iArr[i];
        int i3 = this.f8874c;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f8874c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m7853a();
        if (i2 < i) {
            p41.m6406e("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.f8873b;
        System.arraycopy(iArr, i2, iArr, i, this.f8874c - i2);
        this.f8874c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: s */
    public final int m5807s(int i) {
        m5806q(i);
        return this.f8873b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m7853a();
        m5806q(i);
        int[] iArr = this.f8873b;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8874c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m5805d(((Integer) obj).intValue());
        return true;
    }
}
