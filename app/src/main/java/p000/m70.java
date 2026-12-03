package p000;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m70 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7647a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7648b;

    public /* synthetic */ m70(z42 z42Var, View view) {
        this.f7647a = 2;
        this.f7648b = z42Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f7647a;
        Object obj = this.f7648b;
        switch (i) {
            case 0:
                p70 p70Var = (p70) obj;
                p70Var.f10202v.f11902e = p70Var.f10197A.getInterpolation(p70Var.f10206z.getAnimatedFraction());
                break;
            case 1:
                ((ed0) obj).f267d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((View) ((v13) ((z42) obj).f15249a).f13091d.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ m70(Object obj, int i) {
        this.f7647a = i;
        this.f7648b = obj;
    }
}
