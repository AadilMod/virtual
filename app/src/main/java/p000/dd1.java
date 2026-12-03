package p000;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class dd1 {

    /* JADX INFO: renamed from: a */
    public int f2932a = -1;

    /* JADX INFO: renamed from: b */
    public RecyclerView f2933b;

    /* JADX INFO: renamed from: c */
    public b52 f2934c;

    /* JADX INFO: renamed from: d */
    public boolean f2935d;

    /* JADX INFO: renamed from: e */
    public boolean f2936e;

    /* JADX INFO: renamed from: f */
    public View f2937f;

    /* JADX INFO: renamed from: g */
    public final l52 f2938g;

    /* JADX INFO: renamed from: h */
    public boolean f2939h;

    /* JADX INFO: renamed from: i */
    public final LinearInterpolator f2940i;

    /* JADX INFO: renamed from: j */
    public final DecelerateInterpolator f2941j;

    /* JADX INFO: renamed from: k */
    public PointF f2942k;

    /* JADX INFO: renamed from: l */
    public final DisplayMetrics f2943l;

    /* JADX INFO: renamed from: m */
    public boolean f2944m;

    /* JADX INFO: renamed from: n */
    public float f2945n;

    /* JADX INFO: renamed from: o */
    public int f2946o;

    /* JADX INFO: renamed from: p */
    public int f2947p;

    public dd1(Context context) {
        l52 l52Var = new l52();
        l52Var.f7083d = -1;
        l52Var.f7085f = false;
        l52Var.f7086g = 0;
        l52Var.f7080a = 0;
        l52Var.f7081b = 0;
        l52Var.f7082c = Integer.MIN_VALUE;
        l52Var.f7084e = null;
        this.f2938g = l52Var;
        this.f2940i = new LinearInterpolator();
        this.f2941j = new DecelerateInterpolator();
        this.f2944m = false;
        this.f2946o = 0;
        this.f2947p = 0;
        this.f2943l = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: a */
    public static int m2222a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            pt1.m6581o("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int mo2223b(View view, int i) {
        b52 b52Var = this.f2934c;
        if (b52Var == null || !b52Var.mo476d()) {
            return 0;
        }
        c52 c52Var = (c52) view.getLayoutParams();
        return m2222a((view.getLeft() - ((c52) view.getLayoutParams()).f1573b.left) - ((ViewGroup.MarginLayoutParams) c52Var).leftMargin, view.getRight() + ((c52) view.getLayoutParams()).f1573b.right + ((ViewGroup.MarginLayoutParams) c52Var).rightMargin, b52Var.m941E(), b52Var.f1167n - b52Var.m942F(), i);
    }

    /* JADX INFO: renamed from: c */
    public int mo2224c(View view, int i) {
        b52 b52Var = this.f2934c;
        if (b52Var == null || !b52Var.mo478e()) {
            return 0;
        }
        c52 c52Var = (c52) view.getLayoutParams();
        return m2222a((view.getTop() - ((c52) view.getLayoutParams()).f1573b.top) - ((ViewGroup.MarginLayoutParams) c52Var).topMargin, view.getBottom() + ((c52) view.getLayoutParams()).f1573b.bottom + ((ViewGroup.MarginLayoutParams) c52Var).bottomMargin, b52Var.m943G(), b52Var.f1168o - b52Var.m940D(), i);
    }

    /* JADX INFO: renamed from: d */
    public float mo2225d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: e */
    public int mo2226e(int i) {
        float fAbs = Math.abs(i);
        if (!this.f2944m) {
            this.f2945n = mo2225d(this.f2943l);
            this.f2944m = true;
        }
        return (int) Math.ceil(fAbs * this.f2945n);
    }

    /* JADX INFO: renamed from: f */
    public PointF mo2227f(int i) {
        Object obj = this.f2934c;
        if (obj instanceof m52) {
            return ((m52) obj).mo472a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + m52.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX INFO: renamed from: g */
    public final void m2228g(int i, int i2) {
        PointF pointFMo2227f;
        RecyclerView recyclerView = this.f2933b;
        if (this.f2932a == -1 || recyclerView == null) {
            m2230i();
        }
        if (this.f2935d && this.f2937f == null && this.f2934c != null && (pointFMo2227f = mo2227f(this.f2932a)) != null) {
            float f = pointFMo2227f.x;
            if (f != 0.0f || pointFMo2227f.y != 0.0f) {
                recyclerView.m518X((int) Math.signum(f), (int) Math.signum(pointFMo2227f.y), null);
            }
        }
        this.f2935d = false;
        View view = this.f2937f;
        l52 l52Var = this.f2938g;
        if (view != null) {
            this.f2933b.getClass();
            q52 q52VarM491G = RecyclerView.m491G(view);
            if ((q52VarM491G != null ? q52VarM491G.m6641c() : -1) == this.f2932a) {
                View view2 = this.f2937f;
                n52 n52Var = recyclerView.f774m0;
                mo2229h(view2, l52Var);
                l52Var.m4963a(recyclerView);
                m2230i();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f2937f = null;
            }
        }
        if (this.f2936e) {
            n52 n52Var2 = recyclerView.f774m0;
            if (this.f2933b.f785s.m960v() == 0) {
                m2230i();
            } else {
                int i3 = this.f2946o;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.f2946o = i4;
                int i5 = this.f2947p;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.f2947p = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointFMo2227f2 = mo2227f(this.f2932a);
                    if (pointFMo2227f2 != null) {
                        float f2 = pointFMo2227f2.x;
                        if (f2 == 0.0f && pointFMo2227f2.y == 0.0f) {
                            l52Var.f7083d = this.f2932a;
                            m2230i();
                        } else {
                            float f3 = pointFMo2227f2.y;
                            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                            float f4 = pointFMo2227f2.x / fSqrt;
                            pointFMo2227f2.x = f4;
                            float f5 = pointFMo2227f2.y / fSqrt;
                            pointFMo2227f2.y = f5;
                            this.f2942k = pointFMo2227f2;
                            this.f2946o = (int) (f4 * 10000.0f);
                            this.f2947p = (int) (f5 * 10000.0f);
                            int iMo2226e = mo2226e(10000);
                            int i7 = (int) (this.f2946o * 1.2f);
                            int i8 = (int) (this.f2947p * 1.2f);
                            l52Var.f7080a = i7;
                            l52Var.f7081b = i8;
                            l52Var.f7082c = (int) (iMo2226e * 1.2f);
                            l52Var.f7084e = this.f2940i;
                            l52Var.f7085f = true;
                        }
                    } else {
                        l52Var.f7083d = this.f2932a;
                        m2230i();
                    }
                }
            }
            boolean z = l52Var.f7083d >= 0;
            l52Var.m4963a(recyclerView);
            if (z && this.f2936e) {
                this.f2935d = true;
                recyclerView.f770j0.m6417a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX INFO: renamed from: h */
    public void mo2229h(View view, l52 l52Var) {
        int i;
        PointF pointF = this.f2942k;
        int i2 = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f == 0.0f) {
                i = 0;
            } else {
                i = f > 0.0f ? 1 : -1;
            }
        } else {
            i = 0;
        }
        int iMo2223b = mo2223b(view, i);
        PointF pointF2 = this.f2942k;
        if (pointF2 != null) {
            float f2 = pointF2.y;
            if (f2 != 0.0f) {
                i2 = f2 > 0.0f ? 1 : -1;
            }
        }
        int iMo2224c = mo2224c(view, i2);
        int iCeil = (int) Math.ceil(((double) mo2226e((int) Math.sqrt((iMo2224c * iMo2224c) + (iMo2223b * iMo2223b)))) / 0.3356d);
        if (iCeil > 0) {
            l52Var.f7080a = -iMo2223b;
            l52Var.f7081b = -iMo2224c;
            l52Var.f7082c = iCeil;
            l52Var.f7084e = this.f2941j;
            l52Var.f7085f = true;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2230i() {
        if (this.f2936e) {
            this.f2936e = false;
            this.f2947p = 0;
            this.f2946o = 0;
            this.f2942k = null;
            this.f2933b.f774m0.f8220a = -1;
            this.f2937f = null;
            this.f2932a = -1;
            this.f2935d = false;
            b52 b52Var = this.f2934c;
            if (b52Var.f1158e == this) {
                b52Var.f1158e = null;
            }
            this.f2934c = null;
            this.f2933b = null;
        }
    }
}
