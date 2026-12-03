package p000;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class d72 implements mk2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ na0 f2884a;

    public d72(na0 na0Var) {
        this.f2884a = na0Var;
    }

    @Override // p000.mk2
    /* JADX INFO: renamed from: a */
    public final void mo1316a() {
        i43 i43Var = (i43) this.f2884a.f8326h;
        iw2.m4271v(i43Var.m6377c(), "Writing handshake requires an opened stream", new Object[0]);
        iw2.m4271v(!i43Var.f5383n, "Handshake already completed", new Object[0]);
        d43 d43VarM2987x = f43.m2987x();
        String str = i43Var.f5382m.f14220c;
        d43VarM2987x.m3527d();
        f43.m2983t((f43) d43VarM2987x.f4710b, str);
        i43Var.m6379i((f43) d43VarM2987x.m3525b());
    }

    @Override // p000.mk2
    /* JADX INFO: renamed from: b */
    public final void mo1317b(ak2 ak2Var) {
        na0 na0Var = this.f2884a;
        i43 i43Var = (i43) na0Var.f8326h;
        ArrayDeque arrayDeque = (ArrayDeque) na0Var.f8328j;
        if (ak2Var.m240f()) {
            iw2.m4271v(!na0Var.m5597n(), "Write stream was stopped gracefully while still needed.", new Object[0]);
        }
        if (!ak2Var.m240f() && !arrayDeque.isEmpty()) {
            if (i43Var.f5383n) {
                iw2.m4271v(!ak2Var.m240f(), "Handling write error with status OK.", new Object[0]);
                if (z30.m9053a(ak2Var) && !ak2Var.f312a.equals(zj2.ABORTED)) {
                    op1 op1Var = (op1) arrayDeque.poll();
                    i43Var.m6376b();
                    ja2 ja2Var = (ja2) na0Var.f8321c;
                    int i = op1Var.f9901a;
                    pn2 pn2VarM5608b = ((C0640ne) ja2Var.f6097b).m5608b();
                    pn2VarM5608b.m6516a("handleRejectedWrite");
                    C1019xd c1019xd = pn2VarM5608b.f10399a;
                    b41 b41Var = (b41) ((ob2) c1019xd.f14349b).m5841h("Reject batch", new lm0(c1019xd, i));
                    if (!b41Var.isEmpty()) {
                        pn2.m6515e(ak2Var, "Write failed at %s", ((jb0) b41Var.mo912t()).f6106a);
                    }
                    pn2VarM5608b.m6520f(i, ak2Var);
                    pn2VarM5608b.m6524j(i);
                    pn2VarM5608b.m6517b(b41Var, null);
                    na0Var.m5587c();
                }
            } else {
                iw2.m4271v(!ak2Var.m240f(), "Handling write error with status OK.", new Object[0]);
                if (z30.m9053a(ak2Var)) {
                    xx0.m8677e(1, "RemoteStore", "RemoteStore error before completed handshake; resetting stream token %s: %s", jw2.m4610g(i43Var.f5384o), ak2Var);
                    C1100zk c1100zk = i43.f5381p;
                    c1100zk.getClass();
                    i43Var.f5384o = c1100zk;
                    C1019xd c1019xd2 = (C1019xd) na0Var.f8322d;
                    ((ob2) c1019xd2.f14349b).m5842i(new bo0(8, c1019xd2, c1100zk), "Set stream token");
                }
            }
        }
        if (na0Var.m5597n()) {
            iw2.m4271v(na0Var.m5597n(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
            i43Var.mo3968g();
        }
    }
}
