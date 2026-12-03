package p000;

import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: fu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0362fu implements cc1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4213b;

    public /* synthetic */ C0362fu(Object obj, int i) {
        this.f4212a = i;
        this.f4213b = obj;
    }

    @Override // p000.cc1
    /* JADX INFO: renamed from: f */
    public final void mo1375f(hc1 hc1Var, vb1 vb1Var) {
        Window window;
        View viewPeekDecorView;
        int i = this.f4212a;
        Object obj = this.f4213b;
        switch (i) {
            case 0:
                ks0 ks0Var = (ks0) obj;
                if (vb1Var == vb1.ON_STOP && (window = ks0Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                ks0 ks0Var2 = (ks0) obj;
                if (vb1Var == vb1.ON_DESTROY) {
                    ks0Var2.f8036b.f5333b = null;
                    if (!ks0Var2.isChangingConfigurations()) {
                        ks0Var2.mo3848g().m7399a();
                    }
                    ViewTreeObserverOnDrawListenerC0508ju viewTreeObserverOnDrawListenerC0508ju = ks0Var2.f8040f;
                    ks0 ks0Var3 = viewTreeObserverOnDrawListenerC0508ju.f6408d;
                    ks0Var3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC0508ju);
                    ks0Var3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC0508ju);
                }
                break;
            default:
                qc2 qc2Var = (qc2) obj;
                if (vb1Var == vb1.ON_START) {
                    qc2Var.f10854h = true;
                } else if (vb1Var == vb1.ON_STOP) {
                    qc2Var.f10854h = false;
                }
                break;
        }
    }
}
