package p000;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class xd1 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yd1 f14360a;

    public xd1(yd1 yd1Var) {
        this.f14360a = yd1Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        yd1 yd1Var = this.f14360a;
        vd1 vd1Var = yd1Var.f14910x;
        C0061b8 c0061b8 = yd1Var.f14892F;
        if (i != 1 || c0061b8.getInputMethodMode() == 2 || c0061b8.getContentView() == null) {
            return;
        }
        yd1Var.f14888B.removeCallbacks(vd1Var);
        vd1Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
