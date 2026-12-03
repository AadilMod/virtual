package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rv2 implements tv2 {

    /* JADX INFO: renamed from: a */
    public final ov2 f11690a;

    public rv2(ov2 ov2Var) {
        ov2Var.getClass();
        this.f11690a = ov2Var;
    }

    @Override // p000.tv2
    /* JADX INFO: renamed from: a */
    public final za0 mo7095a(wp1 wp1Var, tp1 tp1Var) {
        ((ab0) wp1Var).getClass();
        ov2 ov2Var = this.f11690a;
        String string = null;
        if (!"dns".equals(ov2Var.f9988a)) {
            return null;
        }
        C0477j c0477jM8729w = y31.m8729w();
        ov2.m6355d(ov2Var.f9992e, c0477jM8729w);
        c0477jM8729w.f5903b = true;
        o62 o62VarM8728v = y31.m8728v(c0477jM8729w.f5902a, (Object[]) c0477jM8729w.f5904c);
        wx0.m8386j(true ^ o62VarM8728v.isEmpty(), "expected 1 path segment in target %s but found %s", ov2Var, o62VarM8728v);
        String str = (String) o62VarM8728v.get(0);
        if (ov2Var.f9990c != null) {
            StringBuilder sb = new StringBuilder();
            ov2Var.m6358b(sb);
            string = sb.toString();
        }
        ov2.m6357f(string);
        return new za0(str, tp1Var, x01.f14184p, new hk2(), ab0.f152a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rv2)) {
            return false;
        }
        return this.f11690a.equals(((rv2) obj).f11690a);
    }

    public final int hashCode() {
        return this.f11690a.hashCode();
    }

    public final String toString() {
        return this.f11690a.toString();
    }
}
