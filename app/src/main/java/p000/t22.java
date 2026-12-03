package p000;

/* JADX INFO: loaded from: classes.dex */
public final class t22 {

    /* JADX INFO: renamed from: a */
    public final iw1 f12212a;

    /* JADX INFO: renamed from: b */
    public final p22 f12213b;

    public t22(iw1 iw1Var, p22 p22Var) {
        this.f12212a = iw1Var;
        this.f12213b = p22Var;
    }

    /* JADX INFO: renamed from: a */
    public static t22 m7411a(iw1 iw1Var) {
        return new t22(iw1Var, p22.f10092f);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7412b() {
        p22 p22Var = this.f12213b;
        return p22Var.m6395d() && p22Var.f10097e.equals(qz1.f11298a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t22.class != obj.getClass()) {
            return false;
        }
        t22 t22Var = (t22) obj;
        return this.f12212a.equals(t22Var.f12212a) && this.f12213b.equals(t22Var.f12213b);
    }

    public final int hashCode() {
        return this.f12213b.hashCode() + (this.f12212a.hashCode() * 31);
    }

    public final String toString() {
        return this.f12212a + ":" + this.f12213b;
    }
}
