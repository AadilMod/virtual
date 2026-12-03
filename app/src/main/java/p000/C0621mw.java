package p000;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: mw */
/* JADX INFO: loaded from: classes.dex */
public final class C0621mw {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f8062a;

    /* JADX INFO: renamed from: b */
    public int f8063b;

    /* JADX INFO: renamed from: c */
    public int f8064c;

    /* JADX INFO: renamed from: d */
    public int f8065d;

    /* JADX INFO: renamed from: e */
    public int f8066e;

    /* JADX INFO: renamed from: f */
    public int f8067f;

    /* JADX INFO: renamed from: g */
    public int f8068g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ConstraintLayout f8069h;

    public C0621mw(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f8069h = constraintLayout;
        this.f8062a = constraintLayout2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5473a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m5474b(C0964vw c0964vw, C0643nh c0643nh) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int iMax2;
        boolean z;
        int baseline;
        int i;
        C0438hw c0438hw = c0964vw.f13571J;
        C0438hw c0438hw2 = c0964vw.f13569H;
        if (c0964vw.f13599f0 == 8) {
            c0643nh.f8471e = 0;
            c0643nh.f8472f = 0;
            c0643nh.f8473g = 0;
            return;
        }
        if (c0964vw.f13580S == null) {
            return;
        }
        pg2 pg2Var = ConstraintLayout.f593v;
        int i2 = c0643nh.f8467a;
        int i3 = c0643nh.f8468b;
        int i4 = c0643nh.f8469c;
        int i5 = c0643nh.f8470d;
        int i6 = this.f8063b + this.f8064c;
        int i7 = this.f8065d;
        View view = c0964vw.f13597e0;
        int iM5079t = li2.m5079t(i2);
        if (iM5079t == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (iM5079t == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f8067f, i7, -2);
        } else if (iM5079t == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f8067f, i7, -2);
            boolean z2 = c0964vw.f13620r == 1;
            int i8 = c0643nh.f8476j;
            if (i8 == 1 || i8 == 2) {
                boolean z3 = view.getMeasuredHeight() == c0964vw.m8070i();
                if (c0643nh.f8476j == 2 || !z2 || ((z2 && z3) || c0964vw.mo3382y())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c0964vw.m8074o(), 1073741824);
                }
            }
        } else if (iM5079t != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i9 = this.f8067f;
            int i10 = c0438hw2 != null ? c0438hw2.f5257g : 0;
            if (c0438hw != null) {
                i10 += c0438hw.f5257g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i7 + i10, -1);
        }
        int iM5079t2 = li2.m5079t(i3);
        if (iM5079t2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        } else if (iM5079t2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f8068g, i6, -2);
        } else if (iM5079t2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f8068g, i6, -2);
            boolean z4 = c0964vw.f13621s == 1;
            int i11 = c0643nh.f8476j;
            if (i11 == 1 || i11 == 2) {
                boolean z5 = view.getMeasuredWidth() == c0964vw.m8074o();
                if (c0643nh.f8476j == 2 || !z4 || ((z4 && z5) || c0964vw.mo3383z())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c0964vw.m8070i(), 1073741824);
                }
            }
        } else if (iM5079t2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i12 = this.f8068g;
            int i13 = c0438hw2 != null ? c0964vw.f13570I.f5257g : 0;
            if (c0438hw != null) {
                i13 += c0964vw.f13572K.f5257g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i6 + i13, -1);
        }
        C1001ww c1001ww = (C1001ww) c0964vw.f13580S;
        ConstraintLayout constraintLayout = this.f8069h;
        if (c1001ww != null && iw2.m4261k(constraintLayout.f602o, 256) && view.getMeasuredWidth() == c0964vw.m8074o() && view.getMeasuredWidth() < c1001ww.m8074o() && view.getMeasuredHeight() == c0964vw.m8070i() && view.getMeasuredHeight() < c1001ww.m8070i() && view.getBaseline() == c0964vw.f13587Z && !c0964vw.m8083x() && m5473a(c0964vw.f13567F, iMakeMeasureSpec, c0964vw.m8074o()) && m5473a(c0964vw.f13568G, iMakeMeasureSpec2, c0964vw.m8070i())) {
            c0643nh.f8471e = c0964vw.m8074o();
            c0643nh.f8472f = c0964vw.m8070i();
            c0643nh.f8473g = c0964vw.f13587Z;
            return;
        }
        boolean z6 = i2 == 3;
        boolean z7 = i3 == 3;
        boolean z8 = i3 == 4 || i3 == 1;
        boolean z9 = i2 == 4 || i2 == 1;
        boolean z10 = z6 && c0964vw.f13583V > 0.0f;
        boolean z11 = z7 && c0964vw.f13583V > 0.0f;
        if (view == null) {
            return;
        }
        C0584lw c0584lw = (C0584lw) view.getLayoutParams();
        int i14 = c0643nh.f8476j;
        if (i14 != 1 && i14 != 2 && z6 && c0964vw.f13620r == 0 && z7 && c0964vw.f13621s == 0) {
            i = -1;
            z = false;
            baseline = 0;
            iMax2 = 0;
            iMax = 0;
        } else {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            c0964vw.f13567F = iMakeMeasureSpec;
            c0964vw.f13568G = iMakeMeasureSpec2;
            c0964vw.f13600g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i15 = c0964vw.f13623u;
            iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
            int i16 = c0964vw.f13624v;
            if (i16 > 0) {
                iMax = Math.min(i16, iMax);
            }
            int i17 = c0964vw.f13626x;
            iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = iMakeMeasureSpec2;
            int i19 = c0964vw.f13627y;
            if (i19 > 0) {
                iMax2 = Math.min(i19, iMax2);
            }
            if (!iw2.m4261k(constraintLayout.f602o, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMax2 * c0964vw.f13583V) + 0.5f);
                } else if (z11 && z9) {
                    iMax2 = (int) ((iMax / c0964vw.f13583V) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                baseline = baseline2;
                i = -1;
                z = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i18;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                c0964vw.f13567F = iMakeMeasureSpec;
                c0964vw.f13568G = iMakeMeasureSpec3;
                z = false;
                c0964vw.f13600g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMax2 = measuredHeight2;
                i = -1;
            }
        }
        boolean z12 = baseline != i ? true : z;
        c0643nh.f8475i = (iMax == c0643nh.f8469c && iMax2 == c0643nh.f8470d) ? z : true;
        boolean z13 = c0584lw.f7509c0 ? true : z12;
        if (z13 && baseline != -1 && c0964vw.f13587Z != baseline) {
            c0643nh.f8475i = true;
        }
        c0643nh.f8471e = iMax;
        c0643nh.f8472f = iMax2;
        c0643nh.f8474h = z13;
        c0643nh.f8473g = baseline;
    }
}
