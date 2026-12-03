package p000;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: renamed from: lp */
/* JADX INFO: loaded from: classes.dex */
public final class C0577lp implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7381a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7382b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7383c;

    public /* synthetic */ C0577lp(int i, Object obj, Object obj2) {
        this.f7381a = i;
        this.f7383c = obj;
        this.f7382b = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f7381a;
        Object obj = this.f7383c;
        Object obj2 = this.f7382b;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C0696op c0696op = (C0696op) obj;
                C0651np c0651np = (C0651np) obj2;
                C0696op.m6280d(fFloatValue, c0651np);
                c0696op.m6281a(fFloatValue, c0651np, false);
                c0696op.invalidateSelf();
                break;
            default:
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj2;
                layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((gn2) obj).f4599e.setLayoutParams(layoutParams);
                break;
        }
    }
}
