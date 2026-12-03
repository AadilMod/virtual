package p000;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class xf2 extends bg2 {

    /* JADX INFO: renamed from: c */
    public final zf2 f14375c;

    /* JADX INFO: renamed from: d */
    public final float f14376d;

    /* JADX INFO: renamed from: e */
    public final float f14377e;

    public xf2(zf2 zf2Var, float f, float f2) {
        this.f14375c = zf2Var;
        this.f14376d = f;
        this.f14377e = f2;
    }

    @Override // p000.bg2
    /* JADX INFO: renamed from: a */
    public final void mo1044a(Matrix matrix, qf2 qf2Var, int i, Canvas canvas) {
        zf2 zf2Var = this.f14375c;
        float f = zf2Var.f15465c;
        float f2 = this.f14377e;
        float f3 = zf2Var.f15464b;
        float f4 = this.f14376d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.f1287a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(m8547b());
        qf2Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = qf2Var.f10898f;
        int[] iArr = qf2.f10889i;
        iArr[0] = i2;
        iArr[1] = qf2Var.f10897e;
        iArr[2] = qf2Var.f10896d;
        Paint paint = qf2Var.f10895c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, qf2.f10890j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public final float m8547b() {
        zf2 zf2Var = this.f14375c;
        return (float) Math.toDegrees(Math.atan((zf2Var.f15465c - this.f14377e) / (zf2Var.f15464b - this.f14376d)));
    }
}
