package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pi3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final int f10349a;

    /* JADX INFO: renamed from: b */
    public final int f10350b;

    /* JADX INFO: renamed from: c */
    public final gf3 f10351c;

    public pi3(int i, int i2, gf3 gf3Var) {
        this.f10349a = i;
        this.f10350b = i2;
        this.f10351c = gf3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f10351c != gf3.f4478n;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pi3)) {
            return false;
        }
        pi3 pi3Var = (pi3) obj;
        return pi3Var.f10349a == this.f10349a && pi3Var.f10350b == this.f10350b && pi3Var.f10351c == this.f10351c;
    }

    public final int hashCode() {
        return Objects.hash(pi3.class, Integer.valueOf(this.f10349a), Integer.valueOf(this.f10350b), 16, this.f10351c);
    }

    public final String toString() {
        StringBuilder sbM5073n = li2.m5073n("AesEax Parameters (variant: ", String.valueOf(this.f10351c), ", ");
        sbM5073n.append(this.f10350b);
        sbM5073n.append("-byte IV, 16-byte tag, and ");
        return li2.m5070k(sbM5073n, this.f10349a, "-byte key)");
    }
}
