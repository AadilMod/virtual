package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class sc1 extends uc0 {

    /* JADX INFO: renamed from: f */
    public float f11906f;

    /* JADX INFO: renamed from: g */
    public float f11907g;

    /* JADX INFO: renamed from: h */
    public float f11908h;

    /* JADX INFO: renamed from: i */
    public float f11909i;

    /* JADX INFO: renamed from: j */
    public float f11910j;

    /* JADX INFO: renamed from: k */
    public float f11911k;

    /* JADX INFO: renamed from: l */
    public int f11912l;

    /* JADX INFO: renamed from: m */
    public boolean f11913m;

    /* JADX INFO: renamed from: n */
    public float f11914n;

    /* JADX INFO: renamed from: o */
    public Pair f11915o;

    @Override // p000.uc0
    /* JADX INFO: renamed from: a */
    public final void mo3438a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        if (this.f11906f != rect.width()) {
            this.f11906f = rect.width();
            mo3444g();
        }
        float fMo3442e = mo3442e();
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - fMo3442e) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        cd1 cd1Var = (cd1) this.f12736a;
        if (cd1Var.f1654s) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f2 = this.f11906f / 2.0f;
        float f3 = fMo3442e / 2.0f;
        canvas.clipRect(-f2, -f3, f2, f3);
        int i = cd1Var.f14947a;
        this.f11907g = i * f;
        this.f11908h = Math.min(i / 2, cd1Var.m8854a()) * f;
        this.f11910j = cd1Var.f14958l * f;
        this.f11909i = Math.min(cd1Var.f14947a / 2.0f, cd1Var.m1378e()) * f;
        if (z || z2) {
            if ((z && cd1Var.f14953g == 2) || (z2 && cd1Var.f14954h == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && cd1Var.f14954h != 3)) {
                canvas.translate(0.0f, ((1.0f - f) * cd1Var.f14947a) / 2.0f);
            }
        }
        if (z2 && cd1Var.f14954h == 3) {
            this.f11914n = f;
        } else {
            this.f11914n = 1.0f;
        }
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: b */
    public final void mo3439b(Canvas canvas, Paint paint, int i, int i2) {
        int iM8835c = ye3.m8835c(i, i2);
        this.f11913m = false;
        cd1 cd1Var = (cd1) this.f12736a;
        int iMin = Math.min(cd1Var.f1655t, cd1Var.f14947a);
        if (iMin <= 0 || iM8835c == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iM8835c);
        Integer num = cd1Var.f1656u;
        float[] fArr = {(this.f11906f / 2.0f) - (num != null ? (cd1Var.f1655t / 2.0f) + num.floatValue() : this.f11907g / 2.0f), 0.0f};
        float f = iMin;
        m7233j(canvas, paint, new tc0(fArr, new float[]{1.0f, 0.0f}), f, f, (this.f11908h * f) / this.f11907g, null, 0.0f, 0.0f, 0.0f, false);
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: c */
    public final void mo3440c(Canvas canvas, Paint paint, sc0 sc0Var, int i) {
        int iM8835c = ye3.m8835c(sc0Var.f11900c, i);
        this.f11913m = sc0Var.f11905h;
        float f = sc0Var.f11898a;
        float f2 = sc0Var.f11899b;
        int i2 = sc0Var.f11901d;
        m7232i(canvas, paint, f, f2, iM8835c, i2, i2, sc0Var.f11902e, sc0Var.f11903f, true);
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: d */
    public final void mo3441d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int iM8835c = ye3.m8835c(i, i2);
        this.f11913m = false;
        m7232i(canvas, paint, f, f2, iM8835c, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: e */
    public final int mo3442e() {
        AbstractC1059yg abstractC1059yg = this.f12736a;
        return (((cd1) abstractC1059yg).f14958l * 2) + ((cd1) abstractC1059yg).f14947a;
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: f */
    public final int mo3443f() {
        return -1;
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: g */
    public final void mo3444g() {
        Path path = this.f12737b;
        path.rewind();
        cd1 cd1Var = (cd1) this.f12736a;
        if (cd1Var.m8855b(this.f11913m)) {
            int i = this.f11913m ? cd1Var.f14956j : cd1Var.f14957k;
            float f = this.f11906f;
            int i2 = (int) (f / i);
            this.f11911k = f / i2;
            for (int i3 = 0; i3 <= i2; i3++) {
                int i4 = i3 * 2;
                float f2 = i4 + 1;
                path.cubicTo(i4 + 0.48f, 0.0f, f2 - 0.48f, 1.0f, f2, 1.0f);
                float f3 = f2 + 0.48f;
                float f4 = i4 + 2;
                path.cubicTo(f3, 1.0f, f4 - 0.48f, 0.0f, f4, 0.0f);
            }
            Matrix matrix = this.f12740e;
            matrix.reset();
            matrix.setScale(this.f11911k / 2.0f, -2.0f);
            matrix.postTranslate(0.0f, 1.0f);
            path.transform(matrix);
        } else {
            path.lineTo(this.f11906f, 0.0f);
        }
        this.f12739d.setPath(path, false);
    }

    /* JADX INFO: renamed from: i */
    public final void m7232i(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float fM6242h;
        float fM6242h2;
        cd1 cd1Var;
        float f5;
        Canvas canvas2;
        Pair pair = this.f11915o;
        float fM2535b = e20.m2535b(f, 0.0f, 1.0f);
        float fM2535b2 = e20.m2535b(f2, 0.0f, 1.0f);
        float fM6242h3 = AbstractC0694on.m6242h(1.0f - this.f11914n, 1.0f, fM2535b);
        float fM6242h4 = AbstractC0694on.m6242h(1.0f - this.f11914n, 1.0f, fM2535b2);
        int iM2535b = (int) ((e20.m2535b(fM6242h3, 0.0f, 0.01f) * i2) / 0.01f);
        int iM2535b2 = (int) (((1.0f - e20.m2535b(fM6242h4, 0.99f, 1.0f)) * i3) / 0.01f);
        float f6 = this.f11906f;
        int i4 = (int) ((fM6242h3 * f6) + iM2535b);
        int i5 = (int) ((fM6242h4 * f6) - iM2535b2);
        float f7 = this.f11908h;
        float f8 = this.f11909i;
        if (f7 != f8) {
            float fMax = Math.max(f7, f8);
            float f9 = this.f11906f;
            float f10 = fMax / f9;
            fM6242h = AbstractC0694on.m6242h(this.f11908h, this.f11909i, e20.m2535b(i4 / f9, 0.0f, f10) / f10);
            float f11 = this.f11908h;
            float f12 = this.f11909i;
            float f13 = this.f11906f;
            fM6242h2 = AbstractC0694on.m6242h(f11, f12, e20.m2535b((f13 - i5) / f13, 0.0f, f10) / f10);
        } else {
            fM6242h = f7;
            fM6242h2 = fM6242h;
        }
        float f14 = (-this.f11906f) / 2.0f;
        cd1 cd1Var2 = (cd1) this.f12736a;
        boolean z2 = cd1Var2.m8855b(this.f11913m) && z && f3 > 0.0f;
        if (i4 <= i5) {
            float f15 = i4 + fM6242h;
            float f16 = i5 - fM6242h2;
            float f17 = fM6242h * 2.0f;
            float f18 = fM6242h2 * 2.0f;
            paint.setColor(i);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f11907g);
            ((tc0) pair.first).m7489b();
            ((tc0) pair.second).m7489b();
            ((tc0) pair.first).m7492e(f15 + f14);
            ((tc0) pair.second).m7492e(f16 + f14);
            if (i4 == 0 && f16 + fM6242h2 < f15 + fM6242h) {
                tc0 tc0Var = (tc0) pair.first;
                float f19 = this.f11907g;
                m7233j(canvas, paint, tc0Var, f17, f19, fM6242h, (tc0) pair.second, f18, f19, fM6242h2, true);
                return;
            }
            if (f15 - fM6242h > f16 - fM6242h2) {
                tc0 tc0Var2 = (tc0) pair.second;
                float f20 = this.f11907g;
                m7233j(canvas, paint, tc0Var2, f18, f20, fM6242h2, (tc0) pair.first, f17, f20, fM6242h, false);
                return;
            }
            float f21 = fM6242h2;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(cd1Var2.mo1376c() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z2) {
                float f22 = this.f11906f;
                float f23 = f15 / f22;
                float f24 = f16 / f22;
                cd1Var = cd1Var2;
                int i6 = this.f11913m ? cd1Var.f14956j : cd1Var.f14957k;
                if (i6 != this.f11912l) {
                    this.f11912l = i6;
                    mo3444g();
                }
                Path path = this.f12738c;
                path.rewind();
                float f25 = (-this.f11906f) / 2.0f;
                boolean zM8855b = cd1Var.m8855b(this.f11913m);
                if (zM8855b) {
                    float f26 = this.f11906f;
                    f5 = 1.0f;
                    float f27 = this.f11911k;
                    float f28 = f26 / f27;
                    float f29 = f4 / f28;
                    float f30 = f28 / (f28 + 1.0f);
                    f23 = (f23 + f29) * f30;
                    f24 = (f24 + f29) * f30;
                    f25 -= f27 * f4;
                } else {
                    f5 = 1.0f;
                }
                PathMeasure pathMeasure = this.f12739d;
                float length = pathMeasure.getLength() * f23;
                float length2 = pathMeasure.getLength() * f24;
                pathMeasure.getSegment(length, length2, path, true);
                tc0 tc0Var3 = (tc0) pair.first;
                tc0Var3.m7489b();
                pathMeasure.getPosTan(length, tc0Var3.f12331a, tc0Var3.f12332b);
                tc0 tc0Var4 = (tc0) pair.second;
                tc0Var4.m7489b();
                pathMeasure.getPosTan(length2, tc0Var4.f12331a, tc0Var4.f12332b);
                Matrix matrix = this.f12740e;
                matrix.reset();
                matrix.setTranslate(f25, 0.0f);
                tc0Var3.m7492e(f25);
                tc0Var4.m7492e(f25);
                if (zM8855b) {
                    float f31 = this.f11910j * f3;
                    matrix.postScale(f5, f31);
                    tc0Var3.m7491d(f31);
                    tc0Var4.m7491d(f31);
                }
                path.transform(matrix);
                canvas2 = canvas;
                canvas2.drawPath(path, paint);
            } else {
                float[] fArr = ((tc0) pair.first).f12331a;
                float f32 = fArr[0];
                float f33 = fArr[1];
                float[] fArr2 = ((tc0) pair.second).f12331a;
                canvas.drawLine(f32, f33, fArr2[0], fArr2[1], paint);
                canvas2 = canvas;
                cd1Var = cd1Var2;
            }
            if (cd1Var.mo1376c()) {
                return;
            }
            if (f15 > 0.0f && fM6242h > 0.0f) {
                m7233j(canvas2, paint, (tc0) pair.first, f17, this.f11907g, fM6242h, null, 0.0f, 0.0f, 0.0f, false);
            }
            if (f16 >= this.f11906f || f21 <= 0.0f) {
                return;
            }
            m7233j(canvas, paint, (tc0) pair.second, f18, this.f11907g, f21, null, 0.0f, 0.0f, 0.0f, false);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7233j(Canvas canvas, Paint paint, tc0 tc0Var, float f, float f2, float f3, tc0 tc0Var2, float f4, float f5, float f6, boolean z) {
        float f7;
        float f8;
        float fMin = Math.min(f2, this.f11907g);
        float f9 = (-f) / 2.0f;
        float f10 = (-fMin) / 2.0f;
        float f11 = f / 2.0f;
        float f12 = fMin / 2.0f;
        RectF rectF = new RectF(f9, f10, f11, f12);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (tc0Var2 != null) {
            float[] fArr = tc0Var2.f12332b;
            float[] fArr2 = tc0Var2.f12331a;
            float fMin2 = Math.min(f5, this.f11907g);
            float fMin3 = Math.min(f4 / 2.0f, (f6 * fMin2) / this.f11907g);
            RectF rectF2 = new RectF();
            if (z) {
                float f13 = (fArr2[0] - fMin3) - (tc0Var.f12331a[0] - f3);
                if (f13 > 0.0f) {
                    tc0Var2.m7492e((-f13) / 2.0f);
                    f8 = f4 + f13;
                } else {
                    f8 = f4;
                }
                rectF2.set(0.0f, f10, f11, f12);
            } else {
                float f14 = (fArr2[0] + fMin3) - (tc0Var.f12331a[0] + f3);
                if (f14 < 0.0f) {
                    tc0Var2.m7492e((-f14) / 2.0f);
                    f7 = f4 - f14;
                } else {
                    f7 = f4;
                }
                rectF2.set(f9, f10, 0.0f, f12);
                f8 = f7;
            }
            RectF rectF3 = new RectF((-f8) / 2.0f, (-fMin2) / 2.0f, f8 / 2.0f, fMin2 / 2.0f);
            canvas.translate(fArr2[0], fArr2[1]);
            canvas.rotate(uc0.m7682h(fArr));
            Path path = new Path();
            path.addRoundRect(rectF3, fMin3, fMin3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-uc0.m7682h(fArr));
            canvas.translate(-fArr2[0], -fArr2[1]);
            float[] fArr3 = tc0Var.f12331a;
            canvas.translate(fArr3[0], fArr3[1]);
            canvas.rotate(uc0.m7682h(tc0Var.f12332b));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f3, f3, paint);
        } else {
            float[] fArr4 = tc0Var.f12331a;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(uc0.m7682h(tc0Var.f12332b));
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        canvas.restore();
    }
}
