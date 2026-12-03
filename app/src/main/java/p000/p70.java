package p000;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class p70 extends rc0 {

    /* JADX INFO: renamed from: D */
    public static final o70 f10196D = new o70();

    /* JADX INFO: renamed from: A */
    public TimeInterpolator f10197A;

    /* JADX INFO: renamed from: B */
    public TimeInterpolator f10198B;

    /* JADX INFO: renamed from: C */
    public TimeInterpolator f10199C;

    /* JADX INFO: renamed from: t */
    public final uc0 f10200t;

    /* JADX INFO: renamed from: u */
    public final wi2 f10201u;

    /* JADX INFO: renamed from: v */
    public final sc0 f10202v;

    /* JADX INFO: renamed from: w */
    public float f10203w;

    /* JADX INFO: renamed from: x */
    public boolean f10204x;

    /* JADX INFO: renamed from: y */
    public final ValueAnimator f10205y;

    /* JADX INFO: renamed from: z */
    public ValueAnimator f10206z;

    public p70(Context context, final AbstractC1059yg abstractC1059yg, uc0 uc0Var) {
        super(context, abstractC1059yg);
        this.f10204x = false;
        this.f10200t = uc0Var;
        sc0 sc0Var = new sc0();
        this.f10202v = sc0Var;
        sc0Var.f11905h = true;
        wi2 wi2Var = new wi2(this, f10196D);
        this.f10201u = wi2Var;
        xi2 xi2Var = new xi2();
        xi2Var.m8560a(1.0f);
        xi2Var.m8561b(50.0f);
        wi2Var.f13924k = xi2Var;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f10205y = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n70
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AbstractC1059yg abstractC1059yg2 = abstractC1059yg;
                if (!abstractC1059yg2.m8855b(true) || abstractC1059yg2.f14959m == 0) {
                    return;
                }
                p70 p70Var = this.f8262a;
                if (p70Var.isVisible()) {
                    p70Var.invalidateSelf();
                }
            }
        });
        if (abstractC1059yg.m8855b(true) && abstractC1059yg.f14959m != 0) {
            valueAnimator.start();
        }
        if (this.f11456o != 1.0f) {
            this.f11456o = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f11459r)) {
            canvas.save();
            Rect bounds = getBounds();
            float fM6945b = m6945b();
            ObjectAnimator objectAnimator = this.f11451d;
            boolean z = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f11452e;
            boolean z2 = objectAnimator2 != null && objectAnimator2.isRunning();
            uc0 uc0Var = this.f10200t;
            uc0Var.f12736a.mo1377d();
            uc0Var.mo3438a(canvas, bounds, fM6945b, z, z2);
            float fM6946c = m6946c();
            sc0 sc0Var = this.f10202v;
            sc0Var.f11903f = fM6946c;
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.f11457p;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            AbstractC1059yg abstractC1059yg = this.f11449b;
            sc0Var.f11900c = abstractC1059yg.f14951e[0];
            int iM2535b = abstractC1059yg.f14955i;
            uc0 uc0Var2 = this.f10200t;
            if (iM2535b > 0) {
                if (!(uc0Var2 instanceof sc1)) {
                    iM2535b = (int) ((e20.m2535b(sc0Var.f11899b, 0.0f, 0.01f) * iM2535b) / 0.01f);
                }
                this.f10200t.mo3441d(canvas, paint, sc0Var.f11899b, 1.0f, abstractC1059yg.f14952f, this.f11458q, iM2535b);
            } else {
                uc0Var2.mo3441d(canvas, paint, 0.0f, 1.0f, abstractC1059yg.f14952f, this.f11458q, 0);
            }
            int i = this.f11458q;
            uc0 uc0Var3 = this.f10200t;
            uc0Var3.mo3440c(canvas, paint, sc0Var, i);
            uc0Var3.mo3439b(canvas, paint, abstractC1059yg.f14951e[0], this.f11458q);
            canvas.restore();
        }
    }

    @Override // p000.rc0
    /* JADX INFO: renamed from: e */
    public final boolean mo91e(boolean z, boolean z2, boolean z3) {
        boolean zMo91e = super.mo91e(z, z2, z3);
        C0338f6 c0338f6 = this.f11450c;
        ContentResolver contentResolver = this.f11448a.getContentResolver();
        c0338f6.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.f10204x = true;
            return zMo91e;
        }
        this.f10204x = false;
        this.f10201u.f13924k.m8561b(50.0f / f);
        return zMo91e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f10200t.mo3442e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f10200t.mo3443f();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f10201u.m8275d();
        this.f10202v.f11899b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        float f = i;
        AbstractC1059yg abstractC1059yg = this.f11449b;
        float f2 = (f < abstractC1059yg.f14961o * 10000.0f || f > abstractC1059yg.f14962p * 10000.0f) ? 0.0f : 1.0f;
        boolean z = this.f10204x;
        sc0 sc0Var = this.f10202v;
        wi2 wi2Var = this.f10201u;
        if (z) {
            wi2Var.m8275d();
            sc0Var.f11899b = f / 10000.0f;
            invalidateSelf();
            sc0Var.f11902e = f2;
            invalidateSelf();
            return true;
        }
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0) {
            if (this.f10200t instanceof sc1) {
                float f3 = 10000.0f / iWidth;
                if (f3 <= 0.0f) {
                    wi2Var.getClass();
                    pt1.m6581o("Minimum visible change must be positive.");
                    return false;
                }
                wi2Var.f13921h = f3;
            } else {
                float fMin = (float) (10000.0d / (((double) Math.min(iHeight, iWidth)) * 3.141592653589793d));
                if (fMin <= 0.0f) {
                    wi2Var.getClass();
                    pt1.m6581o("Minimum visible change must be positive.");
                    return false;
                }
                wi2Var.f13921h = fMin;
            }
        }
        wi2Var.f13915b = sc0Var.f11899b * 10000.0f;
        wi2Var.f13916c = true;
        wi2Var.m8273a(f);
        return true;
    }
}
