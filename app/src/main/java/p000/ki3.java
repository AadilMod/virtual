package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ki3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final int f6797a;

    /* JADX INFO: renamed from: b */
    public final int f6798b;

    /* JADX INFO: renamed from: c */
    public final int f6799c;

    /* JADX INFO: renamed from: d */
    public final int f6800d;

    /* JADX INFO: renamed from: e */
    public final ji3 f6801e;

    /* JADX INFO: renamed from: f */
    public final ii3 f6802f;

    public ki3(int i, int i2, int i3, int i4, ji3 ji3Var, ii3 ii3Var) {
        this.f6797a = i;
        this.f6798b = i2;
        this.f6799c = i3;
        this.f6800d = i4;
        this.f6801e = ji3Var;
        this.f6802f = ii3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f6801e != ji3.f6202e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ki3)) {
            return false;
        }
        ki3 ki3Var = (ki3) obj;
        return ki3Var.f6797a == this.f6797a && ki3Var.f6798b == this.f6798b && ki3Var.f6799c == this.f6799c && ki3Var.f6800d == this.f6800d && ki3Var.f6801e == this.f6801e && ki3Var.f6802f == this.f6802f;
    }

    public final int hashCode() {
        return Objects.hash(ki3.class, Integer.valueOf(this.f6797a), Integer.valueOf(this.f6798b), Integer.valueOf(this.f6799c), Integer.valueOf(this.f6800d), this.f6801e, this.f6802f);
    }

    public final String toString() {
        StringBuilder sbM5074o = li2.m5074o("AesCtrHmacAead Parameters (variant: ", String.valueOf(this.f6801e), ", hashType: ", String.valueOf(this.f6802f), ", ");
        sbM5074o.append(this.f6799c);
        sbM5074o.append("-byte IV, and ");
        sbM5074o.append(this.f6800d);
        sbM5074o.append("-byte tags, and ");
        sbM5074o.append(this.f6797a);
        sbM5074o.append("-byte AES key, and ");
        return li2.m5070k(sbM5074o, this.f6798b, "-byte HMAC key)");
    }
}
