package p000;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class uj1 extends cj1 {

    /* JADX INFO: renamed from: g */
    public final float f12842g;

    /* JADX INFO: renamed from: h */
    public final float f12843h;

    /* JADX INFO: renamed from: i */
    public final float f12844i;

    public uj1(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f12842g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f12843h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f12844i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    /* JADX INFO: renamed from: a */
    public final void m7765a(float f, boolean z, int i) {
        float interpolation = this.f1715a.getInterpolation(f);
        View view = this.f1716b;
        boolean z2 = (Gravity.getAbsoluteGravity(i, view.getLayoutDirection()) & 3) == 3;
        boolean z3 = z == z2;
        int width = view.getWidth();
        int height = view.getHeight();
        float f2 = width;
        if (f2 > 0.0f) {
            float f3 = height;
            if (f3 <= 0.0f) {
                return;
            }
            float f4 = this.f12842g / f2;
            float f5 = this.f12843h / f2;
            float f6 = this.f12844i / f3;
            if (z2) {
                f2 = 0.0f;
            }
            view.setPivotX(f2);
            if (!z3) {
                f5 = -f4;
            }
            float fM2597a = AbstractC0301e6.m2597a(0.0f, f5, interpolation);
            float f7 = fM2597a + 1.0f;
            float fM2597a2 = 1.0f - AbstractC0301e6.m2597a(0.0f, f6, interpolation);
            if (Float.isNaN(f7) || Float.isNaN(fM2597a2)) {
                return;
            }
            view.setScaleX(f7);
            view.setScaleY(fM2597a2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.setPivotX(z2 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f8 = z3 ? 1.0f - fM2597a : 1.0f;
                    float f9 = fM2597a2 != 0.0f ? (f7 / fM2597a2) * f8 : 1.0f;
                    if (!Float.isNaN(f8) && !Float.isNaN(f9)) {
                        childAt.setScaleX(f8);
                        childAt.setScaleY(f9);
                    }
                }
            }
        }
    }
}
