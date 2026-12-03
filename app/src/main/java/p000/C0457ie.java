package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: ie */
/* JADX INFO: loaded from: classes.dex */
public final class C0457ie implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f5490a;

    /* JADX INFO: renamed from: b */
    public final jb0 f5491b;

    /* JADX INFO: renamed from: c */
    public final byte[] f5492c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5493d;

    public C0457ie(int i, jb0 jb0Var, byte[] bArr, byte[] bArr2) {
        this.f5490a = i;
        if (jb0Var == null) {
            C0933v1.m7865l("Null documentKey");
            throw null;
        }
        this.f5491b = jb0Var;
        if (bArr == null) {
            C0933v1.m7865l("Null arrayValue");
            throw null;
        }
        this.f5492c = bArr;
        if (bArr2 != null) {
            this.f5493d = bArr2;
        } else {
            C0933v1.m7865l("Null directionalValue");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0457ie c0457ie = (C0457ie) obj;
        int iCompare = Integer.compare(this.f5490a, c0457ie.f5490a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = this.f5491b.compareTo(c0457ie.f5491b);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iM4605b = jw2.m4605b(this.f5492c, c0457ie.f5492c);
        return iM4605b != 0 ? iM4605b : jw2.m4605b(this.f5493d, c0457ie.f5493d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0457ie) {
            C0457ie c0457ie = (C0457ie) obj;
            if (this.f5490a == c0457ie.f5490a && this.f5491b.equals(c0457ie.f5491b) && Arrays.equals(this.f5492c, c0457ie.f5492c) && Arrays.equals(this.f5493d, c0457ie.f5493d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5493d) ^ ((((((this.f5490a ^ 1000003) * 1000003) ^ this.f5491b.f6106a.hashCode()) * 1000003) ^ Arrays.hashCode(this.f5492c)) * 1000003);
    }

    public final String toString() {
        return "IndexEntry{indexId=" + this.f5490a + ", documentKey=" + this.f5491b + ", arrayValue=" + Arrays.toString(this.f5492c) + ", directionalValue=" + Arrays.toString(this.f5493d) + "}";
    }
}
