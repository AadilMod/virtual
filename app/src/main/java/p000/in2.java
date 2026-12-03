package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class in2 extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SwipeRefreshLayout f5682b;

    public /* synthetic */ in2(SwipeRefreshLayout swipeRefreshLayout, int i) {
        this.f5681a = i;
        this.f5682b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.f5681a;
        SwipeRefreshLayout swipeRefreshLayout = this.f5682b;
        switch (i) {
            case 0:
                swipeRefreshLayout.setAnimationProgress(f);
                break;
            case 1:
                swipeRefreshLayout.setAnimationProgress(1.0f - f);
                break;
            case 2:
                int iAbs = swipeRefreshLayout.f827D - Math.abs(swipeRefreshLayout.f826C);
                int i2 = swipeRefreshLayout.f825B;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((i2 + ((int) ((iAbs - i2) * f))) - swipeRefreshLayout.f859z.getTop());
                C0696op c0696op = swipeRefreshLayout.f829F;
                float f2 = 1.0f - f;
                C0651np c0651np = c0696op.f9895a;
                if (f2 != c0651np.f8625p) {
                    c0651np.f8625p = f2;
                }
                c0696op.invalidateSelf();
                break;
            default:
                swipeRefreshLayout.m580k(f);
                break;
        }
    }
}
