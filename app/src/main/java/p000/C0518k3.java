package p000;

import android.content.Context;
import android.view.View;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: k3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0518k3 extends ol1 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f6496l = 1;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0711p3 f6497m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0518k3(C0711p3 c0711p3, Context context, im2 im2Var, View view) {
        super(context, im2Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f6497m = c0711p3;
        if ((im2Var.f5667G.f5034D & 32) != 32) {
            View view2 = c0711p3.f10112p;
            this.f9840e = view2 == null ? (View) c0711p3.f10110n : view2;
        }
        my0 my0Var = c0711p3.f10101D;
        this.f9843h = my0Var;
        ml1 ml1Var = this.f9844i;
        if (ml1Var != null) {
            ml1Var.mo5361e(my0Var);
        }
    }

    @Override // p000.ol1
    /* JADX INFO: renamed from: c */
    public final void mo4630c() {
        int i = this.f6496l;
        C0711p3 c0711p3 = this.f6497m;
        switch (i) {
            case 0:
                c0711p3.f10098A = null;
                c0711p3.f10102E = 0;
                super.mo4630c();
                break;
            default:
                el1 el1Var = c0711p3.f10105c;
                if (el1Var != null) {
                    el1Var.m2758c(true);
                }
                c0711p3.f10122z = null;
                super.mo4630c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0518k3(C0711p3 c0711p3, Context context, el1 el1Var, View view) {
        super(context, el1Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f6497m = c0711p3;
        this.f9841f = 8388613;
        my0 my0Var = c0711p3.f10101D;
        this.f9843h = my0Var;
        ml1 ml1Var = this.f9844i;
        if (ml1Var != null) {
            ml1Var.mo5361e(my0Var);
        }
    }
}
