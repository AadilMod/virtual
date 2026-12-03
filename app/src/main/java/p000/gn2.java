package p000;

import android.R;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class gn2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final int f4595a;

    /* JADX INFO: renamed from: b */
    public final int f4596b;

    /* JADX INFO: renamed from: c */
    public final int f4597c;

    /* JADX INFO: renamed from: d */
    public final long f4598d;

    /* JADX INFO: renamed from: e */
    public final View f4599e;

    /* JADX INFO: renamed from: f */
    public final C0777qv f4600f;

    /* JADX INFO: renamed from: m */
    public int f4601m = 1;

    /* JADX INFO: renamed from: n */
    public float f4602n;

    /* JADX INFO: renamed from: o */
    public float f4603o;

    /* JADX INFO: renamed from: p */
    public boolean f4604p;

    /* JADX INFO: renamed from: q */
    public int f4605q;

    /* JADX INFO: renamed from: r */
    public VelocityTracker f4606r;

    /* JADX INFO: renamed from: s */
    public float f4607s;

    public gn2(View view, C0777qv c0777qv) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f4595a = viewConfiguration.getScaledTouchSlop();
        this.f4596b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f4597c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4598d = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f4599e = view;
        this.f4600f = c0777qv;
    }

    /* JADX INFO: renamed from: a */
    public final void m3433a(float f, float f2, C0056b3 c0056b3) {
        float fMo2744b = mo2744b();
        float f3 = f - fMo2744b;
        float alpha = this.f4599e.getAlpha();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.f4598d);
        valueAnimatorOfFloat.addUpdateListener(new en2(this, fMo2744b, f3, alpha, f2 - alpha));
        if (c0056b3 != null) {
            valueAnimatorOfFloat.addListener(c0056b3);
        }
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: b */
    public float mo2744b() {
        return this.f4599e.getTranslationX();
    }

    /* JADX INFO: renamed from: c */
    public void mo2745c(float f) {
        this.f4599e.setTranslationX(f);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        motionEvent.offsetLocation(this.f4607s, 0.0f);
        int i = this.f4601m;
        View view2 = this.f4599e;
        if (i < 2) {
            this.f4601m = view2.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f4602n = motionEvent.getRawX();
            this.f4603o = motionEvent.getRawY();
            this.f4600f.getClass();
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f4606r = velocityTrackerObtain;
            velocityTrackerObtain.addMovement(motionEvent);
            return false;
        }
        int i2 = 8;
        boolean z2 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f4606r;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f4602n;
                    float rawY = motionEvent.getRawY() - this.f4603o;
                    float fAbs = Math.abs(rawX);
                    int i3 = this.f4595a;
                    if (fAbs > i3 && Math.abs(rawY) < Math.abs(rawX) / 2.0f) {
                        this.f4604p = true;
                        if (rawX <= 0.0f) {
                            i3 = -i3;
                        }
                        this.f4605q = i3;
                        view2.getParent().requestDisallowInterceptTouchEvent(true);
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        view2.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.f4604p) {
                        this.f4607s = rawX;
                        mo2745c(rawX - this.f4605q);
                        view2.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX) * 2.0f) / this.f4601m))));
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f4606r != null) {
                m3433a(0.0f, 1.0f, null);
                this.f4606r.recycle();
                this.f4606r = null;
                this.f4607s = 0.0f;
                this.f4602n = 0.0f;
                this.f4603o = 0.0f;
                this.f4604p = false;
                return false;
            }
        } else if (this.f4606r != null) {
            float rawX2 = motionEvent.getRawX() - this.f4602n;
            this.f4606r.addMovement(motionEvent);
            this.f4606r.computeCurrentVelocity(1000);
            float xVelocity = this.f4606r.getXVelocity();
            float fAbs2 = Math.abs(xVelocity);
            float fAbs3 = Math.abs(this.f4606r.getYVelocity());
            if (Math.abs(rawX2) > this.f4601m / 2 && this.f4604p) {
                z = rawX2 > 0.0f;
            } else if (this.f4596b > fAbs2 || fAbs2 > this.f4597c || fAbs3 >= fAbs2 || fAbs3 >= fAbs2 || !this.f4604p) {
                z = false;
                z2 = false;
            } else {
                z2 = ((xVelocity > 0.0f ? 1 : (xVelocity == 0.0f ? 0 : -1)) < 0) == ((rawX2 > 0.0f ? 1 : (rawX2 == 0.0f ? 0 : -1)) < 0);
                z = this.f4606r.getXVelocity() > 0.0f;
            }
            if (z2) {
                int i4 = this.f4601m;
                m3433a(z ? i4 : -i4, 0.0f, new C0056b3(this, i2));
            } else if (this.f4604p) {
                m3433a(0.0f, 1.0f, null);
            }
            VelocityTracker velocityTracker2 = this.f4606r;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.f4606r = null;
            this.f4607s = 0.0f;
            this.f4602n = 0.0f;
            this.f4603o = 0.0f;
            this.f4604p = false;
            return false;
        }
        return false;
    }
}
