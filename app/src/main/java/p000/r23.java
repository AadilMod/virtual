package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class r23 extends q23 {

    /* JADX INFO: renamed from: v */
    public static final y23 f11339v = y23.m8716g(WindowInsets.CONSUMED, null);

    public r23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var, windowInsets);
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: h */
    public a61 mo5527h(int i) {
        return a61.m97d(this.f8153c.getInsets(w23.m8129a(i)));
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: i */
    public a61 mo5528i(int i) {
        return a61.m97d(this.f8153c.getInsetsIgnoringVisibility(w23.m8129a(i)));
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: d */
    public final void mo5524d(View view) {
    }
}
