package p000;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xl3 extends pm3 {

    /* JADX INFO: renamed from: g */
    public static final Set f14489g;

    /* JADX INFO: renamed from: a */
    public final ul3 f14490a;

    /* JADX INFO: renamed from: b */
    public final vl3 f14491b;

    /* JADX INFO: renamed from: c */
    public final wl3 f14492c;

    /* JADX INFO: renamed from: d */
    public final ii3 f14493d;

    /* JADX INFO: renamed from: e */
    public final hg3 f14494e;

    /* JADX INFO: renamed from: f */
    public final sa3 f14495f;

    static {
        try {
            f14489g = (Set) new sk3(7).m7314d();
        } catch (Exception e) {
            xv2.m8667j(e);
        }
    }

    public xl3(ul3 ul3Var, vl3 vl3Var, wl3 wl3Var, hg3 hg3Var, ii3 ii3Var, sa3 sa3Var) {
        this.f14490a = ul3Var;
        this.f14491b = vl3Var;
        this.f14492c = wl3Var;
        this.f14494e = hg3Var;
        this.f14493d = ii3Var;
        this.f14495f = sa3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f14493d != ii3.f5597u;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xl3)) {
            return false;
        }
        xl3 xl3Var = (xl3) obj;
        return xl3Var.f14490a == this.f14490a && xl3Var.f14491b == this.f14491b && xl3Var.f14492c == this.f14492c && Objects.equals(xl3Var.f14494e, this.f14494e) && xl3Var.f14493d == this.f14493d && Objects.equals(xl3Var.f14495f, this.f14495f);
    }

    public final int hashCode() {
        return Objects.hash(xl3.class, this.f14490a, this.f14491b, this.f14492c, this.f14494e, this.f14493d, this.f14495f);
    }

    public final String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", this.f14490a, this.f14491b, this.f14492c, this.f14494e, this.f14493d, this.f14495f);
    }
}
