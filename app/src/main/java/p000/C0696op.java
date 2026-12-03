package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: op */
/* JADX INFO: loaded from: classes.dex */
public final class C0696op extends Drawable implements Animatable {

    /* JADX INFO: renamed from: m */
    public static final LinearInterpolator f9892m = new LinearInterpolator();

    /* JADX INFO: renamed from: n */
    public static final jj0 f9893n = new jj0(1);

    /* JADX INFO: renamed from: o */
    public static final int[] f9894o = {-16777216};

    /* JADX INFO: renamed from: a */
    public final C0651np f9895a;

    /* JADX INFO: renamed from: b */
    public float f9896b;

    /* JADX INFO: renamed from: c */
    public final Resources f9897c;

    /* JADX INFO: renamed from: d */
    public final ValueAnimator f9898d;

    /* JADX INFO: renamed from: e */
    public float f9899e;

    /* JADX INFO: renamed from: f */
    public boolean f9900f;

    public C0696op(Context context) {
        context.getClass();
        this.f9897c = context.getResources();
        C0651np c0651np = new C0651np();
        this.f9895a = c0651np;
        c0651np.f8618i = f9894o;
        c0651np.m5665a(0);
        c0651np.f8617h = 2.5f;
        c0651np.f8611b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C0577lp(0, this, c0651np));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f9892m);
        valueAnimatorOfFloat.addListener(new C0614mp(0, this, c0651np));
        this.f9898d = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    public static void m6280d(float f, C0651np c0651np) {
        if (f <= 0.75f) {
            c0651np.f8630u = c0651np.f8618i[c0651np.f8619j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = c0651np.f8618i;
        int i = c0651np.f8619j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        int i4 = (i2 >> 24) & 255;
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        c0651np.f8630u = ((i4 + ((int) ((((i3 >> 24) & 255) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & 255) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & 255) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & 255) - i7))));
    }

    /* JADX INFO: renamed from: a */
    public final void m6281a(float f, C0651np c0651np, boolean z) {
        float interpolation;
        if (this.f9900f) {
            m6280d(f, c0651np);
            float fFloor = (float) (Math.floor(c0651np.f8622m / 0.8f) + 1.0d);
            float f2 = c0651np.f8620k;
            float f3 = c0651np.f8621l;
            c0651np.f8614e = (((f3 - 0.01f) - f2) * f) + f2;
            c0651np.f8615f = f3;
            float f4 = c0651np.f8622m;
            c0651np.f8616g = ((fFloor - f4) * f) + f4;
            return;
        }
        if (f != 1.0f || z) {
            float f5 = c0651np.f8622m;
            float interpolation2 = c0651np.f8620k;
            jj0 jj0Var = f9893n;
            if (f < 0.5f) {
                interpolation = (jj0Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f6 = interpolation2 + 0.79f;
                interpolation2 = f6 - (((1.0f - jj0Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.f9899e) * 216.0f;
            c0651np.f8614e = interpolation2;
            c0651np.f8615f = interpolation;
            c0651np.f8616g = f7;
            this.f9896b = f8;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6282b(float f, float f2, float f3, float f4) {
        float f5 = this.f9897c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        C0651np c0651np = this.f9895a;
        c0651np.f8617h = f6;
        c0651np.f8611b.setStrokeWidth(f6);
        c0651np.f8626q = f * f5;
        c0651np.m5665a(0);
        c0651np.f8627r = (int) (f3 * f5);
        c0651np.f8628s = (int) (f4 * f5);
    }

    /* JADX INFO: renamed from: c */
    public final void m6283c(int i) {
        if (i == 0) {
            m6282b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m6282b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f9896b, bounds.exactCenterX(), bounds.exactCenterY());
        C0651np c0651np = this.f9895a;
        Paint paint = c0651np.f8611b;
        RectF rectF = c0651np.f8610a;
        float f = c0651np.f8626q;
        float fMin = (c0651np.f8617h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((c0651np.f8627r * c0651np.f8625p) / 2.0f, c0651np.f8617h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = c0651np.f8614e;
        float f3 = c0651np.f8616g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c0651np.f8615f + f3) * 360.0f) - f4;
        paint.setColor(c0651np.f8630u);
        paint.setAlpha(c0651np.f8629t);
        float f6 = c0651np.f8617h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, c0651np.f8613d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = c0651np.f8612c;
        if (c0651np.f8623n) {
            Path path = c0651np.f8624o;
            if (path == null) {
                Path path2 = new Path();
                c0651np.f8624o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (c0651np.f8627r * c0651np.f8625p) / 2.0f;
            c0651np.f8624o.moveTo(0.0f, 0.0f);
            c0651np.f8624o.lineTo(c0651np.f8627r * c0651np.f8625p, 0.0f);
            Path path3 = c0651np.f8624o;
            float f9 = c0651np.f8627r;
            float f10 = c0651np.f8625p;
            path3.lineTo((f9 * f10) / 2.0f, c0651np.f8628s * f10);
            c0651np.f8624o.offset((rectF.centerX() + fMin2) - f8, (c0651np.f8617h / 2.0f) + rectF.centerY());
            c0651np.f8624o.close();
            paint2.setColor(c0651np.f8630u);
            paint2.setAlpha(c0651np.f8629t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(c0651np.f8624o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f9895a.f8629t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f9898d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f9895a.f8629t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9895a.f8611b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.f9898d;
        valueAnimator.cancel();
        C0651np c0651np = this.f9895a;
        float f = c0651np.f8614e;
        c0651np.f8620k = f;
        float f2 = c0651np.f8615f;
        c0651np.f8621l = f2;
        c0651np.f8622m = c0651np.f8616g;
        if (f2 != f) {
            this.f9900f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        c0651np.m5665a(0);
        c0651np.f8620k = 0.0f;
        c0651np.f8621l = 0.0f;
        c0651np.f8622m = 0.0f;
        c0651np.f8614e = 0.0f;
        c0651np.f8615f = 0.0f;
        c0651np.f8616g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f9898d.cancel();
        this.f9896b = 0.0f;
        C0651np c0651np = this.f9895a;
        if (c0651np.f8623n) {
            c0651np.f8623n = false;
        }
        c0651np.m5665a(0);
        c0651np.f8620k = 0.0f;
        c0651np.f8621l = 0.0f;
        c0651np.f8622m = 0.0f;
        c0651np.f8614e = 0.0f;
        c0651np.f8615f = 0.0f;
        c0651np.f8616g = 0.0f;
        invalidateSelf();
    }
}
