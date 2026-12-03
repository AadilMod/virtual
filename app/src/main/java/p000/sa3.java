package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class sa3 {

    /* JADX INFO: renamed from: a */
    public final byte[] f11886a;

    public sa3(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        this.f11886a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    /* JADX INFO: renamed from: a */
    public static sa3 m7230a(byte[] bArr) {
        if (bArr != null) {
            return new sa3(bArr, bArr.length);
        }
        C0933v1.m7865l("data must be non-null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m7231b() {
        byte[] bArr = this.f11886a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sa3) {
            return Arrays.equals(((sa3) obj).f11886a, this.f11886a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11886a);
    }

    public final String toString() {
        return "Bytes(" + f40.m2913T(this.f11886a) + ')';
    }
}
