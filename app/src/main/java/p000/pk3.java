package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pk3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final gf3 f10369a;

    public pk3(gf3 gf3Var) {
        this.f10369a = gf3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f10369a != gf3.f4483s;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pk3) && ((pk3) obj).f10369a == this.f10369a;
    }

    public final int hashCode() {
        return Objects.hash(pk3.class, this.f10369a);
    }

    public final String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f10369a.f4485b + ')';
    }
}
