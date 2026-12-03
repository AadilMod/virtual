package p000;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.jsibbold.zoomage.ZoomageView;

/* JADX INFO: loaded from: classes.dex */
public final class o43 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final Matrix f8843a;

    /* JADX INFO: renamed from: b */
    public final float[] f8844b = new float[9];

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Matrix f8845c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f8846d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f8847e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f8848f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f8849g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ZoomageView f8850h;

    public o43(ZoomageView zoomageView, Matrix matrix, float f, float f2, float f3, float f4) {
        this.f8850h = zoomageView;
        this.f8845c = matrix;
        this.f8846d = f;
        this.f8847e = f2;
        this.f8848f = f3;
        this.f8849g = f4;
        this.f8843a = new Matrix(zoomageView.getImageMatrix());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Matrix matrix = this.f8845c;
        Matrix matrix2 = this.f8843a;
        matrix2.set(matrix);
        float[] fArr = this.f8844b;
        matrix2.getValues(fArr);
        fArr[2] = (this.f8846d * fFloatValue) + fArr[2];
        fArr[5] = (this.f8847e * fFloatValue) + fArr[5];
        fArr[0] = (this.f8848f * fFloatValue) + fArr[0];
        fArr[4] = (this.f8849g * fFloatValue) + fArr[4];
        matrix2.setValues(fArr);
        this.f8850h.setImageMatrix(matrix2);
    }
}
