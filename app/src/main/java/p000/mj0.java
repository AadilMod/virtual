package p000;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class mj0 extends e52 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ oj0 f7841a;

    public mj0(oj0 oj0Var) {
        this.f7841a = oj0Var;
    }

    @Override // p000.e52
    /* JADX INFO: renamed from: b */
    public final void mo2594b(RecyclerView recyclerView, int i, int i2) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        oj0 oj0Var = this.f7841a;
        int i3 = oj0Var.f9053a;
        int iComputeVerticalScrollRange = oj0Var.f9071s.computeVerticalScrollRange();
        int i4 = oj0Var.f9070r;
        oj0Var.f9072t = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
        int iComputeHorizontalScrollRange = oj0Var.f9071s.computeHorizontalScrollRange();
        int i5 = oj0Var.f9069q;
        boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
        oj0Var.f9073u = z;
        boolean z2 = oj0Var.f9072t;
        if (!z2 && !z) {
            if (oj0Var.f9074v != 0) {
                oj0Var.m5880e(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i4;
            oj0Var.f9064l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
            oj0Var.f9063k = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
        }
        if (oj0Var.f9073u) {
            float f2 = iComputeHorizontalScrollOffset;
            float f3 = i5;
            oj0Var.f9067o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
            oj0Var.f9066n = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
        }
        int i6 = oj0Var.f9074v;
        if (i6 == 0 || i6 == 1) {
            oj0Var.m5880e(1);
        }
    }
}
