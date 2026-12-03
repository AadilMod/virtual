package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ip2 {

    /* JADX INFO: renamed from: a */
    public final iw2 f5713a;

    /* JADX INFO: renamed from: b */
    public final int f5714b;

    /* JADX INFO: renamed from: c */
    public final long f5715c;

    /* JADX INFO: renamed from: d */
    public final q22 f5716d;

    /* JADX INFO: renamed from: e */
    public final gi2 f5717e;

    /* JADX INFO: renamed from: f */
    public final gi2 f5718f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0074bl f5719g;

    /* JADX INFO: renamed from: h */
    public final Integer f5720h;

    public ip2(iw2 iw2Var, int i, long j, q22 q22Var, gi2 gi2Var, gi2 gi2Var2, AbstractC0074bl abstractC0074bl, Integer num) {
        iw2Var.getClass();
        this.f5713a = iw2Var;
        this.f5714b = i;
        this.f5715c = j;
        this.f5718f = gi2Var2;
        this.f5716d = q22Var;
        gi2Var.getClass();
        this.f5717e = gi2Var;
        abstractC0074bl.getClass();
        this.f5719g = abstractC0074bl;
        this.f5720h = num;
    }

    /* JADX INFO: renamed from: a */
    public final ip2 m4190a(AbstractC0074bl abstractC0074bl, gi2 gi2Var) {
        return new ip2(this.f5713a, this.f5714b, this.f5715c, this.f5716d, gi2Var, this.f5718f, abstractC0074bl, null);
    }

    /* JADX INFO: renamed from: b */
    public final ip2 m4191b(long j) {
        return new ip2(this.f5713a, this.f5714b, j, this.f5716d, this.f5717e, this.f5718f, this.f5719g, this.f5720h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ip2.class == obj.getClass()) {
            ip2 ip2Var = (ip2) obj;
            if (this.f5713a.equals(ip2Var.f5713a) && this.f5714b == ip2Var.f5714b && this.f5715c == ip2Var.f5715c && this.f5716d.equals(ip2Var.f5716d) && this.f5717e.equals(ip2Var.f5717e) && this.f5718f.equals(ip2Var.f5718f) && this.f5719g.equals(ip2Var.f5719g) && Objects.equals(this.f5720h, ip2Var.f5720h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f5720h) + ((this.f5719g.hashCode() + ((this.f5718f.f4542a.hashCode() + ((this.f5717e.f4542a.hashCode() + ((this.f5716d.hashCode() + (((((this.f5713a.hashCode() * 31) + this.f5714b) * 31) + ((int) this.f5715c)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TargetData{target=" + this.f5713a + ", targetId=" + this.f5714b + ", sequenceNumber=" + this.f5715c + ", purpose=" + this.f5716d + ", snapshotVersion=" + this.f5717e + ", lastLimboFreeSnapshotVersion=" + this.f5718f + ", resumeToken=" + this.f5719g + ", expectedCount=" + this.f5720h + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ip2(iw2 iw2Var, int i, long j, q22 q22Var) {
        gi2 gi2Var = gi2.f4541b;
        this(iw2Var, i, j, q22Var, gi2Var, gi2Var, i13.f5334n, null);
    }
}
