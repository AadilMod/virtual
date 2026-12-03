package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class jn2 extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f6280b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SwipeRefreshLayout f6281c;

    public jn2(SwipeRefreshLayout swipeRefreshLayout, int i, int i2) {
        this.f6281c = swipeRefreshLayout;
        this.f6279a = i;
        this.f6280b = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        C0696op c0696op = this.f6281c.f829F;
        int i = this.f6279a;
        c0696op.setAlpha((int) (((this.f6280b - i) * f) + i));
    }
}
