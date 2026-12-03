package p000;

import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: xg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1022xg extends ProgressBar {

    /* JADX INFO: renamed from: a */
    public final AbstractC1059yg f14379a;

    /* JADX INFO: renamed from: b */
    public int f14380b;

    /* JADX INFO: renamed from: c */
    public final boolean f14381c;

    /* JADX INFO: renamed from: d */
    public final int f14382d;

    /* JADX INFO: renamed from: e */
    public long f14383e;

    /* JADX INFO: renamed from: f */
    public C0338f6 f14384f;

    /* JADX INFO: renamed from: m */
    public boolean f14385m;

    /* JADX INFO: renamed from: n */
    public int f14386n;

    /* JADX INFO: renamed from: o */
    public boolean f14387o;

    /* JADX INFO: renamed from: p */
    public final C0911ug f14388p;

    /* JADX INFO: renamed from: q */
    public final RunnableC0948vg f14389q;

    /* JADX INFO: renamed from: r */
    public final RunnableC0948vg f14390r;

    /* JADX INFO: renamed from: s */
    public final C0985wg f14391s;

    /* JADX INFO: renamed from: t */
    public final C0985wg f14392t;

    public AbstractC1022xg(Context context, AttributeSet attributeSet, int i, int i2) {
        super(gf2.m3343J(context, attributeSet, i, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i);
        this.f14383e = -1L;
        this.f14385m = false;
        this.f14386n = 4;
        this.f14388p = new C0911ug(this);
        this.f14389q = new RunnableC0948vg(this, 0);
        this.f14390r = new RunnableC0948vg(this, 1);
        this.f14391s = new C0985wg(this, 0);
        this.f14392t = new C0985wg(this, 1);
        Context context2 = getContext();
        this.f14379a = mo1605a(context2, attributeSet);
        dy0.m2451b(context2, attributeSet, i, i2);
        int[] iArr = j32.f5962b;
        dy0.m2452c(context2, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, i2);
        typedArrayObtainStyledAttributes.getInt(7, -1);
        this.f14382d = Math.min(typedArrayObtainStyledAttributes.getInt(5, -1), 1000);
        typedArrayObtainStyledAttributes.recycle();
        this.f14384f = new C0338f6();
        this.f14381c = true;
    }

    private uc0 getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f59t;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f10200t;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC1059yg mo1605a(Context context, AttributeSet attributeSet);

    /* JADX INFO: renamed from: b */
    public final void m8552b() {
        if (getProgressDrawable() == null || getIndeterminateDrawable() == null) {
            return;
        }
        getIndeterminateDrawable().f60u.mo4185m(this.f14391s);
    }

    /* JADX INFO: renamed from: c */
    public void mo1606c(int i) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.f14380b = i;
            this.f14385m = true;
            if (getIndeterminateDrawable().isVisible()) {
                C0338f6 c0338f6 = this.f14384f;
                ContentResolver contentResolver = getContext().getContentResolver();
                c0338f6.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().f60u.mo4186n();
                    return;
                }
            }
            this.f14391s.m8258a(getIndeterminateDrawable());
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8553d() {
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f14379a.f14954h;
    }

    @Override // android.widget.ProgressBar
    public a51 getIndeterminateDrawable() {
        return (a51) super.getIndeterminateDrawable();
    }

    public int[] getIndicatorColor() {
        return this.f14379a.f14951e;
    }

    public int getIndicatorTrackGapSize() {
        return this.f14379a.f14955i;
    }

    @Override // android.widget.ProgressBar
    public p70 getProgressDrawable() {
        return (p70) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f14379a.f14953g;
    }

    public int getTrackColor() {
        return this.f14379a.f14952f;
    }

    public int getTrackCornerRadius() {
        return this.f14379a.f14948b;
    }

    public float getTrackCornerRadiusFraction() {
        return this.f14379a.f14949c;
    }

    public int getTrackThickness() {
        return this.f14379a.f14947a;
    }

    public int getWaveAmplitude() {
        return this.f14379a.f14958l;
    }

    public int getWaveSpeed() {
        return this.f14379a.f14959m;
    }

    public int getWavelengthDeterminate() {
        return this.f14379a.f14956j;
    }

    public int getWavelengthIndeterminate() {
        return this.f14379a.f14957k;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m8552b();
        p70 progressDrawable = getProgressDrawable();
        C0985wg c0985wg = this.f14392t;
        if (progressDrawable != null) {
            p70 progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f11454m == null) {
                progressDrawable2.f11454m = new ArrayList();
            }
            if (!progressDrawable2.f11454m.contains(c0985wg)) {
                progressDrawable2.f11454m.add(c0985wg);
            }
        }
        if (getIndeterminateDrawable() != null) {
            a51 indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f11454m == null) {
                indeterminateDrawable.f11454m = new ArrayList();
            }
            if (!indeterminateDrawable.f11454m.contains(c0985wg)) {
                indeterminateDrawable.f11454m.add(c0985wg);
            }
        }
        if (m8553d()) {
            if (this.f14382d > 0) {
                this.f14383e = SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f14390r);
        removeCallbacks(this.f14389q);
        ((rc0) getCurrentDrawable()).m6947d(false, false, false);
        a51 indeterminateDrawable = getIndeterminateDrawable();
        C0985wg c0985wg = this.f14392t;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().m6948f(c0985wg);
            getIndeterminateDrawable().f60u.mo4188q();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m6948f(c0985wg);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        getCurrentDrawingDelegate().mo3444g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        try {
            uc0 currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.mo3443f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i) : currentDrawingDelegate.mo3443f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo3442e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : currentDrawingDelegate.mo3442e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        if (this.f14381c) {
            ((rc0) getCurrentDrawable()).m6947d(m8553d(), false, z);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.f14381c) {
            ((rc0) getCurrentDrawable()).m6947d(m8553d(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(C0338f6 c0338f6) {
        this.f14384f = c0338f6;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f11450c = c0338f6;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f11450c = c0338f6;
        }
    }

    public void setHideAfterMaxProgress(boolean z) {
        if (getProgressDrawable() == null) {
            return;
        }
        C0911ug c0911ug = this.f14388p;
        if (z) {
            ArrayList arrayList = getProgressDrawable().f10201u.f13922i;
            if (arrayList.contains(c0911ug)) {
                return;
            }
            arrayList.add(c0911ug);
            return;
        }
        ArrayList arrayList2 = getProgressDrawable().f10201u.f13922i;
        int iIndexOf = arrayList2.indexOf(c0911ug);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f14379a.f14954h = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            rc0 rc0Var = (rc0) getCurrentDrawable();
            if (rc0Var != null) {
                rc0Var.m6947d(false, false, false);
            }
            super.setIndeterminate(z);
            rc0 rc0Var2 = (rc0) getCurrentDrawable();
            if (rc0Var2 != null) {
                rc0Var2.m6947d(m8553d(), false, false);
            }
            if ((rc0Var2 instanceof a51) && m8553d()) {
                ((a51) rc0Var2).f60u.mo4187p();
            }
            this.f14385m = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setIndeterminateAnimatorDurationScale(float f) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14960n != f) {
            abstractC1059yg.f14960n = f;
            getIndeterminateDrawable().f60u.mo4184j();
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof a51) {
            ((rc0) drawable).m6947d(false, false, false);
            super.setIndeterminateDrawable(drawable);
        } else if (this.f14387o) {
            pt1.m6581o("Cannot set framework drawable as indeterminate drawable.");
        } else {
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{ye3.m8842j(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f14379a.f14951e = iArr;
        getIndeterminateDrawable().f60u.mo4184j();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14955i != i) {
            abstractC1059yg.f14955i = i;
            abstractC1059yg.mo1377d();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        mo1606c(i);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable instanceof p70) {
            p70 p70Var = (p70) drawable;
            p70Var.m6947d(false, false, false);
            super.setProgressDrawable(p70Var);
            p70Var.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
            return;
        }
        if (this.f14387o) {
            pt1.m6581o("Cannot set framework drawable as progress drawable.");
        } else {
            super.setProgressDrawable(drawable);
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f14379a.f14953g = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14952f != i) {
            abstractC1059yg.f14952f = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14948b != i) {
            abstractC1059yg.f14948b = Math.min(i, abstractC1059yg.f14947a / 2);
            abstractC1059yg.f14950d = false;
            invalidate();
        }
    }

    public void setTrackCornerRadiusFraction(float f) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14949c != f) {
            abstractC1059yg.f14949c = Math.min(f, 0.5f);
            abstractC1059yg.f14950d = true;
            invalidate();
        }
    }

    public void setTrackThickness(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14947a != i) {
            abstractC1059yg.f14947a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.f14386n = i;
        } else {
            pt1.m6581o("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
    }

    public void setWaveAmplitude(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14958l != i) {
            abstractC1059yg.f14958l = Math.abs(i);
            requestLayout();
        }
    }

    public void setWaveAmplitudeRampProgressMax(float f) {
        p70 progressDrawable = getProgressDrawable();
        progressDrawable.f11449b.f14962p = f;
        progressDrawable.invalidateSelf();
        invalidate();
    }

    public void setWaveAmplitudeRampProgressMin(float f) {
        p70 progressDrawable = getProgressDrawable();
        progressDrawable.f11449b.f14961o = f;
        progressDrawable.invalidateSelf();
        invalidate();
    }

    public void setWaveSpeed(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        abstractC1059yg.f14959m = i;
        p70 progressDrawable = getProgressDrawable();
        boolean z = abstractC1059yg.f14959m != 0;
        ValueAnimator valueAnimator = progressDrawable.f10205y;
        if (z && !valueAnimator.isRunning()) {
            valueAnimator.start();
        } else {
            if (z || !valueAnimator.isRunning()) {
                return;
            }
            valueAnimator.cancel();
        }
    }

    public void setWavelength(int i) {
        setWavelengthDeterminate(i);
        setWavelengthIndeterminate(i);
    }

    public void setWavelengthDeterminate(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14956j != i) {
            abstractC1059yg.f14956j = Math.abs(i);
            if (isIndeterminate()) {
                return;
            }
            requestLayout();
        }
    }

    public void setWavelengthIndeterminate(int i) {
        AbstractC1059yg abstractC1059yg = this.f14379a;
        if (abstractC1059yg.f14957k != i) {
            abstractC1059yg.f14957k = Math.abs(i);
            if (isIndeterminate()) {
                requestLayout();
            }
        }
    }
}
