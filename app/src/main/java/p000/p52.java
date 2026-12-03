package p000;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p52 implements Runnable {

    /* JADX INFO: renamed from: a */
    public int f10155a;

    /* JADX INFO: renamed from: b */
    public int f10156b;

    /* JADX INFO: renamed from: c */
    public OverScroller f10157c;

    /* JADX INFO: renamed from: d */
    public Interpolator f10158d;

    /* JADX INFO: renamed from: e */
    public boolean f10159e;

    /* JADX INFO: renamed from: f */
    public boolean f10160f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ RecyclerView f10161m;

    public p52(RecyclerView recyclerView) {
        this.f10161m = recyclerView;
        r42 r42Var = RecyclerView.f726H0;
        this.f10158d = r42Var;
        this.f10159e = false;
        this.f10160f = false;
        this.f10157c = new OverScroller(recyclerView.getContext(), r42Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m6417a() {
        if (this.f10159e) {
            this.f10160f = true;
            return;
        }
        RecyclerView recyclerView = this.f10161m;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = fz2.f4305a;
        recyclerView.postOnAnimation(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m6418b(int i, int i2, int i3, Interpolator interpolator) {
        RecyclerView recyclerView = this.f10161m;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.f726H0;
        }
        if (this.f10158d != interpolator) {
            this.f10158d = interpolator;
            this.f10157c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f10156b = 0;
        this.f10155a = 0;
        recyclerView.setScrollState(2);
        this.f10157c.startScroll(0, 0, i, i2, i4);
        m6417a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = this.f10161m;
        int[] iArr = recyclerView.f798y0;
        if (recyclerView.f785s == null) {
            recyclerView.removeCallbacks(this);
            this.f10157c.abortAnimation();
            return;
        }
        this.f10160f = false;
        this.f10159e = true;
        recyclerView.m529k();
        OverScroller overScroller = this.f10157c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.f10155a;
            int i7 = currY - this.f10156b;
            this.f10155a = currX;
            this.f10156b = currY;
            int[] iArr2 = recyclerView.f798y0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.m535q(i6, i7, 1, iArr2, null)) {
                i = i6 - iArr[0];
                i2 = i7 - iArr[1];
            } else {
                i = i6;
                i2 = i7;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m528j(i, i2);
            }
            if (recyclerView.f783r != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.m518X(i, i2, iArr);
                i3 = iArr[0];
                i4 = iArr[1];
                i -= i3;
                i2 -= i4;
                dd1 dd1Var = recyclerView.f785s.f1158e;
                if (dd1Var != null && !dd1Var.f2935d && dd1Var.f2936e) {
                    int iM5546b = recyclerView.f774m0.m5546b();
                    if (iM5546b == 0) {
                        dd1Var.m2230i();
                    } else if (dd1Var.f2932a >= iM5546b) {
                        dd1Var.f2932a = iM5546b - 1;
                        dd1Var.m2228g(i3, i4);
                    } else {
                        dd1Var.m2228g(i3, i4);
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.f789u.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f798y0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.m536r(i3, i4, i, i2, null, 1, iArr3);
            int i8 = i - iArr[0];
            int i9 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.m537s(i3, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i8 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i9 != 0));
            dd1 dd1Var2 = recyclerView.f785s.f1158e;
            if ((dd1Var2 == null || !dd1Var2.f2935d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i8 < 0) {
                        i5 = -currVelocity;
                    } else {
                        i5 = i8 > 0 ? currVelocity : 0;
                    }
                    if (i9 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i9 <= 0) {
                        currVelocity = 0;
                    }
                    if (i5 < 0) {
                        recyclerView.m539u();
                        if (recyclerView.f745N.isFinished()) {
                            recyclerView.f745N.onAbsorb(-i5);
                        }
                    } else if (i5 > 0) {
                        recyclerView.m540v();
                        if (recyclerView.f747P.isFinished()) {
                            recyclerView.f747P.onAbsorb(i5);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.m541w();
                        if (recyclerView.f746O.isFinished()) {
                            recyclerView.f746O.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.m538t();
                        if (recyclerView.f748Q.isFinished()) {
                            recyclerView.f748Q.onAbsorb(currVelocity);
                        }
                    }
                    if (i5 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = fz2.f4305a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                C0250cs c0250cs = recyclerView.f772l0;
                int[] iArr4 = (int[]) c0250cs.f2552e;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                c0250cs.f2551d = 0;
            } else {
                m6417a();
                dw0 dw0Var = recyclerView.f771k0;
                if (dw0Var != null) {
                    dw0Var.m2406a(recyclerView, i3, i4);
                }
            }
        }
        dd1 dd1Var3 = recyclerView.f785s.f1158e;
        if (dd1Var3 != null && dd1Var3.f2935d) {
            dd1Var3.m2228g(0, 0);
        }
        this.f10159e = false;
        if (!this.f10160f) {
            recyclerView.setScrollState(0);
            recyclerView.m523c0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = fz2.f4305a;
            recyclerView.postOnAnimation(this);
        }
    }
}
