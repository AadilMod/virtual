package p000;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class iz2 {

    /* JADX INFO: renamed from: w */
    public static final r42 f5879w = new r42(1);

    /* JADX INFO: renamed from: a */
    public int f5880a;

    /* JADX INFO: renamed from: b */
    public final int f5881b;

    /* JADX INFO: renamed from: d */
    public float[] f5883d;

    /* JADX INFO: renamed from: e */
    public float[] f5884e;

    /* JADX INFO: renamed from: f */
    public float[] f5885f;

    /* JADX INFO: renamed from: g */
    public float[] f5886g;

    /* JADX INFO: renamed from: h */
    public int[] f5887h;

    /* JADX INFO: renamed from: i */
    public int[] f5888i;

    /* JADX INFO: renamed from: j */
    public int[] f5889j;

    /* JADX INFO: renamed from: k */
    public int f5890k;

    /* JADX INFO: renamed from: l */
    public VelocityTracker f5891l;

    /* JADX INFO: renamed from: m */
    public final float f5892m;

    /* JADX INFO: renamed from: n */
    public final float f5893n;

    /* JADX INFO: renamed from: o */
    public final int f5894o;

    /* JADX INFO: renamed from: p */
    public final OverScroller f5895p;

    /* JADX INFO: renamed from: q */
    public final ay0 f5896q;

    /* JADX INFO: renamed from: r */
    public View f5897r;

    /* JADX INFO: renamed from: s */
    public boolean f5898s;

    /* JADX INFO: renamed from: t */
    public final CoordinatorLayout f5899t;

    /* JADX INFO: renamed from: u */
    public r42 f5900u;

    /* JADX INFO: renamed from: c */
    public int f5882c = -1;

    /* JADX INFO: renamed from: v */
    public final pm2 f5901v = new pm2(this, 3);

    public iz2(Context context, CoordinatorLayout coordinatorLayout, ay0 ay0Var) {
        if (ay0Var == null) {
            C0933v1.m7865l("Callback may not be null");
            throw null;
        }
        this.f5899t = coordinatorLayout;
        this.f5896q = ay0Var;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5894o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f5881b = viewConfiguration.getScaledTouchSlop();
        this.f5892m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f5893n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5900u = f5879w;
        this.f5895p = new OverScroller(context, new hz2(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m4300a() {
        this.f5882c = -1;
        float[] fArr = this.f5883d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f5884e, 0.0f);
            Arrays.fill(this.f5885f, 0.0f);
            Arrays.fill(this.f5886g, 0.0f);
            Arrays.fill(this.f5887h, 0);
            Arrays.fill(this.f5888i, 0);
            Arrays.fill(this.f5889j, 0);
            this.f5890k = 0;
        }
        VelocityTracker velocityTracker = this.f5891l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5891l = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4301b(View view, int i) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.f5899t;
        if (parent != coordinatorLayout) {
            pt1.m6579m(coordinatorLayout, ")", "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            return;
        }
        this.f5897r = view;
        this.f5882c = i;
        this.f5896q.mo760C(view, i);
        m4312m(1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0040 A[RETURN] */
    /* JADX INFO: renamed from: c */
    public final boolean m4302c(View view, float f, float f2) {
        if (view != null) {
            ay0 ay0Var = this.f5896q;
            boolean z = ay0Var.mo778o(view) > 0;
            boolean z2 = ay0Var.mo779p() > 0;
            int i = this.f5881b;
            if (z && z2) {
                if ((f2 * f2) + (f * f) > i * i) {
                    return true;
                }
            } else if (!z ? !(!z2 || Math.abs(f2) <= i) : Math.abs(f) > i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m4303d(int i) {
        float[] fArr = this.f5883d;
        if (fArr != null) {
            int i2 = this.f5890k;
            int i3 = 1 << i;
            if ((i2 & i3) != 0) {
                fArr[i] = 0.0f;
                this.f5884e[i] = 0.0f;
                this.f5885f[i] = 0.0f;
                this.f5886g[i] = 0.0f;
                this.f5887h[i] = 0;
                this.f5888i[i] = 0;
                this.f5889j[i] = 0;
                this.f5890k = (~i3) & i2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m4304e(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f5899t.getWidth();
        float f = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.47123894f)) * f) + f;
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4305f() {
        if (this.f5880a == 2) {
            OverScroller overScroller = this.f5895p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f5897r.getLeft();
            int top = currY - this.f5897r.getTop();
            if (left != 0) {
                View view = this.f5897r;
                WeakHashMap weakHashMap = fz2.f4305a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f5897r;
                WeakHashMap weakHashMap2 = fz2.f4305a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f5896q.mo762E(this.f5897r, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f5899t.post(this.f5901v);
            }
        }
        return this.f5880a == 2;
    }

    /* JADX INFO: renamed from: g */
    public final View m4306g(int i, int i2) {
        CoordinatorLayout coordinatorLayout = this.f5899t;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f5896q.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4307h(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.f5897r.getLeft();
        int top = this.f5897r.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        OverScroller overScroller = this.f5895p;
        if (i5 == 0 && i6 == 0) {
            overScroller.abortAnimation();
            m4312m(0);
            return false;
        }
        View view = this.f5897r;
        int i7 = (int) this.f5893n;
        int i8 = (int) this.f5892m;
        int iAbs = Math.abs(i3);
        if (iAbs < i7) {
            i3 = 0;
        } else if (iAbs > i8) {
            i3 = i3 > 0 ? i8 : -i8;
        }
        int iAbs2 = Math.abs(i4);
        if (iAbs2 < i7) {
            i4 = 0;
        } else if (iAbs2 > i8) {
            i4 = i4 > 0 ? i8 : -i8;
        }
        int iAbs3 = Math.abs(i5);
        int iAbs4 = Math.abs(i6);
        int iAbs5 = Math.abs(i3);
        int iAbs6 = Math.abs(i4);
        int i9 = iAbs5 + iAbs6;
        int i10 = iAbs3 + iAbs4;
        if (i3 != 0) {
            f = iAbs5;
            f2 = i9;
        } else {
            f = iAbs3;
            f2 = i10;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = iAbs6;
            f4 = i9;
        } else {
            f3 = iAbs4;
            f4 = i10;
        }
        float f6 = f3 / f4;
        ay0 ay0Var = this.f5896q;
        int iM4304e = (int) ((m4304e(i6, i4, ay0Var.mo779p()) * f6) + (m4304e(i5, i3, ay0Var.mo778o(view)) * f5));
        this.f5900u = f5879w;
        overScroller.startScroll(left, top, i5, i6, iM4304e);
        m4312m(2);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m4308i(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m4300a();
        }
        if (this.f5891l == null) {
            this.f5891l = VelocityTracker.obtain();
        }
        this.f5891l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM4306g = m4306g((int) x, (int) y);
            m4310k(x, y, pointerId);
            m4315p(viewM4306g, pointerId);
            int i3 = this.f5887h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f5880a == 1) {
                m4309j();
            }
            m4300a();
            return;
        }
        ay0 ay0Var = this.f5896q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f5880a == 1) {
                    this.f5898s = true;
                    ay0Var.mo763F(this.f5897r, 0.0f, 0.0f);
                    this.f5898s = false;
                    if (this.f5880a == 1) {
                        m4312m(0);
                    }
                }
                m4300a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                m4310k(x2, y2, pointerId2);
                if (this.f5880a == 0) {
                    m4315p(m4306g((int) x2, (int) y2), pointerId2);
                    int i4 = this.f5887h[pointerId2];
                    return;
                }
                int i5 = (int) x2;
                int i6 = (int) y2;
                View view = this.f5897r;
                if (view != null && i5 >= view.getLeft() && i5 < view.getRight() && i6 >= view.getTop() && i6 < view.getBottom()) {
                    m4315p(this.f5897r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f5880a == 1 && pointerId3 == this.f5882c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i2 >= pointerCount) {
                        i = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i2);
                    if (pointerId4 != this.f5882c) {
                        View viewM4306g2 = m4306g((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                        View view2 = this.f5897r;
                        if (viewM4306g2 == view2 && m4315p(view2, pointerId4)) {
                            i = this.f5882c;
                            break;
                        }
                    }
                    i2++;
                }
                if (i == -1) {
                    m4309j();
                }
            }
            m4303d(pointerId3);
            return;
        }
        if (this.f5880a == 1) {
            int i7 = this.f5882c;
            if ((this.f5890k & (1 << i7)) == 0 || (iFindPointerIndex = motionEvent.findPointerIndex(i7)) == -1) {
                return;
            }
            float x3 = motionEvent.getX(iFindPointerIndex);
            float y3 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.f5885f;
            int i8 = this.f5882c;
            int i9 = (int) (x3 - fArr[i8]);
            int i10 = (int) (y3 - this.f5886g[i8]);
            int left = this.f5897r.getLeft() + i9;
            int top = this.f5897r.getTop() + i10;
            int left2 = this.f5897r.getLeft();
            int top2 = this.f5897r.getTop();
            if (i9 != 0) {
                left = ay0Var.mo775d(this.f5897r, left);
                WeakHashMap weakHashMap = fz2.f4305a;
                this.f5897r.offsetLeftAndRight(left - left2);
            }
            if (i10 != 0) {
                top = ay0Var.mo776e(this.f5897r, top);
                WeakHashMap weakHashMap2 = fz2.f4305a;
                this.f5897r.offsetTopAndBottom(top - top2);
            }
            if (i9 != 0 || i10 != 0) {
                ay0Var.mo762E(this.f5897r, left, top);
            }
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i2 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i2);
                if ((this.f5890k & (1 << pointerId5)) != 0) {
                    float x4 = motionEvent.getX(i2);
                    float y4 = motionEvent.getY(i2);
                    float f = x4 - this.f5883d[pointerId5];
                    float f2 = y4 - this.f5884e[pointerId5];
                    Math.abs(f);
                    Math.abs(f2);
                    int i11 = this.f5887h[pointerId5];
                    Math.abs(f2);
                    Math.abs(f);
                    int i12 = this.f5887h[pointerId5];
                    Math.abs(f);
                    Math.abs(f2);
                    int i13 = this.f5887h[pointerId5];
                    Math.abs(f2);
                    Math.abs(f);
                    int i14 = this.f5887h[pointerId5];
                    if (this.f5880a != 1) {
                        View viewM4306g3 = m4306g((int) x4, (int) y4);
                        if (m4302c(viewM4306g3, f, f2) && m4315p(viewM4306g3, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
        }
        m4311l(motionEvent);
    }

    /* JADX INFO: renamed from: j */
    public final void m4309j() {
        VelocityTracker velocityTracker = this.f5891l;
        float f = this.f5892m;
        velocityTracker.computeCurrentVelocity(1000, f);
        float xVelocity = this.f5891l.getXVelocity(this.f5882c);
        float fAbs = Math.abs(xVelocity);
        float f2 = this.f5893n;
        if (fAbs < f2) {
            xVelocity = 0.0f;
        } else if (fAbs > f) {
            xVelocity = xVelocity > 0.0f ? f : -f;
        }
        float yVelocity = this.f5891l.getYVelocity(this.f5882c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f2) {
            f = 0.0f;
        } else if (fAbs2 <= f) {
            f = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f = -f;
        }
        this.f5898s = true;
        this.f5896q.mo763F(this.f5897r, xVelocity, f);
        this.f5898s = false;
        if (this.f5880a == 1) {
            m4312m(0);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4310k(float f, float f2, int i) {
        float[] fArr = this.f5883d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f5884e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f5885f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f5886g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f5887h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5888i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5889j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5883d = fArr2;
            this.f5884e = fArr3;
            this.f5885f = fArr4;
            this.f5886g = fArr5;
            this.f5887h = iArr;
            this.f5888i = iArr2;
            this.f5889j = iArr3;
        }
        float[] fArr9 = this.f5883d;
        this.f5885f[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.f5884e;
        this.f5886g[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.f5887h;
        int i3 = (int) f;
        int i4 = (int) f2;
        CoordinatorLayout coordinatorLayout = this.f5899t;
        int left = coordinatorLayout.getLeft();
        int i5 = this.f5894o;
        int i6 = i3 < left + i5 ? 1 : 0;
        if (i4 < coordinatorLayout.getTop() + i5) {
            i6 |= 4;
        }
        if (i3 > coordinatorLayout.getRight() - i5) {
            i6 |= 2;
        }
        if (i4 > coordinatorLayout.getBottom() - i5) {
            i6 |= 8;
        }
        iArr7[i] = i6;
        this.f5890k |= 1 << i;
    }

    /* JADX INFO: renamed from: l */
    public final void m4311l(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if ((this.f5890k & (1 << pointerId)) != 0) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5885f[pointerId] = x;
                this.f5886g[pointerId] = y;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4312m(int i) {
        this.f5899t.removeCallbacks(this.f5901v);
        if (this.f5880a != i) {
            this.f5880a = i;
            this.f5896q.mo761D(i);
            if (this.f5880a == 0) {
                this.f5897r = null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4313n(int i, int i2) {
        if (this.f5898s) {
            return m4307h(i, i2, (int) this.f5891l.getXVelocity(this.f5882c), (int) this.f5891l.getYVelocity(this.f5882c));
        }
        C0933v1.m7860g("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX INFO: renamed from: o */
    public final boolean m4314o(MotionEvent motionEvent) {
        View viewM4306g;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m4300a();
        }
        if (this.f5891l == null) {
            this.f5891l = VelocityTracker.obtain();
        }
        this.f5891l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m4310k(x, y, pointerId);
            View viewM4306g2 = m4306g((int) x, (int) y);
            if (viewM4306g2 == this.f5897r && this.f5880a == 2) {
                m4315p(viewM4306g2, pointerId);
            }
            int i = this.f5887h[pointerId];
        } else if (actionMasked == 1) {
            m4300a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m4300a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                m4310k(x2, y2, pointerId2);
                int i2 = this.f5880a;
                if (i2 == 0) {
                    int i3 = this.f5887h[pointerId2];
                } else if (i2 == 2 && (viewM4306g = m4306g((int) x2, (int) y2)) == this.f5897r) {
                    m4315p(viewM4306g, pointerId2);
                }
            } else if (actionMasked == 6) {
                m4303d(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f5883d != null && this.f5884e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i4 = 0; i4 < pointerCount; i4++) {
                int pointerId3 = motionEvent.getPointerId(i4);
                if ((this.f5890k & (1 << pointerId3)) != 0) {
                    float x3 = motionEvent.getX(i4);
                    float y3 = motionEvent.getY(i4);
                    float f = x3 - this.f5883d[pointerId3];
                    float f2 = y3 - this.f5884e[pointerId3];
                    View viewM4306g3 = m4306g((int) x3, (int) y3);
                    boolean zM4302c = m4302c(viewM4306g3, f, f2);
                    if (!zM4302c) {
                        Math.abs(f);
                        Math.abs(f2);
                        int i5 = this.f5887h[pointerId3];
                        Math.abs(f2);
                        Math.abs(f);
                        int i6 = this.f5887h[pointerId3];
                        Math.abs(f);
                        Math.abs(f2);
                        int i7 = this.f5887h[pointerId3];
                        Math.abs(f2);
                        Math.abs(f);
                        int i8 = this.f5887h[pointerId3];
                        if (this.f5880a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM4306g3.getLeft();
                        ay0 ay0Var = this.f5896q;
                        int iMo775d = ay0Var.mo775d(viewM4306g3, ((int) f) + left);
                        int top = viewM4306g3.getTop();
                        int iMo776e = ay0Var.mo776e(viewM4306g3, ((int) f2) + top);
                        int iMo778o = ay0Var.mo778o(viewM4306g3);
                        int iMo779p = ay0Var.mo779p();
                        if ((iMo778o == 0 || (iMo778o > 0 && iMo775d == left)) && (iMo779p == 0 || (iMo779p > 0 && iMo776e == top))) {
                            break;
                        }
                        Math.abs(f);
                        Math.abs(f2);
                        int i9 = this.f5887h[pointerId3];
                        Math.abs(f2);
                        Math.abs(f);
                        int i10 = this.f5887h[pointerId3];
                        Math.abs(f);
                        Math.abs(f2);
                        int i11 = this.f5887h[pointerId3];
                        Math.abs(f2);
                        Math.abs(f);
                        int i12 = this.f5887h[pointerId3];
                        if (this.f5880a != 1 || (zM4302c && m4315p(viewM4306g3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m4311l(motionEvent);
        }
        return this.f5880a == 1;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4315p(View view, int i) {
        if (view == this.f5897r && this.f5882c == i) {
            return true;
        }
        if (view == null || !this.f5896q.mo774T(view, i)) {
            return false;
        }
        this.f5882c = i;
        m4301b(view, i);
        return true;
    }
}
