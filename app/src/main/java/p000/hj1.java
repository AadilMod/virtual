package p000;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class hj1 extends cj1 {

    /* JADX INFO: renamed from: g */
    public final float f5001g;

    /* JADX INFO: renamed from: h */
    public final float f5002h;

    public hj1(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f5001g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f5002h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    /* JADX INFO: renamed from: a */
    public final AnimatorSet m3726a() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f1716b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new jj0(1));
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public final void m3727b(float f) {
        float interpolation = this.f1715a.getInterpolation(f);
        View view = this.f1716b;
        float width = view.getWidth();
        float height = view.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f2 = this.f5001g / width;
        float f3 = this.f5002h / height;
        float fM2597a = 1.0f - AbstractC0301e6.m2597a(0.0f, f2, interpolation);
        float fM2597a2 = 1.0f - AbstractC0301e6.m2597a(0.0f, f3, interpolation);
        if (Float.isNaN(fM2597a) || Float.isNaN(fM2597a2)) {
            return;
        }
        view.setScaleX(fM2597a);
        view.setPivotY(height);
        view.setScaleY(fM2597a2);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM2597a2 != 0.0f ? fM2597a / fM2597a2 : 1.0f);
            }
        }
    }
}
