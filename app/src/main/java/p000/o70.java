package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public final class o70 extends e20 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f8881j = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.e20
    /* JADX INFO: renamed from: T */
    public final void mo2570T(Drawable drawable, float f) {
        switch (this.f8881j) {
            case 0:
                p70 p70Var = (p70) drawable;
                p70Var.f10202v.f11899b = f / 10000.0f;
                p70Var.invalidateSelf();
                int i = (int) f;
                AbstractC1059yg abstractC1059yg = p70Var.f11449b;
                if (abstractC1059yg.m8855b(true)) {
                    Context context = p70Var.f11448a;
                    if (p70Var.f10206z == null) {
                        LinearInterpolator linearInterpolator = AbstractC0301e6.f3342a;
                        p70Var.f10198B = zx0.m9304w(context, R.attr.motionEasingStandardInterpolator, linearInterpolator);
                        p70Var.f10199C = zx0.m9304w(context, R.attr.motionEasingEmphasizedAccelerateInterpolator, linearInterpolator);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        p70Var.f10206z = valueAnimator;
                        valueAnimator.setDuration(500L);
                        p70Var.f10206z.setFloatValues(0.0f, 1.0f);
                        p70Var.f10206z.setInterpolator(null);
                        p70Var.f10206z.addUpdateListener(new m70(p70Var, 0));
                    }
                    float f2 = i;
                    float f3 = (f2 < abstractC1059yg.f14961o * 10000.0f || f2 > abstractC1059yg.f14962p * 10000.0f) ? 0.0f : 1.0f;
                    float f4 = p70Var.f10203w;
                    ValueAnimator valueAnimator2 = p70Var.f10206z;
                    if (f3 != f4) {
                        if (valueAnimator2.isRunning()) {
                            p70Var.f10206z.cancel();
                        }
                        p70Var.f10203w = f3;
                        if (f3 != 1.0f) {
                            p70Var.f10197A = p70Var.f10199C;
                            p70Var.f10206z.reverse();
                        } else {
                            p70Var.f10197A = p70Var.f10198B;
                            p70Var.f10206z.start();
                        }
                    } else if (!valueAnimator2.isRunning()) {
                        p70Var.f10202v.f11902e = f3;
                        p70Var.invalidateSelf();
                    }
                    break;
                }
                break;
            default:
                ((MaterialButton) drawable).setDisplayedWidthIncrease(f);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.e20
    /* JADX INFO: renamed from: z */
    public final float mo2571z(Drawable drawable) {
        switch (this.f8881j) {
            case 0:
                return ((p70) drawable).f10202v.f11899b * 10000.0f;
            default:
                return ((MaterialButton) drawable).getDisplayedWidthIncrease();
        }
    }
}
