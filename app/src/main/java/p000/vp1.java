package p000;

import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vp1 {

    /* JADX INFO: renamed from: a */
    public final dk2 f13490a;

    /* JADX INFO: renamed from: b */
    public final C0490jc f13491b;

    /* JADX INFO: renamed from: c */
    public final up1 f13492c;

    public vp1(dk2 dk2Var, C0490jc c0490jc, up1 up1Var) {
        this.f13490a = dk2Var;
        wx0.m8388l(c0490jc, "attributes");
        this.f13491b = c0490jc;
        this.f13492c = up1Var;
    }

    /* JADX INFO: renamed from: a */
    public static s31 m8024a() {
        s31 s31Var = new s31(14);
        s31Var.f11801b = new dk2(null, Collections.EMPTY_LIST);
        s31Var.f11802c = C0490jc.f6117b;
        return s31Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vp1)) {
            return false;
        }
        vp1 vp1Var = (vp1) obj;
        return Objects.equals(this.f13490a, vp1Var.f13490a) && Objects.equals(this.f13491b, vp1Var.f13491b) && Objects.equals(this.f13492c, vp1Var.f13492c);
    }

    public final int hashCode() {
        return Objects.hash(this.f13490a, this.f13491b, this.f13492c);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f13490a.toString(), "addressesOrError");
        y90VarM8980u.m8760d(this.f13491b, "attributes");
        y90VarM8980u.m8760d(this.f13492c, "serviceConfigOrError");
        return y90VarM8980u.toString();
    }
}
