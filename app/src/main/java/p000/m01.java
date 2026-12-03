package p000;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m01 extends wr0 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f7571s = 0;

    /* JADX INFO: renamed from: t */
    public Object f7572t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f7573u;

    public m01(pv1 pv1Var, f40 f40Var) {
        this.f7573u = pv1Var;
        this.f7572t = new v11(f40Var);
    }

    @Override // p000.wr0, p000.f40
    /* JADX INFO: renamed from: g */
    public do0 mo2966g(s31 s31Var) {
        switch (this.f7571s) {
            case 1:
                pv1 pv1Var = (pv1) this.f7573u;
                HashMap map = pv1Var.f10524w;
                ov1 ov1Var = new ov1(pv1Var, s31Var, (v11) this.f7572t);
                List list = (List) s31Var.f11802c;
                if (pv1.m6593I(list) && map.containsKey(((lg0) list.get(0)).f7227a.get(0))) {
                    fv1 fv1Var = (fv1) map.get(((lg0) list.get(0)).f7227a.get(0));
                    fv1Var.m3166a(ov1Var);
                    if (fv1Var.f4230d != null) {
                        ov1Var.m6352N();
                    }
                }
                return ov1Var;
            default:
                return super.mo2966g(s31Var);
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: y */
    public final void mo2973y(EnumC0254cw enumC0254cw, se1 se1Var) {
        int i = this.f7571s;
        char c = 1;
        Object obj = this.f7573u;
        switch (i) {
            case 0:
                v41 v41Var = (v41) this.f7572t;
                o01 o01Var = (o01) obj;
                v41 v41Var2 = o01Var.f8794A;
                if (v41Var == v41Var2) {
                    wx0.m8393q("there's pending lb while current lb has been out of READY", o01Var.f8797D);
                    o01Var.f8795B = enumC0254cw;
                    o01Var.f8796C = se1Var;
                    if (enumC0254cw != EnumC0254cw.f2725a) {
                        o01Var.m5752J();
                    }
                } else if (v41Var == o01Var.f8801y) {
                    boolean z = enumC0254cw == EnumC0254cw.f2726b;
                    o01Var.f8797D = z;
                    if (z || v41Var2 == o01Var.f8798v) {
                        o01Var.f8799w.mo2973y(enumC0254cw, se1Var);
                    } else {
                        o01Var.m5752J();
                    }
                }
                break;
            case 1:
                ((v11) this.f7572t).mo2973y(enumC0254cw, new s11(se1Var, c == true ? 1 : 0));
                break;
            default:
                pa2 pa2Var = (pa2) this.f7572t;
                if (pa2Var.f10240c != EnumC0254cw.f2729e) {
                    pa2Var.f10240c = enumC0254cw;
                    pa2Var.f10241d = se1Var;
                    ra2 ra2Var = pa2Var.f10242e;
                    if (!ra2Var.f913x) {
                        ra2Var.mo595K();
                    }
                }
                pa2 pa2Var2 = (pa2) obj;
                if (!pa2Var2.f10243f.f913x && enumC0254cw == EnumC0254cw.f2728d) {
                    pa2Var2.f10239b.mo1015r();
                    break;
                }
                break;
        }
    }

    @Override // p000.wr0
    /* JADX INFO: renamed from: z0 */
    public final f40 mo5205z0() {
        switch (this.f7571s) {
            case 0:
                return ((o01) this.f7573u).f8799w;
            case 1:
                return (v11) this.f7572t;
            default:
                return ((pa2) this.f7572t).f10242e.f912w;
        }
    }

    public m01(o01 o01Var) {
        this.f7573u = o01Var;
    }

    public m01(pa2 pa2Var) {
        this.f7573u = pa2Var;
        this.f7572t = pa2Var;
    }
}
