package p000;

import android.graphics.Matrix;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class tc0 {

    /* JADX INFO: renamed from: a */
    public final float[] f12331a;

    /* JADX INFO: renamed from: b */
    public final float[] f12332b;

    /* JADX INFO: renamed from: c */
    public final Matrix f12333c;

    public tc0(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[2];
        this.f12331a = fArr3;
        float[] fArr4 = new float[2];
        this.f12332b = fArr4;
        System.arraycopy(fArr, 0, fArr3, 0, 2);
        System.arraycopy(fArr2, 0, fArr4, 0, 2);
        this.f12333c = new Matrix();
    }

    /* JADX INFO: renamed from: a */
    public final void m7488a(float f) {
        float[] fArr = this.f12332b;
        float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
        float[] fArr2 = this.f12331a;
        double d = f;
        double d2 = fAtan2;
        fArr2[0] = (float) ((Math.cos(d2) * d) + ((double) fArr2[0]));
        fArr2[1] = (float) ((Math.sin(d2) * d) + ((double) fArr2[1]));
    }

    /* JADX INFO: renamed from: b */
    public final void m7489b() {
        Arrays.fill(this.f12331a, 0.0f);
        float[] fArr = this.f12332b;
        Arrays.fill(fArr, 0.0f);
        fArr[0] = 1.0f;
        this.f12333c.reset();
    }

    /* JADX INFO: renamed from: c */
    public final void m7490c(float f) {
        Matrix matrix = this.f12333c;
        matrix.reset();
        matrix.setRotate(f);
        matrix.mapPoints(this.f12331a);
        matrix.mapPoints(this.f12332b);
    }

    /* JADX INFO: renamed from: d */
    public final void m7491d(float f) {
        float[] fArr = this.f12331a;
        fArr[0] = fArr[0] * 1.0f;
        fArr[1] = fArr[1] * f;
        float[] fArr2 = this.f12332b;
        fArr2[0] = fArr2[0] * 1.0f;
        fArr2[1] = fArr2[1] * f;
    }

    /* JADX INFO: renamed from: e */
    public final void m7492e(float f) {
        float[] fArr = this.f12331a;
        fArr[0] = fArr[0] + f;
        fArr[1] = fArr[1] + 0.0f;
    }

    public tc0() {
        this.f12331a = new float[2];
        this.f12332b = new float[]{1.0f, 0.0f};
        this.f12333c = new Matrix();
    }
}
