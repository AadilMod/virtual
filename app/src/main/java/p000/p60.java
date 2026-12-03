package p000;

/* JADX INFO: loaded from: classes.dex */
public final class p60 extends u60 {

    /* JADX INFO: renamed from: k */
    public final ux1 f10168k;

    /* JADX INFO: renamed from: l */
    public final C0548kx f10169l;

    /* JADX INFO: renamed from: m */
    public final ay0[] f10170m;

    /* JADX INFO: renamed from: n */
    public volatile ak2 f10171n;

    /* JADX INFO: renamed from: o */
    public String f10172o;

    /* JADX INFO: renamed from: p */
    public String f10173p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ q60 f10174q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p60(q60 q60Var, ux1 ux1Var, ay0[] ay0VarArr, String str, String str2) {
        super("connecting_and_lb");
        this.f10174q = q60Var;
        this.f10169l = C0548kx.m4895b();
        this.f10168k = ux1Var;
        this.f10170m = ay0VarArr;
        this.f10172o = str;
        this.f10173p = str2;
        if (str != null) {
            for (ay0 ay0Var : ay0VarArr) {
                ay0Var.mo771O(str, str2 != null ? str2 : "");
            }
        }
    }

    @Override // p000.u60, p000.InterfaceC0469ir
    /* JADX INFO: renamed from: g */
    public final void mo3070g(ak2 ak2Var) {
        super.mo3070g(ak2Var);
        synchronized (this.f10174q.f10723b) {
            try {
                q60 q60Var = this.f10174q;
                if (q60Var.f10728g != null) {
                    boolean zRemove = q60Var.f10730i.remove(this);
                    if (!this.f10174q.m6657h() && zRemove) {
                        q60 q60Var2 = this.f10174q;
                        q60Var2.f10725d.m3113b(q60Var2.f10727f);
                        if (((ak2) this.f10174q.f10731j.f1600c) != null) {
                            q60 q60Var3 = this.f10174q;
                            q60Var3.f10725d.m3113b(q60Var3.f10728g);
                            this.f10174q.f10728g = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10174q.f10725d.m3112a();
    }

    @Override // p000.u60, p000.InterfaceC0469ir
    /* JADX INFO: renamed from: i */
    public final void mo2737i(c61 c61Var) {
        if (this.f10168k.f13026a.m4495b()) {
            c61Var.f1579b.add("wait_for_ready");
            ak2 ak2Var = this.f10171n;
            if (ak2Var != null && !ak2Var.m240f()) {
                c61Var.m1311a(ak2Var, "Last Pick Failure");
            }
        }
        super.mo2737i(c61Var);
    }

    @Override // p000.u60
    /* JADX INFO: renamed from: q */
    public final void mo6422q(ak2 ak2Var) {
        m6423s();
        for (ay0 ay0Var : this.f10170m) {
            ay0Var.mo772R(ak2Var);
        }
    }

    /* JADX INFO: renamed from: s */
    public final synchronized void m6423s() {
        try {
            if (this.f10172o != null) {
                for (ay0 ay0Var : this.f10170m) {
                    ay0Var.mo769M();
                }
                this.f10172o = null;
                this.f10173p = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
