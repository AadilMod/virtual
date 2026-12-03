package p000;

import com.google.android.gms.tasks.Task;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o41 implements InterfaceC1112zw, ku0, vy1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s41 f8840b;

    public /* synthetic */ o41(s41 s41Var, int i) {
        this.f8839a = i;
        this.f8840b = s41Var;
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        int i = this.f8839a;
        s41 s41Var = this.f8840b;
        int i2 = 2;
        int i3 = 1;
        yj0 yj0Var = (yj0) obj;
        switch (i) {
            case 0:
                k41 k41Var = s41Var.f11817g;
                k41Var.getClass();
                HashSet hashSet = new HashSet();
                for (C0023am c0023am : yj0Var.m8869w()) {
                    hashSet.add(li2.m5061b(c0023am.m284x(), 1) ? c0023am.m279A().m1103u() : c0023am.m282v().m8879u());
                }
                hashSet.toString();
                zx0.m9300q();
                qk1 qk1VarM4643a = k41Var.m4643a();
                C0990wl c0990wl = k41.f6566c;
                xk1.m8604v(c0990wl, "defaultItem is null");
                new C0507jt(i2, new fk1(qk1VarM4643a, xj1.m8563a(c0990wl), 2), new C0058b5(15, k41Var, hashSet)).m3515b();
                break;
            default:
                C0841sl c0841sl = s41Var.f11813c;
                r02 r02Var = c0841sl.f12038a;
                r02Var.getClass();
                new C0507jt(i3, new C0775qt(new C0655nt(new pj0(3, r02Var, yj0Var), i3).m3514a(new C0058b5(i3, c0841sl, yj0Var)).m3514a(new p41(1)), new p41(2), xx0.f14611m), new p41(3)).m3515b();
                break;
        }
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        int i = 3;
        int i2 = 4;
        int i3 = 2;
        int i4 = 0;
        int i5 = 1;
        switch (this.f8839a) {
            case 1:
                String str = (String) obj;
                s41 s41Var = this.f8840b;
                C0841sl c0841sl = s41Var.f11813c;
                c0841sl.getClass();
                jk1 jk1Var = new jk1(new CallableC0757qb(c0841sl, i5));
                r02 r02Var = c0841sl.f12038a;
                bw1 bw1VarM8867y = yj0.m8867y();
                r02Var.getClass();
                jk1 jk1Var2 = new jk1(new pj0(i3, r02Var, bw1VarM8867y));
                C0804rl c0804rl = new C0804rl(c0841sl, 0);
                w11 w11Var = xx0.f14612n;
                ik1 ik1Var = new ik1(new qk1(new qk1(new qk1(new fk1(new fk1(jk1Var, new qk1(jk1Var2, c0804rl, w11Var), 2), new C0804rl(c0841sl, 1), 0), w11Var, new C0804rl(c0841sl, 2)), new p41(6), w11Var), w11Var, new p41(7)), new w90(dk1.f3026a, 1), 2);
                o41 o41Var = new o41(s41Var, i);
                r00 r00Var = new r00(s41Var, str, new o41(s41Var, i2), new q41(s41Var, str, i5), new p41(8), 2);
                qk1 qk1Var = new qk1(s41Var.f11817g.m4643a(), w11Var, new p41(9));
                C0990wl c0990wlM8284v = C0990wl.m8284v();
                xk1.m8604v(c0990wlM8284v, "defaultItem is null");
                ik1 ik1Var2 = new ik1(new fk1(qk1Var, xj1.m8563a(c0990wlM8284v), 2), new w90(xj1.m8563a(C0990wl.m8284v()), 1), 2);
                ln0 ln0Var = (ln0) s41Var.f11823m;
                Task taskM5106c = ln0Var.m5106c();
                Executor executor = s41Var.f11825o;
                int i6 = 17;
                gk1 gk1Var = new gk1(i5, new xj1[]{new ak1(new C0058b5(i6, taskM5106c, executor), i4), new ak1(new C0058b5(i6, ln0Var.m5107d(), executor), i4)}, new vg3(new qm0(25)));
                bd2 bd2Var = s41Var.f11816f.f7194a;
                xk1.m8604v(bd2Var, "scheduler is null");
                C0058b5 c0058b5 = new C0058b5(16, s41Var, new fk1(gk1Var, bd2Var, 1));
                C0616mr c0616mr = s41Var.f11821k;
                if (c0616mr.f7992c ? str.equals("ON_FOREGROUND") : c0616mr.f7991b) {
                    zx0.m9301r();
                    return new qp0(new ik1(new ik1(ik1Var2, c0058b5, 0), r00Var, 0), 4);
                }
                zx0.m9300q();
                return new qp0(new ik1(new fk1(ik1Var, new qk1(new ik1(ik1Var2, c0058b5, 0), o41Var, w11Var), 2), r00Var, 0), 4);
            default:
                C0023am c0023am = (C0023am) obj;
                s41 s41Var2 = this.f8840b;
                s41Var2.getClass();
                if (c0023am.m283w()) {
                    return xj1.m8563a(c0023am);
                }
                k41 k41Var = s41Var2.f11817g;
                k41Var.getClass();
                String strM1103u = li2.m5061b(c0023am.m284x(), 1) ? c0023am.m279A().m1103u() : c0023am.m282v().m8879u();
                dt1 dt1Var = new dt1(new hk1(new ik1(k41Var.m4643a(), new qm0(21), 1), new qm0(22)), new qm0(23), 1);
                xk1.m8604v(strM1103u, "element is null");
                return new ik1(new gk1(i4, new bt1(i3, new bt1(i, new bt1(i5, new bt1(i4, dt1Var, new mg3(6, strM1103u, false)), new p41(4)), new w90(new fh2(), 1)), new n41(c0023am)), new p41(5)), new n41(c0023am), 1);
        }
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        long jM8881w;
        long jM8878t;
        C0023am c0023am = (C0023am) obj;
        s41 s41Var = this.f8840b;
        if (!s41Var.f11821k.f7991b) {
            no2 no2Var = s41Var.f11814d;
            if (li2.m5061b(c0023am.m284x(), 1)) {
                jM8881w = c0023am.m279A().m1105w();
                jM8878t = c0023am.m279A().m1102t();
            } else {
                if (!li2.m5061b(c0023am.m284x(), 2)) {
                    return false;
                }
                jM8881w = c0023am.m282v().m8881w();
                jM8878t = c0023am.m282v().m8878t();
            }
            no2Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis <= jM8881w || jCurrentTimeMillis >= jM8878t) {
                return false;
            }
        }
        return true;
    }
}
