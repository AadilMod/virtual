package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class yf2 extends ag2 {

    /* JADX INFO: renamed from: h */
    public static final RectF f14939h = new RectF();

    /* JADX INFO: renamed from: b */
    public final float f14940b;

    /* JADX INFO: renamed from: c */
    public final float f14941c;

    /* JADX INFO: renamed from: d */
    public final float f14942d;

    /* JADX INFO: renamed from: e */
    public final float f14943e;

    /* JADX INFO: renamed from: f */
    public float f14944f;

    /* JADX INFO: renamed from: g */
    public float f14945g;

    public yf2(float f, float f2, float f3, float f4) {
        this.f14940b = f;
        this.f14941c = f2;
        this.f14942d = f3;
        this.f14943e = f4;
    }

    @Override // p000.ag2
    /* JADX INFO: renamed from: a */
    public final void mo203a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f269a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f = this.f14942d;
        float f2 = this.f14943e;
        RectF rectF = f14939h;
        rectF.set(this.f14940b, this.f14941c, f, f2);
        path.arcTo(rectF, this.f14944f, this.f14945g, false);
        path.transform(matrix);
    }
}
