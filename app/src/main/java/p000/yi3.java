package p000;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class yi3 {

    /* JADX INFO: renamed from: a */
    public final String f14993a;

    /* JADX INFO: renamed from: b */
    public final char[] f14994b;

    /* JADX INFO: renamed from: c */
    public final int f14995c;

    /* JADX INFO: renamed from: d */
    public final int f14996d;

    /* JADX INFO: renamed from: e */
    public final int f14997e;

    /* JADX INFO: renamed from: f */
    public final int f14998f;

    /* JADX INFO: renamed from: g */
    public final byte[] f14999g;

    /* JADX INFO: renamed from: h */
    public final boolean f15000h;

    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[LOOP:0: B:16:0x005d->B:18:0x0061, LOOP_END] */
    public yi3(String str, char[] cArr, byte[] bArr, boolean z) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        int i;
        this.f14993a = str;
        cArr.getClass();
        this.f14994b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length <= 0) {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
            switch (ej3.f3533a[roundingMode.ordinal()]) {
                case 1:
                    if (((length - 1) & length) != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                case 3:
                    iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                    this.f14996d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i2 = 1 << (3 - iNumberOfTrailingZeros);
                    this.f14997e = i2;
                    this.f14998f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                    this.f14995c = length - 1;
                    this.f14999g = bArr;
                    zArr = new boolean[i2];
                    for (i = 0; i < this.f14998f; i++) {
                        int i3 = this.f14996d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[ay0.m748U(i * 8, i3)] = true;
                    }
                    this.f15000h = z;
                    return;
                case 4:
                case 5:
                    iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                    this.f14996d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i4 = 1 << (3 - iNumberOfTrailingZeros2);
                    this.f14997e = i4;
                    this.f14998f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                    this.f14995c = length - 1;
                    this.f14999g = bArr;
                    zArr = new boolean[i4];
                    while (i < this.f14998f) {
                        int i5 = this.f14996d;
                        RoundingMode roundingMode3 = RoundingMode.CEILING;
                        zArr[ay0.m748U(i * 8, i5)] = true;
                    }
                    this.f15000h = z;
                    return;
                case 6:
                case 7:
                case 8:
                    int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                    iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                    this.f14996d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i6 = 1 << (3 - iNumberOfTrailingZeros3);
                    this.f14997e = i6;
                    this.f14998f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                    this.f14995c = length - 1;
                    this.f14999g = bArr;
                    zArr = new boolean[i6];
                    while (i < this.f14998f) {
                        int i7 = this.f14996d;
                        RoundingMode roundingMode4 = RoundingMode.CEILING;
                        zArr[ay0.m748U(i * 8, i7)] = true;
                    }
                    this.f15000h = z;
                    return;
                default:
                    throw new AssertionError();
            }
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(hl0.m3740e(cArr.length, "Illegal alphabet length "), e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yi3)) {
            return false;
        }
        yi3 yi3Var = (yi3) obj;
        return this.f15000h == yi3Var.f15000h && Arrays.equals(this.f14994b, yi3Var.f14994b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14994b) + (true != this.f15000h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f14993a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public yi3(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    pt1.m6581o(e20.m2542e0("Duplicate character: %s", Character.valueOf(c)));
                    throw null;
                }
            } else {
                pt1.m6581o(e20.m2542e0("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
        }
        this(str, cArr, bArr, false);
    }
}
