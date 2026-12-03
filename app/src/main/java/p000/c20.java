package p000;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c20 implements na1 {

    /* JADX INFO: renamed from: b */
    public final na1 f1536b;

    /* JADX INFO: renamed from: c */
    public final na1 f1537c;

    public c20(na1 na1Var, na1 na1Var2) {
        this.f1536b = na1Var;
        this.f1537c = na1Var2;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        this.f1536b.mo1286b(messageDigest);
        this.f1537c.mo1286b(messageDigest);
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof c20) {
            c20 c20Var = (c20) obj;
            if (this.f1536b.equals(c20Var.f1536b) && this.f1537c.equals(c20Var.f1537c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        return this.f1537c.hashCode() + (this.f1536b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f1536b + ", signature=" + this.f1537c + '}';
    }
}
