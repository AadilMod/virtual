package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class si3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final int f11978a;

    /* JADX INFO: renamed from: b */
    public final mg3 f11979b;

    public si3(int i, mg3 mg3Var) {
        this.f11978a = i;
        this.f11979b = mg3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f11979b != mg3.f7779p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof si3)) {
            return false;
        }
        si3 si3Var = (si3) obj;
        return si3Var.f11978a == this.f11978a && si3Var.f11979b == this.f11979b;
    }

    public final int hashCode() {
        return Objects.hash(si3.class, Integer.valueOf(this.f11978a), 12, 16, this.f11979b);
    }

    public final String toString() {
        return li2.m5070k(li2.m5073n("AesGcm Parameters (variant: ", String.valueOf(this.f11979b), ", 12-byte IV, 16-byte tag, and "), this.f11978a, "-byte key)");
    }
}
