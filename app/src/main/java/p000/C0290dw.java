package p000;

/* JADX INFO: renamed from: dw */
/* JADX INFO: loaded from: classes.dex */
public final class C0290dw {

    /* JADX INFO: renamed from: a */
    public final EnumC0254cw f3204a;

    /* JADX INFO: renamed from: b */
    public final ak2 f3205b;

    public C0290dw(EnumC0254cw enumC0254cw, ak2 ak2Var) {
        this.f3204a = enumC0254cw;
        wx0.m8388l(ak2Var, "status is null");
        this.f3205b = ak2Var;
    }

    /* JADX INFO: renamed from: a */
    public static C0290dw m2404a(EnumC0254cw enumC0254cw) {
        wx0.m8383g("state is TRANSIENT_ERROR. Use forError() instead", enumC0254cw != EnumC0254cw.f2727c);
        return new C0290dw(enumC0254cw, ak2.f300e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0290dw)) {
            return false;
        }
        C0290dw c0290dw = (C0290dw) obj;
        if (this.f3204a.equals(c0290dw.f3204a)) {
            ak2 ak2Var = c0290dw.f3205b;
            ak2 ak2Var2 = this.f3205b;
            ak2Var2.getClass();
            if (ak2Var2 == ak2Var) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3205b.hashCode() ^ this.f3204a.hashCode();
    }

    public final String toString() {
        ak2 ak2Var = this.f3205b;
        boolean zM240f = ak2Var.m240f();
        EnumC0254cw enumC0254cw = this.f3204a;
        if (zM240f) {
            return enumC0254cw.toString();
        }
        return enumC0254cw + "(" + ak2Var + ")";
    }
}
