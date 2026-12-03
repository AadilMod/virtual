package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class t23 extends s23 {

    /* JADX INFO: renamed from: w */
    public static final y23 f12214w = y23.m8716g(WindowInsets.CONSUMED, null);

    public t23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var, windowInsets);
    }

    @Override // p000.r23, p000.n23, p000.v23
    /* JADX INFO: renamed from: h */
    public a61 mo5527h(int i) {
        return a61.m97d(this.f8153c.getInsets(x23.m8446a(i)));
    }

    @Override // p000.r23, p000.n23, p000.v23
    /* JADX INFO: renamed from: i */
    public a61 mo5528i(int i) {
        return a61.m97d(this.f8153c.getInsetsIgnoringVisibility(x23.m8446a(i)));
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: o */
    public void mo5530o(View view) {
    }
}
