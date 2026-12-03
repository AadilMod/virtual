package p000;

import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class jh1 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final ih1 f6184m;

    /* JADX INFO: renamed from: n */
    public final ye3 f6185n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qh1 f6186o;

    public jh1(qh1 qh1Var, ih1 ih1Var, ea2 ea2Var) {
        this.f6186o = qh1Var;
        this.f6184m = ih1Var;
        wx0.m8388l(ea2Var, "resolver");
        this.f6185n = ea2Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: B */
    public final ak2 mo759B(vp1 vp1Var) {
        Object obj;
        ii3 ii3Var = f71.f3813a;
        this.f6186o.f10973o.m3115d();
        if (this.f6186o.f10982x != this.f6185n) {
            return ak2.f300e;
        }
        dk2 dk2Var = vp1Var.f13490a;
        boolean zM2275a = dk2Var.m2275a();
        ak2 ak2Var = dk2Var.f3027a;
        if (!zM2275a) {
            if (ak2Var == null) {
                ak2Var = ak2.f300e;
            }
            m4482W(ak2Var);
            ak2 ak2Var2 = dk2Var.f3027a;
            return ak2Var2 == null ? ak2.f300e : ak2Var2;
        }
        if (ak2Var != null) {
            C0933v1.m7860g("No value present.");
            return null;
        }
        List list = (List) dk2Var.f3028b;
        this.f6186o.f10943O.mo6260k(1, "Resolved address: {0}, config={1}", list, vp1Var.f13491b);
        qh1 qh1Var = this.f6186o;
        if (qh1Var.f10962d0 != 2) {
            qh1Var.f10943O.mo6260k(2, "Address resolved: {0}", list);
            this.f6186o.f10962d0 = 2;
        }
        up1 up1Var = vp1Var.f13492c;
        f71 f71Var = (f71) vp1Var.f13491b.f6118a.get(ii3Var);
        zh1 zh1Var = (up1Var == null || (obj = up1Var.f12913b) == null) ? null : (zh1) obj;
        ak2 ak2Var3 = up1Var != null ? up1Var.f12912a : null;
        qh1 qh1Var2 = this.f6186o;
        if (qh1Var2.f10948T) {
            if (zh1Var != null) {
                nh1 nh1Var = qh1Var2.f10945Q;
                if (f71Var != null) {
                    nh1Var.m5627i(f71Var);
                    if (zh1Var.m9214b() != null) {
                        this.f6186o.f10943O.mo6259j(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                    }
                } else {
                    nh1Var.m5627i(zh1Var.m9214b());
                }
            } else if (ak2Var3 == null) {
                zh1Var = qh1.f10925i0;
                qh1Var2.f10945Q.m5627i(null);
            } else {
                if (!qh1Var2.f10947S) {
                    qh1Var2.f10943O.mo6259j(2, "Fallback to error due to invalid first service config without default config");
                    ak2 ak2Var4 = up1Var.f12912a;
                    wx0.m8383g("the error status must not be OK", !ak2Var4.m240f());
                    this.f6186o.f10973o.execute(new RunnableC0592m3(26, this, ak2Var4));
                    return up1Var.f12912a;
                }
                zh1Var = qh1Var2.f10946R;
            }
            if (!zh1Var.equals(this.f6186o.f10946R)) {
                this.f6186o.f10943O.mo6260k(2, "Service config changed{0}", zh1Var == qh1.f10925i0 ? " to empty" : "");
                qh1 qh1Var3 = this.f6186o;
                qh1Var3.f10946R = zh1Var;
                qh1Var3.f10956a0.f5333b = zh1Var.f15542d;
            }
            try {
                this.f6186o.f10947S = true;
            } catch (RuntimeException e) {
                qh1.f10921e0.log(Level.WARNING, "[" + this.f6186o.f10955a + "] Unexpected exception from parsing service config", (Throwable) e);
            }
        } else {
            if (zh1Var != null) {
                qh1Var2.f10943O.mo6259j(2, "Service config from name resolver discarded by channel settings");
            }
            qh1 qh1Var4 = this.f6186o;
            zh1Var = qh1.f10925i0;
            if (f71Var != null) {
                qh1Var4.f10943O.mo6259j(2, "Config selector from name resolver discarded by channel settings");
            }
            this.f6186o.f10945Q.m5627i(zh1Var.m9214b());
        }
        C0490jc c0490jc = vp1Var.f13491b;
        if (this.f6184m != this.f6186o.f10984z) {
            return ak2.f300e;
        }
        c0490jc.getClass();
        C0097c8 c0097c8 = new C0097c8(c0490jc, 14);
        if (c0490jc.f6118a.containsKey(ii3Var)) {
            c0097c8.m1330f(0).remove(ii3Var);
        }
        Map map = zh1Var.f15544f;
        if (map != null) {
            c0097c8.m1323A(v41.f13141d, map);
            c0097c8.m1329e();
        }
        C0490jc c0490jcM1329e = c0097c8.m1329e();
        C0490jc c0490jc2 = C0490jc.f6117b;
        if (dk2Var.f3027a == null) {
            return this.f6184m.f5561s.mo596b(new re1((List) dk2Var.f3028b, c0490jcM1329e, zh1Var.f15543e));
        }
        C0933v1.m7860g("No value present.");
        return null;
    }

    /* JADX INFO: renamed from: W */
    public final void m4482W(ak2 ak2Var) {
        Logger logger = qh1.f10921e0;
        Level level = Level.WARNING;
        qh1 qh1Var = this.f6186o;
        logger.log(level, "[{0}] Failed to resolve name. status={1}", new Object[]{qh1Var.f10955a, ak2Var});
        nh1 nh1Var = qh1Var.f10945Q;
        if (nh1Var.f8477a.get() == qh1.f10926j0) {
            nh1Var.m5627i(null);
        }
        if (qh1Var.f10962d0 != 3) {
            qh1Var.f10943O.mo6260k(3, "Failed to resolve name: {0}", ak2Var);
            qh1Var.f10962d0 = 3;
        }
        ih1 ih1Var = qh1Var.f10984z;
        ih1 ih1Var2 = this.f6184m;
        if (ih1Var2 != ih1Var) {
            return;
        }
        ih1Var2.f5561s.mo597o(ak2Var);
    }
}
