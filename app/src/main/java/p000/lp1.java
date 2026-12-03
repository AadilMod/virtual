package p000;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class lp1 {

    /* JADX INFO: renamed from: k */
    public static final Object f7388k = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f7389a = new Object();

    /* JADX INFO: renamed from: b */
    public final dc2 f7390b = new dc2();

    /* JADX INFO: renamed from: c */
    public int f7391c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f7392d;

    /* JADX INFO: renamed from: e */
    public volatile Object f7393e;

    /* JADX INFO: renamed from: f */
    public volatile Object f7394f;

    /* JADX INFO: renamed from: g */
    public int f7395g;

    /* JADX INFO: renamed from: h */
    public boolean f7396h;

    /* JADX INFO: renamed from: i */
    public boolean f7397i;

    /* JADX INFO: renamed from: j */
    public final RunnableC0479j1 f7398j;

    public lp1() {
        Object obj = f7388k;
        this.f7394f = obj;
        this.f7398j = new RunnableC0479j1(this, 17);
        this.f7393e = obj;
        this.f7395g = -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m5115a(String str) {
        C0011aa.m117D().f130q.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        C0933v1.m7860g(hl0.m3742g("Cannot invoke ", str, " on a background thread"));
    }

    /* JADX INFO: renamed from: b */
    public final void m5116b(me1 me1Var) {
        if (me1Var.f7739b) {
            if (!me1Var.mo4737d()) {
                me1Var.m5326a(false);
                return;
            }
            int i = me1Var.f7740c;
            int i2 = this.f7395g;
            if (i >= i2) {
                return;
            }
            me1Var.f7740c = i2;
            me1Var.f7738a.mo3089l(this.f7393e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5117c(me1 me1Var) {
        if (this.f7396h) {
            this.f7397i = true;
            return;
        }
        this.f7396h = true;
        do {
            this.f7397i = false;
            if (me1Var != null) {
                m5116b(me1Var);
                me1Var = null;
            } else {
                dc2 dc2Var = this.f7390b;
                dc2Var.getClass();
                bc2 bc2Var = new bc2(dc2Var);
                dc2Var.f2921c.put(bc2Var, Boolean.FALSE);
                while (bc2Var.hasNext()) {
                    m5116b((me1) ((Map.Entry) bc2Var.next()).getValue());
                    if (this.f7397i) {
                        break;
                    }
                }
            }
        } while (this.f7397i);
        this.f7396h = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m5118d(hc1 hc1Var, kt1 kt1Var) {
        Object obj;
        m5115a("observe");
        if (hc1Var.mo3682i().f6123c == wb1.f13808a) {
            return;
        }
        le1 le1Var = new le1(this, hc1Var, kt1Var);
        dc2 dc2Var = this.f7390b;
        ac2 ac2VarMo2216a = dc2Var.mo2216a(kt1Var);
        if (ac2VarMo2216a != null) {
            obj = ac2VarMo2216a.f177b;
        } else {
            ac2 ac2Var = new ac2(kt1Var, le1Var);
            dc2Var.f2922d++;
            ac2 ac2Var2 = dc2Var.f2920b;
            if (ac2Var2 == null) {
                dc2Var.f2919a = ac2Var;
                dc2Var.f2920b = ac2Var;
            } else {
                ac2Var2.f178c = ac2Var;
                ac2Var.f179d = ac2Var2;
                dc2Var.f2920b = ac2Var;
            }
            obj = null;
        }
        me1 me1Var = (me1) obj;
        if (me1Var != null && !me1Var.mo5031c(hc1Var)) {
            pt1.m6581o("Cannot add the same observer with different lifecycles");
        } else {
            if (me1Var != null) {
                return;
            }
            hc1Var.mo3682i().m4445a(le1Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo5121g(kt1 kt1Var) {
        m5115a("removeObserver");
        me1 me1Var = (me1) this.f7390b.mo2217d(kt1Var);
        if (me1Var == null) {
            return;
        }
        me1Var.mo5030b();
        me1Var.m5326a(false);
    }

    /* JADX INFO: renamed from: h */
    public void m5122h(Object obj) {
        m5115a("setValue");
        this.f7395g++;
        this.f7393e = obj;
        m5117c(null);
    }

    /* JADX INFO: renamed from: e */
    public void mo5119e() {
    }

    /* JADX INFO: renamed from: f */
    public void mo5120f() {
    }
}
