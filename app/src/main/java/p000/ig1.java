package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ig1 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f5521a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long[] f5522b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f5523c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f5524d;

    public ig1() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.f5522b = new long[i4];
        this.f5523c = new Object[i4];
    }

    /* JADX INFO: renamed from: a */
    public final void m4088a() {
        int i = this.f5524d;
        Object[] objArr = this.f5523c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f5524d = 0;
        this.f5521a = false;
    }

    /* JADX INFO: renamed from: b */
    public final Object m4089b(long j) {
        Object obj;
        int iM7886e = v41.m7886e(this.f5522b, this.f5524d, j);
        if (iM7886e < 0 || (obj = this.f5523c[iM7886e]) == mb1.f7699d) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public final long m4090c(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f5524d)) {
            C0933v1.m7864k(hl0.m3740e(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.f5521a) {
            long[] jArr = this.f5522b;
            Object[] objArr = this.f5523c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != mb1.f7699d) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f5521a = false;
            this.f5524d = i3;
        }
        return this.f5522b[i];
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        ig1 ig1Var = (ig1) objClone;
        ig1Var.f5522b = (long[]) this.f5522b.clone();
        ig1Var.f5523c = (Object[]) this.f5523c.clone();
        return ig1Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m4091d(Object obj, long j) {
        Object obj2 = mb1.f7699d;
        int iM7886e = v41.m7886e(this.f5522b, this.f5524d, j);
        if (iM7886e >= 0) {
            this.f5523c[iM7886e] = obj;
            return;
        }
        int i = ~iM7886e;
        int i2 = this.f5524d;
        if (i < i2) {
            Object[] objArr = this.f5523c;
            if (objArr[i] == obj2) {
                this.f5522b[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.f5521a) {
            long[] jArr = this.f5522b;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.f5523c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.f5521a = false;
                this.f5524d = i3;
                i = ~v41.m7886e(this.f5522b, i3, j);
            }
        }
        int i5 = this.f5524d;
        if (i5 >= this.f5522b.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.f5522b = Arrays.copyOf(this.f5522b, i9);
            this.f5523c = Arrays.copyOf(this.f5523c, i9);
        }
        int i10 = this.f5524d - i;
        if (i10 != 0) {
            long[] jArr2 = this.f5522b;
            int i11 = i + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.f5523c;
            AbstractC0380gb.m3310T(i11, i, this.f5524d, objArr3, objArr3);
        }
        this.f5522b[i] = j;
        this.f5523c[i] = obj;
        this.f5524d++;
    }

    /* JADX INFO: renamed from: e */
    public final int m4092e() {
        if (this.f5521a) {
            int i = this.f5524d;
            long[] jArr = this.f5522b;
            Object[] objArr = this.f5523c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != mb1.f7699d) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f5521a = false;
            this.f5524d = i2;
        }
        return this.f5524d;
    }

    /* JADX INFO: renamed from: f */
    public final Object m4093f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f5524d)) {
            C0933v1.m7864k(hl0.m3740e(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.f5521a) {
            long[] jArr = this.f5522b;
            Object[] objArr = this.f5523c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != mb1.f7699d) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f5521a = false;
            this.f5524d = i3;
        }
        return this.f5523c[i];
    }

    public final String toString() {
        if (m4092e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5524d * 28);
        sb.append('{');
        int i = this.f5524d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(m4090c(i2));
            sb.append('=');
            Object objM4093f = m4093f(i2);
            if (objM4093f != sb) {
                sb.append(objM4093f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
