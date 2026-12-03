package p000;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: renamed from: ej */
/* JADX INFO: loaded from: classes.dex */
public final class C0314ej implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3519a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3520b;

    public /* synthetic */ C0314ej(Object obj, int i) {
        this.f3519a = i;
        this.f3520b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f3519a;
        Object obj = this.f3520b;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sj1 sj1Var = ((BottomSheetBehavior) obj).f2044j;
                if (sj1Var != null) {
                    qj1 qj1Var = sj1Var.f11998b;
                    if (qj1Var.f11011i != fFloatValue) {
                        qj1Var.f11011i = fFloatValue;
                        sj1Var.f12002f = true;
                        sj1Var.f12003m = true;
                        sj1Var.invalidateSelf();
                    }
                }
                break;
            case 1:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                oj0 oj0Var = (oj0) obj;
                oj0Var.f9055c.setAlpha(iFloatValue);
                oj0Var.f9056d.setAlpha(iFloatValue);
                oj0Var.f9071s.invalidate();
                break;
            case 2:
                ((TextInputLayout) obj).f2183C0.m4213m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) obj;
                textView.setScaleX(fFloatValue2);
                textView.setScaleY(fFloatValue2);
                break;
        }
    }
}
