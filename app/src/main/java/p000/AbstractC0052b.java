package p000;

import java.io.EOFException;

/* JADX INFO: renamed from: b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0052b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f1065a;

    /* JADX INFO: renamed from: b */
    public static final long[] f1066b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(AbstractC0077bo.f1357a);
        bytes.getClass();
        f1065a = bytes;
        f1066b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m806a(de2 de2Var, int i, byte[] bArr, int i2, int i3) {
        int i4 = de2Var.f2966c;
        byte[] bArr2 = de2Var.f2964a;
        while (i2 < i3) {
            if (i == i4) {
                de2Var = de2Var.f2969f;
                de2Var.getClass();
                byte[] bArr3 = de2Var.f2964a;
                bArr2 = bArr3;
                i = de2Var.f2965b;
                i4 = de2Var.f2966c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final String m807b(long j, C0802rj c0802rj) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (c0802rj.m7033x(j2) == 13) {
                String strM7014C = c0802rj.m7014C(j2, AbstractC0077bo.f1357a);
                c0802rj.skip(2L);
                return strM7014C;
            }
        }
        String strM7014C2 = c0802rj.m7014C(j, AbstractC0077bo.f1357a);
        c0802rj.skip(1L);
        return strM7014C2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final int m808c(C0802rj c0802rj, wu1 wu1Var, boolean z) {
        int i;
        int i2;
        int i3;
        de2 de2Var;
        int i4;
        wu1Var.getClass();
        de2 de2Var2 = c0802rj.f11563a;
        if (de2Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = de2Var2.f2964a;
        int i5 = de2Var2.f2965b;
        int i6 = de2Var2.f2966c;
        int[] iArr = wu1Var.f14098b;
        de2 de2Var3 = de2Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (de2Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            de2Var3 = de2Var3.f2969f;
                            de2Var3.getClass();
                            int i16 = de2Var3.f2965b;
                            byte[] bArr2 = de2Var3.f2964a;
                            i2 = de2Var3.f2966c;
                            if (de2Var3 == de2Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                de2Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        de2Var3.getClass();
                        de2 de2Var4 = de2Var3.f2969f;
                        de2Var4.getClass();
                        i3 = de2Var4.f2965b;
                        byte[] bArr3 = de2Var4.f2964a;
                        i4 = de2Var4.f2966c;
                        if (de2Var4 != de2Var2) {
                            de2Var = de2Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            de2Var = null;
                        }
                    } else {
                        de2Var = de2Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        de2Var3 = de2Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    de2Var3 = de2Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
