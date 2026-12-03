package p000;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class en2 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f3581a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f3582b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f3583c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f3584d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ gn2 f3585e;

    public en2(gn2 gn2Var, float f, float f2, float f3, float f4) {
        this.f3585e = gn2Var;
        this.f3581a = f;
        this.f3582b = f2;
        this.f3583c = f3;
        this.f3584d = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = (valueAnimator.getAnimatedFraction() * this.f3582b) + this.f3581a;
        float animatedFraction2 = (valueAnimator.getAnimatedFraction() * this.f3584d) + this.f3583c;
        gn2 gn2Var = this.f3585e;
        gn2Var.mo2745c(animatedFraction);
        gn2Var.f4599e.setAlpha(animatedFraction2);
    }
}
