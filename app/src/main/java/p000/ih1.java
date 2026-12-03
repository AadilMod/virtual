package p000;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ih1 extends f40 {

    /* JADX INFO: renamed from: s */
    public v41 f5561s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ qh1 f5562t;

    public ih1(qh1 qh1Var) {
        this.f5562t = qh1Var;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: g */
    public final do0 mo2966g(s31 s31Var) {
        qh1 qh1Var = this.f5562t;
        qh1Var.f10973o.m3115d();
        wx0.m8393q("Channel is being terminated", !qh1Var.f10937I);
        return new ph1(qh1Var, s31Var);
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: k */
    public final AbstractC0694on mo2967k() {
        return this.f5562t.f10943O;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService mo2968m() {
        return this.f5562t.f10967i;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: n */
    public final fo2 mo2969n() {
        return this.f5562t.f10973o;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: u */
    public final void mo2972u() {
        fo2 fo2Var = this.f5562t.f10973o;
        fo2Var.m3115d();
        fo2Var.execute(new RunnableC0479j1(this, 18));
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: y */
    public final void mo2973y(EnumC0254cw enumC0254cw, se1 se1Var) {
        qh1 qh1Var = this.f5562t;
        qh1Var.f10973o.m3115d();
        wx0.m8388l(enumC0254cw, "newState");
        wx0.m8388l(se1Var, "newPicker");
        if (this != qh1Var.f10984z || qh1Var.f10929A) {
            return;
        }
        qh1Var.f10933E.m6658i(se1Var);
        if (enumC0254cw != EnumC0254cw.f2729e) {
            qh1Var.f10943O.mo6260k(2, "Entering {0} state with picker: {1}", enumC0254cw, se1Var);
            qh1Var.f10978t.m3944b(enumC0254cw);
        }
    }
}
