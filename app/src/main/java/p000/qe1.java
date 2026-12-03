package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qe1 {

    /* JADX INFO: renamed from: g */
    public static final qe1 f10882g = new qe1(null, ak2.f300e, false);

    /* JADX INFO: renamed from: a */
    public final do0 f10883a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0579lr f10884b;

    /* JADX INFO: renamed from: c */
    public final ak2 f10885c;

    /* JADX INFO: renamed from: d */
    public final boolean f10886d;

    /* JADX INFO: renamed from: e */
    public final String f10887e;

    /* JADX INFO: renamed from: f */
    public final String f10888f;

    public qe1(do0 do0Var, AbstractC0579lr abstractC0579lr, ak2 ak2Var, boolean z, String str, String str2) {
        this.f10883a = do0Var;
        this.f10884b = abstractC0579lr;
        wx0.m8388l(ak2Var, "status");
        this.f10885c = ak2Var;
        this.f10886d = z;
        this.f10887e = str;
        this.f10888f = str2;
    }

    /* JADX INFO: renamed from: a */
    public static qe1 m6742a(ak2 ak2Var) {
        wx0.m8383g("error status shouldn't be OK", !ak2Var.m240f());
        return new qe1(null, ak2Var, false);
    }

    /* JADX INFO: renamed from: b */
    public static qe1 m6743b(String str) {
        return new qe1(null, null, ak2.f300e, false, "connecting", str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qe1)) {
            return false;
        }
        qe1 qe1Var = (qe1) obj;
        return Objects.equals(this.f10883a, qe1Var.f10883a) && Objects.equals(this.f10885c, qe1Var.f10885c) && Objects.equals(this.f10884b, qe1Var.f10884b) && this.f10886d == qe1Var.f10886d;
    }

    public final int hashCode() {
        return Objects.hash(this.f10883a, this.f10885c, this.f10884b, Boolean.valueOf(this.f10886d));
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f10883a, "subchannel");
        y90VarM8980u.m8760d(this.f10884b, "streamTracerFactory");
        y90VarM8980u.m8760d(this.f10885c, "status");
        y90VarM8980u.m8762g("drop", this.f10886d);
        y90VarM8980u.m8760d(null, "authority-override");
        return y90VarM8980u.toString();
    }

    public qe1(do0 do0Var, ak2 ak2Var, boolean z) {
        this(do0Var, null, ak2Var, z, null, null);
    }
}
