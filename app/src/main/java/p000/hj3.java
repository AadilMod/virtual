package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hj3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final ji3 f5013a;

    public hj3(ji3 ji3Var) {
        this.f5013a = ji3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f5013a != ji3.f6205h;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hj3) && ((hj3) obj).f5013a == this.f5013a;
    }

    public final int hashCode() {
        return Objects.hash(hj3.class, this.f5013a);
    }

    public final String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f5013a.f6216b + ')';
    }
}
