package p000;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class o23 extends n23 {

    /* JADX INFO: renamed from: r */
    public a61 f8820r;

    public o23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var, windowInsets);
        this.f8820r = null;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: b */
    public y23 mo5761b() {
        return y23.m8716g(this.f8153c.consumeStableInsets(), null);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: c */
    public y23 mo5762c() {
        return y23.m8716g(this.f8153c.consumeSystemWindowInsets(), null);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: k */
    public final a61 mo5763k() {
        if (this.f8820r == null) {
            WindowInsets windowInsets = this.f8153c;
            this.f8820r = a61.m96c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f8820r;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: r */
    public boolean mo5764r() {
        return this.f8153c.isConsumed();
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: w */
    public void mo5765w(a61 a61Var) {
        this.f8820r = a61Var;
    }
}
