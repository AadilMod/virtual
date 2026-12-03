package p000;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class q10 extends sj1 {

    /* JADX INFO: renamed from: N */
    public static final /* synthetic */ int f10623N = 0;

    /* JADX INFO: renamed from: M */
    public p10 f10624M;

    @Override // p000.sj1
    /* JADX INFO: renamed from: d */
    public final void mo6628d(Canvas canvas) {
        if (this.f10624M.f10063q.isEmpty()) {
            super.mo6628d(canvas);
            return;
        }
        canvas.save();
        int i = Build.VERSION.SDK_INT;
        p10 p10Var = this.f10624M;
        if (i >= 26) {
            canvas.clipOutRect(p10Var.f10063q);
        } else {
            canvas.clipRect(p10Var.f10063q, Region.Op.DIFFERENCE);
        }
        super.mo6628d(canvas);
        canvas.restore();
    }

    @Override // p000.sj1, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f10624M = new p10(this.f10624M);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public final void m6629t(float f, float f2, float f3, float f4) {
        RectF rectF = this.f10624M.f10063q;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
