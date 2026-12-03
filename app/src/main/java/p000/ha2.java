package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class ha2 extends AbstractC0708p0 implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final Object[] f4888a;

    /* JADX INFO: renamed from: b */
    public final int f4889b;

    /* JADX INFO: renamed from: c */
    public int f4890c;

    /* JADX INFO: renamed from: d */
    public int f4891d;

    public ha2(int i, Object[] objArr) {
        this.f4888a = objArr;
        if (i < 0) {
            C0933v1.m7864k(hl0.m3740e(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.f4889b = objArr.length;
            this.f4891d = i;
        } else {
            StringBuilder sbM5072m = li2.m5072m("ring buffer filled size: ", i, " cannot be larger than the buffer size: ");
            sbM5072m.append(objArr.length);
            throw new IllegalArgumentException(sbM5072m.toString().toString());
        }
    }

    @Override // p000.AbstractC0819s
    /* JADX INFO: renamed from: d */
    public final int mo3669d() {
        return this.f4891d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f4891d;
        if (i < 0 || i >= i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return null;
        }
        return this.f4888a[(this.f4890c + i) % this.f4889b];
    }

    @Override // p000.AbstractC0708p0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new ga2(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m3670q(int i) {
        if (i < 0) {
            C0933v1.m7864k(hl0.m3740e(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.f4891d) {
            StringBuilder sbM5072m = li2.m5072m("n shouldn't be greater than the buffer size: n = ", i, ", size = ");
            sbM5072m.append(this.f4891d);
            throw new IllegalArgumentException(sbM5072m.toString().toString());
        }
        if (i > 0) {
            int i2 = this.f4890c;
            int i3 = this.f4889b;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.f4888a;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.f4890c = i4;
            this.f4891d -= i;
        }
    }

    @Override // p000.AbstractC0819s, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.f4891d;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.f4891d;
        int i3 = this.f4890c;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.f4888a;
            if (i5 >= i2 || i3 >= this.f4889b) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // p000.AbstractC0819s, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo3669d()]);
    }
}
