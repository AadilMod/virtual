package p000;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: renamed from: eu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0325eu implements cc1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ mu1 f3675a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractActivityC0619mu f3676b;

    public /* synthetic */ C0325eu(mu1 mu1Var, AbstractActivityC0619mu abstractActivityC0619mu) {
        this.f3675a = mu1Var;
        this.f3676b = abstractActivityC0619mu;
    }

    @Override // p000.cc1
    /* JADX INFO: renamed from: f */
    public final void mo1375f(hc1 hc1Var, vb1 vb1Var) {
        if (vb1Var == vb1.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.f3676b.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            this.f3675a.m5469b(onBackInvokedDispatcher);
        }
    }
}
