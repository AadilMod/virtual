package p000;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.jsibbold.zoomage.ZoomageView;

/* JADX INFO: loaded from: classes.dex */
public final class p43 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final float[] f10145a = new float[9];

    /* JADX INFO: renamed from: b */
    public final Matrix f10146b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f10147c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ZoomageView f10148d;

    public p43(ZoomageView zoomageView, int i) {
        this.f10148d = zoomageView;
        this.f10147c = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ZoomageView zoomageView = this.f10148d;
        Matrix imageMatrix = zoomageView.getImageMatrix();
        Matrix matrix = this.f10146b;
        matrix.set(imageMatrix);
        float[] fArr = this.f10145a;
        matrix.getValues(fArr);
        fArr[this.f10147c] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        matrix.setValues(fArr);
        zoomageView.setImageMatrix(matrix);
    }
}
