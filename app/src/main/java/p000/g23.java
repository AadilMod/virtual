package p000;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class g23 extends m23 {

    /* JADX INFO: renamed from: e */
    public final WindowInsets.Builder f4338e;

    public g23(y23 y23Var) {
        super(y23Var);
        WindowInsets windowInsetsM8721f = y23Var.m8721f();
        this.f4338e = windowInsetsM8721f != null ? f23.m2891c(windowInsetsM8721f) : f23.m2890b();
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: b */
    public y23 mo2574b() {
        m5212a();
        y23 y23VarM8716g = y23.m8716g(this.f4338e.build(), null);
        a61[] a61VarArr = this.f7597b;
        v23 v23Var = y23VarM8716g.f14701a;
        v23Var.mo5535u(a61VarArr);
        v23Var.mo5534t(null);
        v23Var.mo5538y(this.f7598c);
        v23Var.mo5539z(this.f7599d);
        return y23VarM8716g;
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: e */
    public void mo3263e(a61 a61Var) {
        this.f4338e.setMandatorySystemGestureInsets(a61Var.m98e());
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: f */
    public void mo2575f(a61 a61Var) {
        this.f4338e.setStableInsets(a61Var.m98e());
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: g */
    public void mo3264g(a61 a61Var) {
        this.f4338e.setSystemGestureInsets(a61Var.m98e());
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: h */
    public void mo2576h(a61 a61Var) {
        this.f4338e.setSystemWindowInsets(a61Var.m98e());
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: i */
    public void mo3265i(a61 a61Var) {
        this.f4338e.setTappableElementInsets(a61Var.m98e());
    }

    public g23() {
        this.f4338e = f23.m2890b();
    }
}
