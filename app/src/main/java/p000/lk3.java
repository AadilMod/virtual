package p000;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lk3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final ji3 f7326a;

    /* JADX INFO: renamed from: b */
    public final int f7327b;

    public lk3(ji3 ji3Var, int i) {
        this.f7326a = ji3Var;
        this.f7327b = i;
    }

    /* JADX INFO: renamed from: b */
    public static lk3 m5097b(ji3 ji3Var, int i) throws GeneralSecurityException {
        if (i >= 8 && i <= 12) {
            return new lk3(ji3Var, i);
        }
        xv2.m8669l("Salt size must be between 8 and 12 bytes");
        return null;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f7326a != ji3.f6207j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lk3)) {
            return false;
        }
        lk3 lk3Var = (lk3) obj;
        return lk3Var.f7326a == this.f7326a && lk3Var.f7327b == this.f7327b;
    }

    public final int hashCode() {
        return Objects.hash(lk3.class, this.f7326a, Integer.valueOf(this.f7327b));
    }

    public final String toString() {
        StringBuilder sbM5073n = li2.m5073n("X-AES-GCM Parameters (variant: ", this.f7326a.f6216b, "salt_size_bytes: ");
        sbM5073n.append(this.f7327b);
        sbM5073n.append(')');
        return sbM5073n.toString();
    }
}
