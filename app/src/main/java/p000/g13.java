package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g13 extends k61 {

    /* JADX INFO: renamed from: E */
    public final h13 f4331E;

    /* JADX INFO: renamed from: F */
    public final List f4332F;

    /* JADX INFO: renamed from: G */
    public final AbstractC0074bl f4333G;

    /* JADX INFO: renamed from: H */
    public final ak2 f4334H;

    public g13(h13 h13Var, w61 w61Var, AbstractC0074bl abstractC0074bl, ak2 ak2Var) {
        iw2.m4271v(ak2Var == null || h13Var == h13.f4782c, "Got cause for a target change that was not a removal", new Object[0]);
        this.f4331E = h13Var;
        this.f4332F = w61Var;
        this.f4333G = abstractC0074bl;
        if (ak2Var == null || ak2Var.m240f()) {
            this.f4334H = null;
        } else {
            this.f4334H = ak2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g13.class == obj.getClass()) {
            g13 g13Var = (g13) obj;
            if (this.f4331E != g13Var.f4331E || !this.f4332F.equals(g13Var.f4332F) || !this.f4333G.equals(g13Var.f4333G)) {
                return false;
            }
            ak2 ak2Var = g13Var.f4334H;
            ak2 ak2Var2 = this.f4334H;
            if (ak2Var2 != null) {
                return ak2Var != null && ak2Var2.f312a.equals(ak2Var.f312a);
            }
            if (ak2Var == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f4333G.hashCode() + ((this.f4332F.hashCode() + (this.f4331E.hashCode() * 31)) * 31)) * 31;
        ak2 ak2Var = this.f4334H;
        return iHashCode + (ak2Var != null ? ak2Var.f312a.hashCode() : 0);
    }

    public final String toString() {
        return "WatchTargetChange{changeType=" + this.f4331E + ", targetIds=" + this.f4332F + '}';
    }
}
