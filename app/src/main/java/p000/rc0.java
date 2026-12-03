package p000;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class rc0 extends Drawable implements Animatable {

    /* JADX INFO: renamed from: s */
    public static final C0282dn f11447s = new C0282dn(9, Float.class, "growFraction");

    /* JADX INFO: renamed from: a */
    public final Context f11448a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1059yg f11449b;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f11451d;

    /* JADX INFO: renamed from: e */
    public ObjectAnimator f11452e;

    /* JADX INFO: renamed from: m */
    public ArrayList f11454m;

    /* JADX INFO: renamed from: n */
    public boolean f11455n;

    /* JADX INFO: renamed from: o */
    public float f11456o;

    /* JADX INFO: renamed from: q */
    public int f11458q;

    /* JADX INFO: renamed from: f */
    public final float f11453f = -1.0f;

    /* JADX INFO: renamed from: p */
    public final Paint f11457p = new Paint();

    /* JADX INFO: renamed from: r */
    public final Rect f11459r = new Rect();

    /* JADX INFO: renamed from: c */
    public C0338f6 f11450c = new C0338f6();

    public rc0(Context context, AbstractC1059yg abstractC1059yg) {
        this.f11448a = context;
        this.f11449b = abstractC1059yg;
        setAlpha(255);
    }

    /* JADX INFO: renamed from: b */
    public final float m6945b() {
        AbstractC1059yg abstractC1059yg = this.f11449b;
        if (abstractC1059yg.f14953g == 0 && abstractC1059yg.f14954h == 0) {
            return 1.0f;
        }
        return this.f11456o;
    }

    /* JADX INFO: renamed from: c */
    public final float m6946c() {
        float f = this.f11453f;
        if (f > 0.0f) {
            return f;
        }
        boolean z = this instanceof p70;
        AbstractC1059yg abstractC1059yg = this.f11449b;
        if (abstractC1059yg.m8855b(z) && abstractC1059yg.f14959m != 0) {
            C0338f6 c0338f6 = this.f11450c;
            ContentResolver contentResolver = this.f11448a.getContentResolver();
            c0338f6.getClass();
            float f2 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
            if (f2 > 0.0f) {
                int i = (int) ((((z ? abstractC1059yg.f14956j : abstractC1059yg.f14957k) * 1000.0f) / abstractC1059yg.f14959m) * f2);
                float fUptimeMillis = (SystemClock.uptimeMillis() % ((long) i)) / i;
                return fUptimeMillis < 0.0f ? (fUptimeMillis % 1.0f) + 1.0f : fUptimeMillis;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6947d(boolean z, boolean z2, boolean z3) {
        C0338f6 c0338f6 = this.f11450c;
        ContentResolver contentResolver = this.f11448a.getContentResolver();
        c0338f6.getClass();
        return mo91e(z, z2, z3 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo91e(boolean z, boolean z2, boolean z3) {
        ObjectAnimator objectAnimator = this.f11451d;
        int i = 0;
        C0282dn c0282dn = f11447s;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c0282dn, 0.0f, 1.0f);
            this.f11451d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f11451d.setInterpolator(AbstractC0301e6.f3343b);
            ObjectAnimator objectAnimator2 = this.f11451d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                pt1.m6581o("Cannot set showAnimator while the current showAnimator is running.");
                return false;
            }
            this.f11451d = objectAnimator2;
            objectAnimator2.addListener(new qc0(this, i));
        }
        int i2 = 1;
        if (this.f11452e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, c0282dn, 1.0f, 0.0f);
            this.f11452e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f11452e.setInterpolator(AbstractC0301e6.f3343b);
            ObjectAnimator objectAnimator3 = this.f11452e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                pt1.m6581o("Cannot set hideAnimator while the current hideAnimator is running.");
                return false;
            }
            this.f11452e = objectAnimator3;
            objectAnimator3.addListener(new qc0(this, i2));
        }
        if (isVisible() || z) {
            ObjectAnimator objectAnimator4 = z ? this.f11451d : this.f11452e;
            ObjectAnimator objectAnimator5 = z ? this.f11452e : this.f11451d;
            if (!z3) {
                if (objectAnimator5.isRunning()) {
                    boolean z4 = this.f11455n;
                    this.f11455n = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f11455n = z4;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z5 = this.f11455n;
                    this.f11455n = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f11455n = z5;
                }
                return super.setVisible(z, false);
            }
            if (!objectAnimator4.isRunning()) {
                boolean z6 = !z || super.setVisible(z, false);
                AbstractC1059yg abstractC1059yg = this.f11449b;
                if (!z ? abstractC1059yg.f14954h != 0 : abstractC1059yg.f14953g != 0) {
                    boolean z7 = this.f11455n;
                    this.f11455n = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f11455n = z7;
                    return z6;
                }
                if (z2 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z6;
                }
                objectAnimator4.resume();
                return z6;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m6948f(C0985wg c0985wg) {
        ArrayList arrayList = this.f11454m;
        if (arrayList == null || !arrayList.contains(c0985wg)) {
            return;
        }
        this.f11454m.remove(c0985wg);
        if (this.f11454m.isEmpty()) {
            this.f11454m = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11458q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.f11451d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return true;
        }
        ObjectAnimator objectAnimator2 = this.f11452e;
        return objectAnimator2 != null && objectAnimator2.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f11458q = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11457p.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return m6947d(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        mo91e(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        mo91e(false, true, false);
    }
}
