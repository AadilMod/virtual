package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class wf2 extends bg2 {

    /* JADX INFO: renamed from: c */
    public final yf2 f13866c;

    public wf2(yf2 yf2Var) {
        this.f13866c = yf2Var;
    }

    @Override // p000.bg2
    /* JADX INFO: renamed from: a */
    public final void mo1044a(Matrix matrix, qf2 qf2Var, int i, Canvas canvas) {
        yf2 yf2Var = this.f13866c;
        float f = yf2Var.f14944f;
        float f2 = yf2Var.f14945g;
        RectF rectF = new RectF(yf2Var.f14940b, yf2Var.f14941c, yf2Var.f14942d, yf2Var.f14943e);
        Paint paint = qf2Var.f10894b;
        boolean z = f2 < 0.0f;
        Path path = qf2Var.f10899g;
        int[] iArr = qf2.f10891k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = qf2Var.f10898f;
            iArr[2] = qf2Var.f10897e;
            iArr[3] = qf2Var.f10896d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = qf2Var.f10896d;
            iArr[2] = qf2Var.f10897e;
            iArr[3] = qf2Var.f10898f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = qf2.f10892l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, qf2Var.f10900h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
