package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cj3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final int f1723a;

    /* JADX INFO: renamed from: b */
    public final ii3 f1724b;

    public cj3(int i, ii3 ii3Var) {
        this.f1723a = i;
        this.f1724b = ii3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f1724b != ii3.f5592p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cj3)) {
            return false;
        }
        cj3 cj3Var = (cj3) obj;
        return cj3Var.f1723a == this.f1723a && cj3Var.f1724b == this.f1724b;
    }

    public final int hashCode() {
        return Objects.hash(cj3.class, Integer.valueOf(this.f1723a), this.f1724b);
    }

    public final String toString() {
        return li2.m5070k(li2.m5073n("AesGcmSiv Parameters (variant: ", String.valueOf(this.f1724b), ", "), this.f1723a, "-byte key)");
    }
}
