package p000;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: renamed from: dh */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0276dh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0459ih f2997b;

    public /* synthetic */ RunnableC0276dh(AbstractC0459ih abstractC0459ih, int i) {
        this.f2996a = i;
        this.f2997b = abstractC0459ih;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        int i = this.f2996a;
        AbstractC0459ih abstractC0459ih = this.f2997b;
        switch (i) {
            case 0:
                AbstractC0423hh abstractC0423hh = abstractC0459ih.f5544i;
                if (abstractC0423hh != null) {
                    WindowManager windowManager = (WindowManager) abstractC0459ih.f5543h.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        rect = windowManager.getCurrentWindowMetrics().getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int iHeight = rect.height();
                    int[] iArr = new int[2];
                    abstractC0423hh.getLocationInWindow(iArr);
                    int height = (iHeight - (abstractC0423hh.getHeight() + iArr[1])) + ((int) abstractC0423hh.getTranslationY());
                    int i2 = abstractC0459ih.f5551p;
                    if (height < i2) {
                        ViewGroup.LayoutParams layoutParams = abstractC0423hh.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(AbstractC0459ih.f5535z, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            int i3 = abstractC0459ih.f5551p;
                            abstractC0459ih.f5552q = i3;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i3 - height) + marginLayoutParams.bottomMargin;
                            abstractC0423hh.requestLayout();
                        }
                    } else {
                        abstractC0459ih.f5552q = i2;
                    }
                }
                break;
            case 1:
                abstractC0459ih.m4100b();
                break;
            default:
                AbstractC0423hh abstractC0423hh2 = abstractC0459ih.f5544i;
                if (abstractC0423hh2 != null) {
                    if (abstractC0423hh2.getParent() != null) {
                        abstractC0423hh2.setVisibility(0);
                    }
                    if (abstractC0423hh2.getAnimationMode() != 1) {
                        int height2 = abstractC0423hh2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = abstractC0423hh2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        abstractC0423hh2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(abstractC0459ih.f5540e);
                        valueAnimator.setDuration(abstractC0459ih.f5538c);
                        valueAnimator.addListener(new C0018ah(abstractC0459ih, 1));
                        valueAnimator.addUpdateListener(new C0070bh(abstractC0459ih, 2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(abstractC0459ih.f5539d);
                        valueAnimatorOfFloat.addUpdateListener(new C0070bh(abstractC0459ih, 0));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(abstractC0459ih.f5541f);
                        valueAnimatorOfFloat2.addUpdateListener(new C0070bh(abstractC0459ih, 1));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(abstractC0459ih.f5536a);
                        animatorSet.addListener(new C0018ah(abstractC0459ih, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
