package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: renamed from: gp */
/* JADX INFO: loaded from: classes.dex */
public final class C0394gp extends uc0 {

    /* JADX INFO: renamed from: f */
    public float f4616f;

    /* JADX INFO: renamed from: g */
    public float f4617g;

    /* JADX INFO: renamed from: h */
    public float f4618h;

    /* JADX INFO: renamed from: i */
    public float f4619i;

    /* JADX INFO: renamed from: j */
    public float f4620j;

    /* JADX INFO: renamed from: k */
    public float f4621k;

    /* JADX INFO: renamed from: l */
    public int f4622l;

    /* JADX INFO: renamed from: m */
    public float f4623m;

    /* JADX INFO: renamed from: n */
    public boolean f4624n;

    /* JADX INFO: renamed from: o */
    public float f4625o;

    /* JADX INFO: renamed from: p */
    public final RectF f4626p;

    /* JADX INFO: renamed from: q */
    public final Pair f4627q;

    public C0394gp(C0733pp c0733pp) {
        super(c0733pp);
        this.f4626p = new RectF();
        this.f4627q = new Pair(new tc0(), new tc0());
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: a */
    public final void mo3438a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        float fWidth = rect.width() / m3447k();
        float fHeight = rect.height() / m3447k();
        C0733pp c0733pp = (C0733pp) this.f12736a;
        float f2 = (c0733pp.f10429r / 2.0f) + c0733pp.f10430s;
        canvas.translate((f2 * fWidth) + rect.left, (f2 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (c0733pp.f10431t != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        int i = c0733pp.f14947a;
        this.f4616f = i * f;
        this.f4617g = Math.min(i / 2, c0733pp.m8854a()) * f;
        this.f4618h = c0733pp.f14958l * f;
        int i2 = c0733pp.f10429r;
        int i3 = c0733pp.f14947a;
        float f4 = (i2 - i3) / 2.0f;
        this.f4619i = f4;
        if (z || z2) {
            float f5 = ((1.0f - f) * i3) / 2.0f;
            if ((z && c0733pp.f14953g == 2) || (z2 && c0733pp.f14954h == 1)) {
                this.f4619i = f4 + f5;
            } else if ((z && c0733pp.f14953g == 1) || (z2 && c0733pp.f14954h == 2)) {
                this.f4619i = f4 - f5;
            }
        }
        if (z2 && c0733pp.f14954h == 3) {
            this.f4625o = f;
        } else {
            this.f4625o = 1.0f;
        }
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: c */
    public final void mo3440c(Canvas canvas, Paint paint, sc0 sc0Var, int i) {
        int iM8835c = ye3.m8835c(sc0Var.f11900c, i);
        canvas.save();
        canvas.rotate(sc0Var.f11904g);
        this.f4624n = sc0Var.f11905h;
        float f = sc0Var.f11898a;
        float f2 = sc0Var.f11899b;
        int i2 = sc0Var.f11901d;
        m3445i(canvas, paint, f, f2, iM8835c, i2, i2, sc0Var.f11902e, sc0Var.f11903f, true);
        canvas.restore();
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: d */
    public final void mo3441d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int iM8835c = ye3.m8835c(i, i2);
        this.f4624n = false;
        m3445i(canvas, paint, f, f2, iM8835c, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: e */
    public final int mo3442e() {
        return m3447k();
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: f */
    public final int mo3443f() {
        return m3447k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.uc0
    /* JADX INFO: renamed from: g */
    public final void mo3444g() {
        int i;
        Path path = this.f12737b;
        path.rewind();
        path.moveTo(1.0f, 0.0f);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = 2;
            if (i3 >= 2) {
                break;
            }
            path.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            path.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            path.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            path.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
            i3++;
        }
        Matrix matrix = this.f12740e;
        matrix.reset();
        float f = this.f4619i;
        matrix.setScale(f, f);
        path.transform(matrix);
        C0733pp c0733pp = (C0733pp) this.f12736a;
        boolean zM8855b = c0733pp.m8855b(this.f4624n);
        PathMeasure pathMeasure = this.f12739d;
        if (zM8855b) {
            pathMeasure.setPath(path, false);
            float f2 = this.f4621k;
            path.rewind();
            float length = pathMeasure.getLength();
            float f3 = 2.0f;
            int iMax = Math.max(3, (int) ((length / (this.f4624n ? c0733pp.f14956j : c0733pp.f14957k)) / 2.0f)) * 2;
            this.f4620j = length / iMax;
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < iMax; i4++) {
                tc0 tc0Var = new tc0();
                float f4 = i4;
                pathMeasure.getPosTan(this.f4620j * f4, tc0Var.f12331a, tc0Var.f12332b);
                tc0 tc0Var2 = new tc0();
                float f5 = this.f4620j;
                pathMeasure.getPosTan((f5 / 2.0f) + (f4 * f5), tc0Var2.f12331a, tc0Var2.f12332b);
                arrayList.add(tc0Var);
                tc0Var2.m7488a(f2 * 2.0f);
                arrayList.add(tc0Var2);
            }
            arrayList.add((tc0) arrayList.get(0));
            tc0 tc0Var3 = (tc0) arrayList.get(0);
            float[] fArr = tc0Var3.f12331a;
            char c = 1;
            path.moveTo(fArr[0], fArr[1]);
            int i5 = 1;
            while (i5 < arrayList.size()) {
                tc0 tc0Var4 = (tc0) arrayList.get(i5);
                float f6 = (this.f4620j / f3) * 0.48f;
                float[] fArr2 = tc0Var3.f12331a;
                float[] fArr3 = tc0Var3.f12332b;
                float[] fArr4 = new float[i];
                float[] fArr5 = new float[i];
                System.arraycopy(fArr2, i2, fArr4, i2, i);
                System.arraycopy(fArr3, i2, fArr5, i2, i);
                new Matrix();
                float[] fArr6 = tc0Var4.f12331a;
                float[] fArr7 = tc0Var4.f12332b;
                float[] fArr8 = new float[i];
                float[] fArr9 = new float[i];
                System.arraycopy(fArr6, i2, fArr8, i2, i);
                System.arraycopy(fArr7, i2, fArr9, i2, i);
                new Matrix();
                char c2 = c;
                float fAtan2 = (float) Math.atan2(fArr5[c], fArr5[i2]);
                double d = fArr4[i2];
                double d2 = f6;
                int i6 = i2;
                double d3 = fAtan2;
                fArr4[i6] = (float) ((Math.cos(d3) * d2) + d);
                fArr4[c2] = (float) ((Math.sin(d3) * d2) + ((double) fArr4[c2]));
                double d4 = -f6;
                double dAtan2 = (float) Math.atan2(fArr9[c2], fArr9[i6]);
                fArr8[i6] = (float) ((Math.cos(dAtan2) * d4) + ((double) fArr8[i6]));
                float fSin = (float) ((Math.sin(dAtan2) * d4) + ((double) fArr8[c2]));
                fArr8[c2] = fSin;
                float f7 = fArr4[i6];
                float f8 = fArr4[c2];
                float f9 = fArr8[i6];
                float[] fArr10 = tc0Var4.f12331a;
                path.cubicTo(f7, f8, f9, fSin, fArr10[i6], fArr10[c2]);
                i5++;
                tc0Var3 = tc0Var4;
                c = c2;
                i2 = i6;
                pathMeasure = pathMeasure;
                i = 2;
                f3 = 2.0f;
            }
        }
        pathMeasure.setPath(path, i2);
    }

    /* JADX INFO: renamed from: i */
    public final void m3445i(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float f5;
        Canvas canvas2;
        float f6 = f2 >= f ? f2 - f : (f2 + 1.0f) - f;
        float f7 = f % 1.0f;
        if (f7 < 0.0f) {
            f7 += 1.0f;
        }
        if (this.f4625o < 1.0f) {
            float f8 = f7 + f6;
            if (f8 > 1.0f) {
                m3445i(canvas, paint, f7, 1.0f, i, i2, 0, f3, f4, z);
                m3445i(canvas, paint, 1.0f, f8, i, 0, i3, f3, f4, z);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f4617g / this.f4619i);
        float f9 = f6 - 0.99f;
        if (f9 >= 0.0f) {
            float f10 = ((f9 * degrees) / 180.0f) / 0.01f;
            f6 += f10;
            if (!z) {
                f7 -= f10 / 2.0f;
            }
        }
        float fM6242h = AbstractC0694on.m6242h(1.0f - this.f4625o, 1.0f, f7);
        float fM6242h2 = AbstractC0694on.m6242h(0.0f, this.f4625o, f6);
        float degrees2 = (float) Math.toDegrees(i2 / this.f4619i);
        float degrees3 = ((fM6242h2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i3 / this.f4619i));
        float f11 = (fM6242h * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        C0733pp c0733pp = (C0733pp) this.f12736a;
        boolean z2 = c0733pp.m8855b(this.f4624n) && z && f3 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.f4616f);
        float f12 = this.f4617g * 2.0f;
        float f13 = degrees * 2.0f;
        PathMeasure pathMeasure = this.f12739d;
        if (degrees3 < f13) {
            float f14 = degrees3 / f13;
            float f15 = (degrees * f14) + f11;
            tc0 tc0Var = new tc0();
            if (z2) {
                float length = (pathMeasure.getLength() * (f15 / 360.0f)) / 2.0f;
                float f16 = this.f4618h * f3;
                float f17 = this.f4619i;
                if (f17 != this.f4623m || f16 != this.f4621k) {
                    this.f4621k = f16;
                    this.f4623m = f17;
                    mo3444g();
                }
                pathMeasure.getPosTan(length, tc0Var.f12331a, tc0Var.f12332b);
            } else {
                tc0Var.m7490c(f15 + 90.0f);
                tc0Var.m7488a(-this.f4619i);
            }
            paint.setStyle(Paint.Style.FILL);
            m3446j(canvas, paint, tc0Var, f12, this.f4616f, f14);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(c0733pp.mo1376c() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f18 = f11 + degrees;
        float f19 = degrees3 - f13;
        Pair pair = this.f4627q;
        ((tc0) pair.first).m7489b();
        ((tc0) pair.second).m7489b();
        if (z2) {
            float f20 = f18 / 360.0f;
            float f21 = f19 / 360.0f;
            float f22 = this.f4618h * f3;
            int i4 = this.f4624n ? c0733pp.f14956j : c0733pp.f14957k;
            float f23 = this.f4619i;
            if (f23 != this.f4623m || f22 != this.f4621k || i4 != this.f4622l) {
                this.f4621k = f22;
                this.f4622l = i4;
                this.f4623m = f23;
                mo3444g();
            }
            Path path = this.f12738c;
            path.rewind();
            float fM2535b = e20.m2535b(f21, 0.0f, 1.0f);
            if (c0733pp.m8855b(this.f4624n)) {
                float f24 = f4 / ((float) ((((double) this.f4619i) * 6.283185307179586d) / ((double) this.f4620j)));
                f20 += f24;
                f5 = 0.0f - (f24 * 360.0f);
            } else {
                f5 = 0.0f;
            }
            float f25 = f20 % 1.0f;
            float length2 = (pathMeasure.getLength() * f25) / 2.0f;
            float length3 = (pathMeasure.getLength() * (f25 + fM2535b)) / 2.0f;
            pathMeasure.getSegment(length2, length3, path, true);
            tc0 tc0Var2 = (tc0) pair.first;
            tc0Var2.m7489b();
            pathMeasure.getPosTan(length2, tc0Var2.f12331a, tc0Var2.f12332b);
            tc0 tc0Var3 = (tc0) pair.second;
            tc0Var3.m7489b();
            pathMeasure.getPosTan(length3, tc0Var3.f12331a, tc0Var3.f12332b);
            Matrix matrix = this.f12740e;
            matrix.reset();
            matrix.setRotate(f5);
            tc0Var2.m7490c(f5);
            tc0Var3.m7490c(f5);
            path.transform(matrix);
            canvas2 = canvas;
            canvas2.drawPath(path, paint);
        } else {
            ((tc0) pair.first).m7490c(f18 + 90.0f);
            ((tc0) pair.first).m7488a(-this.f4619i);
            ((tc0) pair.second).m7490c(f18 + f19 + 90.0f);
            ((tc0) pair.second).m7488a(-this.f4619i);
            float f26 = this.f4619i;
            float f27 = -f26;
            RectF rectF = this.f4626p;
            rectF.set(f27, f27, f26, f26);
            canvas.drawArc(rectF, f18, f19, false, paint);
            canvas2 = canvas;
        }
        if (c0733pp.mo1376c() || this.f4617g <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        m3446j(canvas2, paint, (tc0) pair.first, f12, this.f4616f, 1.0f);
        m3446j(canvas, paint, (tc0) pair.second, f12, this.f4616f, 1.0f);
    }

    /* JADX INFO: renamed from: j */
    public final void m3446j(Canvas canvas, Paint paint, tc0 tc0Var, float f, float f2, float f3) {
        float fMin = Math.min(f2, this.f4616f);
        float f4 = f / 2.0f;
        float fMin2 = Math.min(f4, (this.f4617g * fMin) / this.f4616f);
        RectF rectF = new RectF((-f) / 2.0f, (-fMin) / 2.0f, f4, fMin / 2.0f);
        canvas.save();
        float[] fArr = tc0Var.f12331a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(uc0.m7682h(tc0Var.f12332b));
        canvas.scale(f3, f3);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    /* JADX INFO: renamed from: k */
    public final int m3447k() {
        AbstractC1059yg abstractC1059yg = this.f12736a;
        return (((C0733pp) abstractC1059yg).f10430s * 2) + ((C0733pp) abstractC1059yg).f10429r;
    }

    @Override // p000.uc0
    /* JADX INFO: renamed from: b */
    public final void mo3439b(Canvas canvas, Paint paint, int i, int i2) {
    }
}
