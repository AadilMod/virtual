package p000;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class dq1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f3152a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fq1 f3153b;

    public dq1(fq1 fq1Var, float f) {
        this.f3153b = fq1Var;
        this.f3152a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3153b.m3125d(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f3152a);
    }
}
