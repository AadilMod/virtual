package p000;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class vv1 extends dd1 {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ b03 f13559q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv1(b03 b03Var, Context context) {
        super(context);
        this.f13559q = b03Var;
    }

    @Override // p000.dd1
    /* JADX INFO: renamed from: d */
    public final float mo2225d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // p000.dd1
    /* JADX INFO: renamed from: e */
    public final int mo2226e(int i) {
        return Math.min(100, super.mo2226e(i));
    }

    @Override // p000.dd1
    /* JADX INFO: renamed from: h */
    public final void mo2229h(View view, l52 l52Var) {
        b03 b03Var = this.f13559q;
        int[] iArrM826a = b03Var.m826a(b03Var.f1077a.getLayoutManager(), view);
        int i = iArrM826a[0];
        int i2 = iArrM826a[1];
        int iCeil = (int) Math.ceil(((double) mo2226e(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
        if (iCeil > 0) {
            l52Var.f7080a = i;
            l52Var.f7081b = i2;
            l52Var.f7082c = iCeil;
            l52Var.f7084e = this.f2941j;
            l52Var.f7085f = true;
        }
    }
}
