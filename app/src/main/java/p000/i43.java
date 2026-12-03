package p000;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i43 extends AbstractC0709p1 {

    /* JADX INFO: renamed from: p */
    public static final C1100zk f5381p = AbstractC0074bl.f1327b;

    /* JADX INFO: renamed from: m */
    public final x30 f5382m;

    /* JADX INFO: renamed from: n */
    public boolean f5383n;

    /* JADX INFO: renamed from: o */
    public AbstractC0074bl f5384o;

    public i43(ao0 ao0Var, C0980wb c0980wb, x30 x30Var, d72 d72Var) {
        pn1 pn1Var = do0.f3081a;
        if (pn1Var == null) {
            synchronized (do0.class) {
                try {
                    pn1Var = do0.f3081a;
                    if (pn1Var == null) {
                        on1 on1Var = on1.f9879c;
                        String strM6512a = pn1.m6512a("google.firestore.v1.Firestore", "Write");
                        f43 f43VarM2986w = f43.m2986w();
                        qi0 qi0Var = p02.f10050a;
                        pn1 pn1Var2 = new pn1(on1Var, strM6512a, new o02(f43VarM2986w), new o02(g43.m3268u()), true);
                        do0.f3081a = pn1Var2;
                        pn1Var = pn1Var2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        super(ao0Var, pn1Var, c0980wb, EnumC0943vb.f13255d, EnumC0943vb.f13254c, d72Var);
        this.f5383n = false;
        this.f5384o = f5381p;
        this.f5382m = x30Var;
    }

    @Override // p000.AbstractC0709p1
    /* JADX INFO: renamed from: e */
    public final void mo3946e(Object obj) {
        this.f5384o = ((g43) obj).m3270v();
        this.f5383n = true;
        na0 na0Var = ((d72) this.f10062l).f2884a;
        C1019xd c1019xd = (C1019xd) na0Var.f8322d;
        i43 i43Var = (i43) na0Var.f8326h;
        ((ob2) c1019xd.f14349b).m5842i(new bo0(8, c1019xd, i43Var.f5384o), "Set stream token");
        Iterator it = ((ArrayDeque) na0Var.f8328j).iterator();
        while (it.hasNext()) {
            i43Var.m3970j(((op1) it.next()).f9904d);
        }
    }

    @Override // p000.AbstractC0709p1
    /* JADX INFO: renamed from: f */
    public final void mo3947f(Object obj) {
        g43 g43Var = (g43) obj;
        this.f5384o = g43Var.m3270v();
        this.f10061k.f5580d = 0L;
        er2 er2VarM3269t = g43Var.m3269t();
        this.f5382m.getClass();
        gi2 gi2VarM8450f = x30.m8450f(er2VarM3269t);
        int iM3272x = g43Var.m3272x();
        ArrayList arrayList = new ArrayList(iM3272x);
        for (int i = 0; i < iM3272x; i++) {
            h43 h43VarM3271w = g43Var.m3271w(i);
            gi2 gi2VarM8450f2 = x30.m8450f(h43VarM3271w.m3610v());
            if (gi2.f4541b.equals(gi2VarM8450f2)) {
                gi2VarM8450f2 = gi2VarM8450f;
            }
            int iM3609u = h43VarM3271w.m3609u();
            ArrayList arrayList2 = new ArrayList(iM3609u);
            for (int i2 = 0; i2 < iM3609u; i2++) {
                arrayList2.add(h43VarM3271w.m3608t(i2));
            }
            arrayList.add(new pp1(gi2VarM8450f2, arrayList2));
        }
        na0 na0Var = ((d72) this.f10062l).f2884a;
        op1 op1Var = (op1) ((ArrayDeque) na0Var.f8328j).poll();
        AbstractC0074bl abstractC0074bl = ((i43) na0Var.f8326h).f5384o;
        List list = op1Var.f9904d;
        iw2.m4271v(list.size() == arrayList.size(), "Mutations sent %d must equal results received %d", Integer.valueOf(list.size()), Integer.valueOf(arrayList.size()));
        b41 b41VarMo915w = fb0.f3858a;
        for (int i3 = 0; i3 < list.size(); i3++) {
            b41VarMo915w = b41VarMo915w.mo915w(((np1) list.get(i3)).f8636a, ((pp1) arrayList.get(i3)).f10433a);
        }
        ry0 ry0Var = new ry0(op1Var, gi2VarM8450f, arrayList, abstractC0074bl, b41VarMo915w, 2);
        pn2 pn2VarM5608b = ((C0640ne) ((ja2) na0Var.f8321c).f6097b).m5608b();
        pn2VarM5608b.m6516a("handleSuccessfulWrite");
        op1 op1Var2 = (op1) ry0Var.f11742b;
        pn2VarM5608b.m6520f(op1Var2.f9901a, null);
        pn2VarM5608b.m6524j(op1Var2.f9901a);
        C1019xd c1019xd = pn2VarM5608b.f10399a;
        pn2VarM5608b.m6517b((b41) ((ob2) c1019xd.f14349b).m5841h("Acknowledge batch", new C0058b5(20, c1019xd, ry0Var)), null);
        na0Var.m5587c();
    }

    @Override // p000.AbstractC0709p1
    /* JADX INFO: renamed from: g */
    public final void mo3968g() {
        this.f5383n = false;
        super.mo3968g();
    }

    @Override // p000.AbstractC0709p1
    /* JADX INFO: renamed from: h */
    public final void mo3969h() {
        if (this.f5383n) {
            m3970j(Collections.EMPTY_LIST);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3970j(List list) {
        iw2.m4271v(m6377c(), "Writing mutations requires an opened stream", new Object[0]);
        iw2.m4271v(this.f5383n, "Handshake must be complete before writing mutations", new Object[0]);
        d43 d43VarM2987x = f43.m2987x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a43 a43VarM8460i = this.f5382m.m8460i((np1) it.next());
            d43VarM2987x.m3527d();
            f43.m2985v((f43) d43VarM2987x.f4710b, a43VarM8460i);
        }
        AbstractC0074bl abstractC0074bl = this.f5384o;
        d43VarM2987x.m3527d();
        f43.m2984u((f43) d43VarM2987x.f4710b, abstractC0074bl);
        m6379i((f43) d43VarM2987x.m3525b());
    }
}
