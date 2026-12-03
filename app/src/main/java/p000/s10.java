package p000;

/* JADX INFO: loaded from: classes.dex */
public final class s10 {

    /* JADX INFO: renamed from: a */
    public final d22 f11761a;

    /* JADX INFO: renamed from: b */
    public final boolean f11762b;

    public s10(d22 d22Var, boolean z) {
        this.f11761a = d22Var;
        this.f11762b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s10) {
            s10 s10Var = (s10) obj;
            if (s10Var.f11761a.equals(this.f11761a) && s10Var.f11762b == this.f11762b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f11762b).hashCode() ^ ((this.f11761a.hashCode() ^ 1000003) * 1000003);
    }
}
