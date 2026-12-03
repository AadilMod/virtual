package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ml3 extends hg3 {

    /* JADX INFO: renamed from: a */
    public final int f7903a;

    /* JADX INFO: renamed from: b */
    public final mg3 f7904b;

    public ml3(int i, mg3 mg3Var) {
        this.f7903a = i;
        this.f7904b = mg3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f7904b != mg3.f7788y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ml3)) {
            return false;
        }
        ml3 ml3Var = (ml3) obj;
        return ml3Var.f7903a == this.f7903a && ml3Var.f7904b == this.f7904b;
    }

    public final int hashCode() {
        return Objects.hash(ml3.class, Integer.valueOf(this.f7903a), this.f7904b);
    }

    public final String toString() {
        return li2.m5070k(li2.m5073n("AesSiv Parameters (variant: ", String.valueOf(this.f7904b), ", "), this.f7903a, "-byte key)");
    }
}
