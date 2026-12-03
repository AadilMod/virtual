package p000;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: renamed from: ig */
/* JADX INFO: loaded from: classes.dex */
public final class C0458ig {

    /* JADX INFO: renamed from: a */
    public final String f5512a;

    /* JADX INFO: renamed from: b */
    public final char[] f5513b;

    /* JADX INFO: renamed from: c */
    public final int f5514c;

    /* JADX INFO: renamed from: d */
    public final int f5515d;

    /* JADX INFO: renamed from: e */
    public final int f5516e;

    /* JADX INFO: renamed from: f */
    public final int f5517f;

    /* JADX INFO: renamed from: g */
    public final byte[] f5518g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f5519h;

    /* JADX INFO: renamed from: i */
    public final boolean f5520i;

    public C0458ig(String str, char[] cArr, byte[] bArr, boolean z) {
        this.f5512a = str;
        cArr.getClass();
        this.f5513b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iM8369E = wx0.m8369E(length);
            this.f5515d = iM8369E;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM8369E);
            int i = 1 << (3 - iNumberOfTrailingZeros);
            this.f5516e = i;
            this.f5517f = iM8369E >> iNumberOfTrailingZeros;
            this.f5514c = cArr.length - 1;
            this.f5518g = bArr;
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < this.f5517f; i2++) {
                int i3 = this.f5515d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[wx0.m8398v(i2 * 8, i3)] = true;
            }
            this.f5519h = zArr;
            this.f5520i = z;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m4087a(char c) throws C0568lg {
        if (c > 127) {
            throw new C0568lg("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b = this.f5518g[c];
        if (b != -1) {
            return b;
        }
        if (c > ' ' && c != 127) {
            throw new C0568lg("Unrecognized character: " + c);
        }
        throw new C0568lg("Unrecognized character: 0x" + Integer.toHexString(c));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0458ig)) {
            return false;
        }
        C0458ig c0458ig = (C0458ig) obj;
        return this.f5520i == c0458ig.f5520i && Arrays.equals(this.f5513b, c0458ig.f5513b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5513b) + (this.f5520i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f5512a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0458ig(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    pt1.m6581o(lt2.m5146B("Duplicate character: %s", Character.valueOf(c)));
                    throw null;
                }
            } else {
                pt1.m6581o(lt2.m5146B("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
        }
        this(str, cArr, bArr, false);
    }
}
