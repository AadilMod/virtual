package p000;

import android.content.Context;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j72 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6054a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ l72 f6055b;

    public /* synthetic */ j72(l72 l72Var, int i) {
        this.f6054a = i;
        this.f6055b = l72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM8922a;
        int i = this.f6054a;
        l72 l72Var = this.f6055b;
        switch (i) {
            case 0:
                m72 m72Var = l72Var.f7097a;
                C1027xl c1027xl = new C1027xl(1, m72Var.f7650a, m72Var.f7652c, m72Var.f7651b);
                t30 t30Var = l72Var.f7104h;
                C0097c8 c0097c8M7414b = t30Var.m7414b();
                ug1 ug1Var = t30Var.f12217a;
                C0006a5 c0006a5 = t30Var.f12219c;
                o51 o51Var = t30Var.f12221e;
                if (o51Var != null) {
                    C0831sb c0831sb = (C0831sb) o51Var.f8859b;
                    int i2 = 3;
                    C0058b5 c0058b5 = new C0058b5(i2, c0006a5, c0831sb);
                    C0006a5 c0006a6 = t30Var.f12220d;
                    if (o51Var != null) {
                        C0058b5 c0058b6 = new C0058b5(i2, c0006a6, c0831sb);
                        if (o51Var != null) {
                            String str = t30Var.f12223g;
                            hm0 hm0Var = t30Var.f12225i;
                            hm0Var.m3763b();
                            boolean z = false;
                            ur2 ur2Var = new ur2(ug1Var, c0058b5, c0058b6, c0831sb, str, hm0Var.f5068c.f13459b, ((Context) t30Var.m7414b().f1599b).getApplicationContext().getDir("sslcache", 0).getAbsolutePath());
                            c0097c8M7414b.getClass();
                            fx1 fx1Var = new fx1(ur2Var, c1027xl, l72Var);
                            ((hm0) c0097c8M7414b.f1600c).m3762a(new C0668o5(fx1Var));
                            l72Var.f7099c = fx1Var;
                            t30Var.f12219c.m86a((C0831sb) t30Var.f12221e.f8859b, new z42(l72Var));
                            t30Var.f12220d.m86a((C0831sb) t30Var.f12221e.f8859b, new wz1(l72Var, i2));
                            l72Var.f7099c.m3189o();
                            yr1 yr1Var = new yr1();
                            s82 s82Var = new s82();
                            s82Var.f11874a = jf0.f6169e;
                            l72Var.f7100d = s82Var;
                            l72Var.f7101e = new vh1(10);
                            Object obj = null;
                            l72Var.f7102f = new s31(obj, obj, new ft2(), 23);
                            l72Var.f7109m = new do2(t30Var, new yr1(), new b02(l72Var));
                            l72Var.f7110n = new do2(t30Var, yr1Var, new k72(l72Var));
                            s31 s31Var = l72Var.f7105i;
                            List list = Collections.EMPTY_LIST;
                            List<zv2> list2 = Collections.EMPTY_LIST;
                            HashMap mapM2457h = dy0.m2457h(l72Var.f7098b);
                            long j = Long.MIN_VALUE;
                            for (zv2 zv2Var : list2) {
                                ev1 ev1Var = new ev1(8, l72Var, zv2Var, z);
                                long j2 = zv2Var.f15751a;
                                iw1 iw1Var = zv2Var.f15752b;
                                if (j >= j2) {
                                    C0933v1.m7860g("Write ids were not in order.");
                                } else {
                                    l72Var.f7108l = 1 + j2;
                                    if (zv2Var.m9278c()) {
                                        if (s31Var.m7184K()) {
                                            s31Var.m7205p(ky2.m4902c("Restoring overwrite with id ", j2), null, new Object[0]);
                                        }
                                        l72Var.f7099c.m3179e("p", iw1Var.m4220a(), zv2Var.m9277b().mo1777n(true), null, ev1Var);
                                        rr1 rr1VarM2469v = dy0.m2469v(zv2Var.m9277b(), new lx2(l72Var.f7110n, iw1Var), mapM2457h);
                                        do2 do2Var = l72Var.f7110n;
                                        boolean z2 = false;
                                        objM8922a = do2Var.f3098g.m8922a(new yn2(do2Var, z2, zv2Var.f15752b, zv2Var.m9277b(), zv2Var.f15751a, rr1VarM2469v, 0));
                                    } else {
                                        if (s31Var.m7184K()) {
                                            s31Var.m7205p(ky2.m4902c("Restoring merge with id ", j2), null, new Object[0]);
                                        }
                                        l72Var.f7099c.m3179e("m", iw1Var.m4220a(), zv2Var.m9276a().m3165w(), null, ev1Var);
                                        C0363fv c0363fvM2468u = dy0.m2468u(zv2Var.m9276a(), l72Var.f7110n, iw1Var, mapM2457h);
                                        do2 do2Var2 = l72Var.f7110n;
                                        boolean z3 = false;
                                        objM8922a = do2Var2.f3098g.m8922a(new yn2(do2Var2, z3, zv2Var.f15752b, zv2Var.m9276a(), zv2Var.f15751a, c0363fvM2468u, 1));
                                    }
                                    j = j2;
                                }
                                break;
                            }
                            C1067yo c1067yo = AbstractC0364fw.f4237c;
                            Boolean bool = Boolean.FALSE;
                            l72Var.m4998n(c1067yo, bool);
                            l72Var.m4998n(AbstractC0364fw.f4238d, bool);
                        } else {
                            pt1.m6575i("Custom run loops are not supported!");
                        }
                    } else {
                        pt1.m6575i("Custom run loops are not supported!");
                    }
                } else {
                    pt1.m6575i("Custom run loops are not supported!");
                }
                break;
            case 1:
                l72Var.f7099c.m3177c("repo_interrupt");
                break;
            default:
                l72Var.f7099c.m3182h("repo_interrupt");
                break;
        }
    }
}
