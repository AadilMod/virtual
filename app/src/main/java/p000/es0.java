package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class es0 extends gs0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0777qv f3639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicReference f3640b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ cy0 f3641c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0057b4 f3642d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ hs0 f3643e;

    public es0(hs0 hs0Var, C0777qv c0777qv, AtomicReference atomicReference, cy0 cy0Var, InterfaceC0057b4 interfaceC0057b4) {
        this.f3643e = hs0Var;
        this.f3639a = c0777qv;
        this.f3640b = atomicReference;
        this.f3641c = cy0Var;
        this.f3642d = interfaceC0057b4;
    }

    @Override // p000.gs0
    /* JADX INFO: renamed from: a */
    public final void mo1879a() {
        StringBuilder sb = new StringBuilder("fragment_");
        hs0 hs0Var = this.f3643e;
        sb.append(hs0Var.f5189f);
        sb.append("_rq#");
        sb.append(hs0Var.f5182a0.getAndIncrement());
        String string = sb.toString();
        hs0 hs0Var2 = (hs0) this.f3639a.f11180b;
        js0 js0Var = hs0Var2.f5203z;
        this.f3640b.set((js0Var != null ? js0Var.f6393q : hs0Var2.m3840Q()).f8043o.m4869d(string, hs0Var, this.f3641c, this.f3642d));
    }
}
