package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ph1 extends do0 {

    /* JADX INFO: renamed from: o */
    public final s31 f10323o;

    /* JADX INFO: renamed from: p */
    public final j71 f10324p;

    /* JADX INFO: renamed from: q */
    public final C0731pn f10325q;

    /* JADX INFO: renamed from: r */
    public final C0918un f10326r;

    /* JADX INFO: renamed from: s */
    public List f10327s;

    /* JADX INFO: renamed from: t */
    public w71 f10328t;

    /* JADX INFO: renamed from: u */
    public boolean f10329u;

    /* JADX INFO: renamed from: v */
    public boolean f10330v;

    /* JADX INFO: renamed from: w */
    public ev1 f10331w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ qh1 f10332x;

    public ph1(qh1 qh1Var, s31 s31Var) {
        this.f10332x = qh1Var;
        List list = (List) s31Var.f11802c;
        this.f10327s = list;
        vq2 vq2Var = qh1Var.f10972n;
        this.f10323o = s31Var;
        j71 j71Var = new j71("Subchannel", qh1Var.f10980v.mo2353f(), j71.f6050d.incrementAndGet());
        this.f10324p = j71Var;
        C0918un c0918un = new C0918un(j71Var, vq2Var.mo7987p(), "Subchannel for " + list);
        this.f10326r = c0918un;
        this.f10325q = new C0731pn(c0918un, vq2Var);
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: A */
    public final void mo2319A() {
        this.f10332x.f10973o.m3115d();
        wx0.m8393q("not started", this.f10329u);
        if (this.f10330v) {
            return;
        }
        w71 w71Var = this.f10328t;
        if (w71Var.f13757x != null) {
            return;
        }
        w71Var.f13746m.execute(new p71(w71Var, 1));
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: D */
    public final void mo2320D() {
        ev1 ev1Var;
        qh1 qh1Var = this.f10332x;
        qh1Var.f10973o.m3115d();
        if (this.f10328t == null) {
            this.f10330v = true;
            return;
        }
        if (!this.f10330v) {
            this.f10330v = true;
        } else {
            if (!qh1Var.f10937I || (ev1Var = this.f10331w) == null) {
                return;
            }
            ev1Var.m2834g();
            this.f10331w = null;
        }
        if (!qh1Var.f10937I) {
            this.f10331w = qh1Var.f10973o.m3114c(new pf1(new RunnableC0479j1(this, 19)), 5L, TimeUnit.SECONDS, qh1Var.f10966h.f5030a.mo3734o());
        } else {
            w71 w71Var = this.f10328t;
            w71Var.f13746m.execute(new q71(w71Var, qh1.f10923g0, 0));
        }
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: E */
    public final void mo2321E(te1 te1Var) {
        qh1 qh1Var = this.f10332x;
        qh1Var.f10973o.m3115d();
        wx0.m8393q("already started", !this.f10329u);
        wx0.m8393q("already shutdown", !this.f10330v);
        wx0.m8393q("Channel is being terminated", !qh1Var.f10937I);
        this.f10329u = true;
        String strMo2353f = qh1Var.f10980v.mo2353f();
        vg3 vg3Var = qh1Var.f10979u;
        C0427hl c0427hl = qh1Var.f10966h;
        w71 w71Var = new w71(this.f10323o, strMo2353f, vg3Var, c0427hl, c0427hl.f5030a.mo3734o(), qh1Var.f10976r, qh1Var.f10973o, new te0(21, this, te1Var, false), qh1Var.f10944P, qh1Var.f10940L.m2245a(), this.f10326r, this.f10324p, this.f10325q, qh1Var.f10981w, qh1Var.f10957b, qh1Var.f10984z.f5562t.f10960c0);
        qh1Var.f10942N.m7779b(new d71("Child Subchannel started", c71.f1587a, qh1Var.f10972n.mo7987p(), w71Var));
        this.f10328t = w71Var;
        qh1Var.f10930B.add(w71Var);
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: H */
    public final void mo2322H(List list) {
        this.f10332x.f10973o.m3115d();
        this.f10327s = list;
        w71 w71Var = this.f10328t;
        w71Var.getClass();
        wx0.m8388l(list, "newAddressGroups");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wx0.m8388l(it.next(), "newAddressGroups contains null entry");
        }
        wx0.m8383g("newAddressGroups is empty", !list.isEmpty());
        w71Var.f13746m.execute(new RunnableC0592m3(24, w71Var, Collections.unmodifiableList(new ArrayList(list))));
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: t */
    public final List mo2324t() {
        this.f10332x.f10973o.m3115d();
        wx0.m8393q("not started", this.f10329u);
        return this.f10327s;
    }

    public final String toString() {
        return this.f10324p.toString();
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: u */
    public final C0490jc mo2325u() {
        return (C0490jc) this.f10323o.f11801b;
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: v */
    public final AbstractC0694on mo2326v() {
        return this.f10325q;
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: w */
    public final Object mo2327w() {
        wx0.m8393q("Subchannel is not started", this.f10329u);
        return this.f10328t;
    }
}
