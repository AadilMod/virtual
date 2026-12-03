package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vp3 extends pm3 {

    /* JADX INFO: renamed from: a */
    public final int f13495a;

    /* JADX INFO: renamed from: b */
    public final int f13496b;

    /* JADX INFO: renamed from: c */
    public final ji3 f13497c;

    /* JADX INFO: renamed from: d */
    public final up3 f13498d;

    public vp3(int i, int i2, ji3 ji3Var, up3 up3Var) {
        this.f13495a = i;
        this.f13496b = i2;
        this.f13497c = ji3Var;
        this.f13498d = up3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f13497c != ji3.f6214q;
    }

    /* JADX INFO: renamed from: b */
    public final int m8025b() {
        ji3 ji3Var = ji3.f6214q;
        int i = this.f13496b;
        ji3 ji3Var2 = this.f13497c;
        if (ji3Var2 == ji3Var) {
            return i;
        }
        if (ji3Var2 == ji3.f6211n || ji3Var2 == ji3.f6212o || ji3Var2 == ji3.f6213p) {
            return i + 5;
        }
        C0933v1.m7860g("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vp3)) {
            return false;
        }
        vp3 vp3Var = (vp3) obj;
        return vp3Var.f13495a == this.f13495a && vp3Var.m8025b() == m8025b() && vp3Var.f13497c == this.f13497c && vp3Var.f13498d == this.f13498d;
    }

    public final int hashCode() {
        return Objects.hash(vp3.class, Integer.valueOf(this.f13495a), Integer.valueOf(this.f13496b), this.f13497c, this.f13498d);
    }

    public final String toString() {
        StringBuilder sbM5074o = li2.m5074o("HMAC Parameters (variant: ", String.valueOf(this.f13497c), ", hashType: ", String.valueOf(this.f13498d), ", ");
        sbM5074o.append(this.f13496b);
        sbM5074o.append("-byte tags, and ");
        return li2.m5070k(sbM5074o, this.f13495a, "-byte key)");
    }
}
