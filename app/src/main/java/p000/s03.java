package p000;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class s03 extends r03 {
    @Override // p000.r03
    /* JADX INFO: renamed from: I */
    public final void mo6881I(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p000.r03
    /* JADX INFO: renamed from: J */
    public final void mo6882J(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p000.r03
    /* JADX INFO: renamed from: K */
    public final void mo6883K(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p000.r03
    /* JADX INFO: renamed from: L */
    public final void mo6884L(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: n */
    public final float mo7153n(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: u */
    public final void mo7154u(View view, float f) {
        view.setTransitionAlpha(f);
    }
}
