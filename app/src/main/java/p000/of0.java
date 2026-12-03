package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class of0 {

    /* JADX INFO: renamed from: a */
    public final uf0 f8982a;

    /* JADX INFO: renamed from: b */
    public final byte[] f8983b;

    public of0(uf0 uf0Var, byte[] bArr) {
        if (uf0Var == null) {
            C0933v1.m7865l("encoding is null");
            throw null;
        }
        if (bArr == null) {
            C0933v1.m7865l("bytes is null");
            throw null;
        }
        this.f8982a = uf0Var;
        this.f8983b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of0)) {
            return false;
        }
        of0 of0Var = (of0) obj;
        if (this.f8982a.equals(of0Var.f8982a)) {
            return Arrays.equals(this.f8983b, of0Var.f8983b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8983b) ^ ((this.f8982a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f8982a + ", bytes=[...]}";
    }
}
