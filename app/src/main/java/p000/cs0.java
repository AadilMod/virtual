package p000;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class cs0 extends gs0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hs0 f2553a;

    public cs0(hs0 hs0Var) {
        this.f2553a = hs0Var;
    }

    @Override // p000.gs0
    /* JADX INFO: renamed from: a */
    public final void mo1879a() {
        hs0 hs0Var = this.f2553a;
        ((qc2) hs0Var.f5180Z.f3682b).m6724a();
        yx0.m8967h(hs0Var);
        Bundle bundle = hs0Var.f5183b;
        hs0Var.f5180Z.m2822F(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
