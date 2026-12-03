package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qj3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final String f11027a;

    /* JADX INFO: renamed from: b */
    public final gf3 f11028b;

    public qj3(String str, gf3 gf3Var) {
        this.f11027a = str;
        this.f11028b = gf3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f11028b != gf3.f4480p;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qj3) {
            qj3 qj3Var = (qj3) obj;
            return qj3Var.f11027a.equals(this.f11027a) && qj3Var.f11028b == this.f11028b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(qj3.class, this.f11027a, this.f11028b);
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.f11027a + ", variant: " + this.f11028b.f4485b + ')';
    }
}
