package p000;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class t11 implements te1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12194a;

    /* JADX INFO: renamed from: b */
    public Object f12195b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12196c;

    public /* synthetic */ t11(int i, Object obj, Object obj2) {
        this.f12194a = i;
        this.f12196c = obj;
        this.f12195b = obj2;
    }

    @Override // p000.te1
    /* JADX INFO: renamed from: a */
    public final void mo4278a(C0290dw c0290dw) {
        se1 oe1Var;
        int i = this.f12194a;
        Object obj = this.f12196c;
        switch (i) {
            case 0:
                ((te1) this.f12195b).mo4278a(c0290dw);
                ((u11) obj).f12604p.mo4278a(c0290dw);
                break;
            case 1:
                ov1 ov1Var = (ov1) obj;
                ov1Var.f9973r = c0290dw;
                if (!ov1Var.f9972q) {
                    ((te1) this.f12195b).mo4278a(c0290dw);
                }
                break;
            case 2:
                px1 px1Var = (px1) obj;
                C0477j c0477j = px1Var.f10571y;
                if (px1Var.f10563E) {
                    px1.f10557J.log(Level.WARNING, "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{c0290dw, ((nx1) this.f12195b).f8721a});
                    break;
                } else {
                    px1.f10557J.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{c0290dw, ((nx1) this.f12195b).f8721a});
                    ((nx1) this.f12195b).f8724d = c0290dw;
                    if (c0477j.m4321i() && ((nx1) this.f12195b) == px1Var.f10570x.get(c0477j.m4319f())) {
                        px1Var.m6607N((nx1) this.f12195b);
                        break;
                    }
                }
                break;
            default:
                sx1 sx1Var = (sx1) obj;
                f40 f40Var = sx1Var.f12154v;
                do0 do0Var = (do0) this.f12195b;
                EnumC0254cw enumC0254cw = c0290dw.f3204a;
                if (enumC0254cw != EnumC0254cw.f2729e) {
                    EnumC0254cw enumC0254cw2 = EnumC0254cw.f2728d;
                    EnumC0254cw enumC0254cw3 = EnumC0254cw.f2727c;
                    if (enumC0254cw == enumC0254cw3 || enumC0254cw == enumC0254cw2) {
                        f40Var.mo2972u();
                    }
                    if (sx1Var.f12156x == enumC0254cw3) {
                        if (enumC0254cw != EnumC0254cw.f2725a) {
                            if (enumC0254cw == enumC0254cw2) {
                                sx1Var.mo1015r();
                            }
                            break;
                        }
                    }
                    int iOrdinal = enumC0254cw.ordinal();
                    if (iOrdinal == 0) {
                        oe1Var = new oe1(sx1.f12153y);
                    } else if (iOrdinal == 1) {
                        wx0.m8388l(do0Var, "subchannel");
                        oe1Var = new oe1(new qe1(do0Var, ak2.f300e, false));
                    } else if (iOrdinal == 2) {
                        oe1Var = new oe1(qe1.m6742a(c0290dw.f3205b));
                    } else if (iOrdinal != 3) {
                        p41.m6413m(enumC0254cw, "Unsupported state:");
                    } else {
                        oe1Var = new rx1(sx1Var);
                    }
                    sx1Var.f12156x = enumC0254cw;
                    f40Var.mo2973y(enumC0254cw, oe1Var);
                    break;
                }
                break;
        }
    }

    public t11(px1 px1Var) {
        this.f12194a = 2;
        this.f12196c = px1Var;
    }
}
