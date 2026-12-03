package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b52 {

    /* JADX INFO: renamed from: a */
    public o51 f1154a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f1155b;

    /* JADX INFO: renamed from: c */
    public final ev1 f1156c;

    /* JADX INFO: renamed from: d */
    public final ev1 f1157d;

    /* JADX INFO: renamed from: e */
    public dd1 f1158e;

    /* JADX INFO: renamed from: f */
    public boolean f1159f;

    /* JADX INFO: renamed from: g */
    public boolean f1160g;

    /* JADX INFO: renamed from: h */
    public final boolean f1161h;

    /* JADX INFO: renamed from: i */
    public final boolean f1162i;

    /* JADX INFO: renamed from: j */
    public int f1163j;

    /* JADX INFO: renamed from: k */
    public boolean f1164k;

    /* JADX INFO: renamed from: l */
    public int f1165l;

    /* JADX INFO: renamed from: m */
    public int f1166m;

    /* JADX INFO: renamed from: n */
    public int f1167n;

    /* JADX INFO: renamed from: o */
    public int f1168o;

    public b52() {
        my0 my0Var = new my0(this, 29);
        z42 z42Var = new z42(this);
        this.f1156c = new ev1(my0Var);
        this.f1157d = new ev1(z42Var);
        this.f1159f = false;
        this.f1160g = false;
        this.f1161h = true;
        this.f1162i = true;
    }

    /* JADX INFO: renamed from: A */
    public static int m929A(View view) {
        Rect rect = ((c52) view.getLayoutParams()).f1573b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: H */
    public static int m930H(View view) {
        return ((c52) view.getLayoutParams()).f1572a.m6641c();
    }

    /* JADX INFO: renamed from: I */
    public static a52 m931I(Context context, AttributeSet attributeSet, int i, int i2) {
        a52 a52Var = new a52();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g32.f4352a, i, i2);
        a52Var.f62a = typedArrayObtainStyledAttributes.getInt(0, 1);
        a52Var.f63b = typedArrayObtainStyledAttributes.getInt(10, 1);
        a52Var.f64c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        a52Var.f65d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return a52Var;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m932M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    /* JADX INFO: renamed from: N */
    public static void m933N(View view, int i, int i2, int i3, int i4) {
        c52 c52Var = (c52) view.getLayoutParams();
        Rect rect = c52Var.f1573b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c52Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c52Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c52Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c52Var).bottomMargin);
    }

    /* JADX INFO: renamed from: g */
    public static int m934g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    /* JADX INFO: renamed from: w */
    public static int m935w(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    /* JADX INFO: renamed from: z */
    public static int m936z(View view) {
        Rect rect = ((c52) view.getLayoutParams()).f1573b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo449A0(RecyclerView recyclerView, int i);

    /* JADX INFO: renamed from: B */
    public final int m937B() {
        RecyclerView recyclerView = this.f1155b;
        s42 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.mo3434a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m938B0(dd1 dd1Var) {
        dd1 dd1Var2 = this.f1158e;
        if (dd1Var2 != null && dd1Var != dd1Var2 && dd1Var2.f2936e) {
            dd1Var2.m2230i();
        }
        this.f1158e = dd1Var;
        RecyclerView recyclerView = this.f1155b;
        p52 p52Var = recyclerView.f770j0;
        p52Var.f10161m.removeCallbacks(p52Var);
        p52Var.f10157c.abortAnimation();
        if (dd1Var.f2939h) {
            Log.w("RecyclerView", "An instance of " + dd1Var.getClass().getSimpleName() + " was started more than once. Each instance of" + dd1Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        dd1Var.f2933b = recyclerView;
        dd1Var.f2934c = this;
        int i = dd1Var.f2932a;
        if (i == -1) {
            pt1.m6581o("Invalid target position");
            return;
        }
        recyclerView.f774m0.f8220a = i;
        dd1Var.f2936e = true;
        dd1Var.f2935d = true;
        dd1Var.f2937f = recyclerView.f785s.mo487q(i);
        dd1Var.f2933b.f770j0.m6417a();
        dd1Var.f2939h = true;
    }

    /* JADX INFO: renamed from: C */
    public final int m939C() {
        RecyclerView recyclerView = this.f1155b;
        WeakHashMap weakHashMap = fz2.f4305a;
        return recyclerView.getLayoutDirection();
    }

    /* JADX INFO: renamed from: C0 */
    public boolean mo413C0() {
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final int m940D() {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* JADX INFO: renamed from: E */
    public final int m941E() {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* JADX INFO: renamed from: F */
    public final int m942F() {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m943G() {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* JADX INFO: renamed from: J */
    public int mo415J(h52 h52Var, n52 n52Var) {
        return -1;
    }

    /* JADX INFO: renamed from: K */
    public final void m944K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((c52) view.getLayoutParams()).f1573b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f1155b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f1155b.f781q;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* JADX INFO: renamed from: L */
    public abstract boolean mo457L();

    /* JADX INFO: renamed from: O */
    public void mo557O(int i) {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            int iM5771A = recyclerView.f763e.m5771A();
            for (int i2 = 0; i2 < iM5771A; i2++) {
                recyclerView.f763e.m5803z(i2).offsetLeftAndRight(i);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public void mo559P(int i) {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            int iM5771A = recyclerView.f763e.m5771A();
            for (int i2 = 0; i2 < iM5771A; i2++) {
                recyclerView.f763e.m5803z(i2).offsetTopAndBottom(i);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public abstract void mo464S(RecyclerView recyclerView);

    /* JADX INFO: renamed from: T */
    public abstract View mo417T(View view, int i, h52 h52Var, n52 n52Var);

    /* JADX INFO: renamed from: U */
    public void mo467U(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1155b;
        h52 h52Var = recyclerView.f757b;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.f1155b.canScrollVertically(-1) && !this.f1155b.canScrollHorizontally(-1) && !this.f1155b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        s42 s42Var = this.f1155b.f783r;
        if (s42Var != null) {
            accessibilityEvent.setItemCount(s42Var.mo3434a());
        }
    }

    /* JADX INFO: renamed from: V */
    public void mo946V(h52 h52Var, n52 n52Var, C0517k2 c0517k2) {
        AccessibilityNodeInfo accessibilityNodeInfo = c0517k2.f6481a;
        if (this.f1155b.canScrollVertically(-1) || this.f1155b.canScrollHorizontally(-1)) {
            accessibilityNodeInfo.addAction(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.f1155b.canScrollVertically(1) || this.f1155b.canScrollHorizontally(1)) {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(mo415J(h52Var, n52Var), mo448x(h52Var, n52Var), false, 0));
    }

    /* JADX INFO: renamed from: X */
    public final void m947X(View view, C0517k2 c0517k2) {
        q52 q52VarM491G = RecyclerView.m491G(view);
        if (q52VarM491G == null || q52VarM491G.m6646h()) {
            return;
        }
        o51 o51Var = this.f1154a;
        if (((ArrayList) o51Var.f8861d).contains(q52VarM491G.f10702a)) {
            return;
        }
        RecyclerView recyclerView = this.f1155b;
        mo419W(recyclerView.f757b, recyclerView.f774m0, view, c0517k2);
    }

    /* JADX INFO: renamed from: b */
    public final void m948b(View view, int i, boolean z) {
        q52 q52VarM491G = RecyclerView.m491G(view);
        if (z || q52VarM491G.m6646h()) {
            ah2 ah2Var = (ah2) this.f1155b.f765f.f12164b;
            mz2 mz2VarM5509a = (mz2) ah2Var.get(q52VarM491G);
            if (mz2VarM5509a == null) {
                mz2VarM5509a = mz2.m5509a();
                ah2Var.put(q52VarM491G, mz2VarM5509a);
            }
            mz2VarM5509a.f8111a |= 1;
        } else {
            this.f1155b.f765f.m7389o(q52VarM491G);
        }
        c52 c52Var = (c52) view.getLayoutParams();
        if (q52VarM491G.m6654p() || q52VarM491G.m6647i()) {
            if (q52VarM491G.m6647i()) {
                q52VarM491G.f10714m.m3624k(q52VarM491G);
            } else {
                q52VarM491G.f10710i &= -33;
            }
            this.f1154a.m5791l(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.f1155b;
            o51 o51Var = this.f1154a;
            if (parent == recyclerView) {
                C0444i1 c0444i1 = (C0444i1) o51Var.f8860c;
                int iIndexOfChild = ((RecyclerView) ((w73) o51Var.f8859b).f13766a).indexOfChild(view);
                int iM3935b = (iIndexOfChild == -1 || c0444i1.m3937d(iIndexOfChild)) ? -1 : iIndexOfChild - c0444i1.m3935b(iIndexOfChild);
                if (i == -1) {
                    i = this.f1154a.m5771A();
                }
                if (iM3935b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f1155b.indexOfChild(view) + this.f1155b.m542x());
                }
                if (iM3935b != i) {
                    b52 b52Var = this.f1155b.f785s;
                    View viewM959u = b52Var.m959u(iM3935b);
                    if (viewM959u == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iM3935b + b52Var.f1155b.toString());
                    }
                    b52Var.m959u(iM3935b);
                    b52Var.f1154a.m5798u(iM3935b);
                    c52 c52Var2 = (c52) viewM959u.getLayoutParams();
                    q52 q52VarM491G2 = RecyclerView.m491G(viewM959u);
                    boolean zM6646h = q52VarM491G2.m6646h();
                    RecyclerView recyclerView2 = b52Var.f1155b;
                    if (zM6646h) {
                        ah2 ah2Var2 = (ah2) recyclerView2.f765f.f12164b;
                        mz2 mz2VarM5509a2 = (mz2) ah2Var2.get(q52VarM491G2);
                        if (mz2VarM5509a2 == null) {
                            mz2VarM5509a2 = mz2.m5509a();
                            ah2Var2.put(q52VarM491G2, mz2VarM5509a2);
                        }
                        mz2VarM5509a2.f8111a = 1 | mz2VarM5509a2.f8111a;
                    } else {
                        recyclerView2.f765f.m7389o(q52VarM491G2);
                    }
                    b52Var.f1154a.m5791l(viewM959u, i, c52Var2, q52VarM491G2.m6646h());
                }
            } else {
                o51Var.m5790i(view, i, false);
                c52Var.f1574c = true;
                dd1 dd1Var = this.f1158e;
                if (dd1Var != null && dd1Var.f2936e) {
                    dd1Var.f2933b.getClass();
                    q52 q52VarM491G3 = RecyclerView.m491G(view);
                    if ((q52VarM491G3 != null ? q52VarM491G3.m6641c() : -1) == dd1Var.f2932a) {
                        dd1Var.f2937f = view;
                    }
                }
            }
        }
        if (c52Var.f1575d) {
            q52VarM491G.f10702a.invalidate();
            c52Var.f1575d = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo475c(String str) {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            recyclerView.m526g(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo476d();

    /* JADX INFO: renamed from: d0 */
    public abstract void mo427d0(h52 h52Var, n52 n52Var);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo478e();

    /* JADX INFO: renamed from: e0 */
    public abstract void mo428e0(n52 n52Var);

    /* JADX INFO: renamed from: f */
    public boolean mo429f(c52 c52Var) {
        return c52Var != null;
    }

    /* JADX INFO: renamed from: g0 */
    public Parcelable mo482g0() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[PHI: r2
      0x003f: PHI (r2v8 int) = (r2v4 int), (r2v12 int) binds: [B:23:0x005b, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: i0 */
    public boolean mo949i0(h52 h52Var, n52 n52Var, int i, Bundle bundle) {
        int iM943G;
        int iM941E;
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            if (i == 4096) {
                iM943G = recyclerView.canScrollVertically(1) ? (this.f1168o - m943G()) - m940D() : 0;
                if (this.f1155b.canScrollHorizontally(1)) {
                    iM941E = (this.f1167n - m941E()) - m942F();
                } else {
                    iM941E = 0;
                }
            } else if (i != 8192) {
                iM943G = 0;
                iM941E = 0;
            } else {
                iM943G = recyclerView.canScrollVertically(-1) ? -((this.f1168o - m943G()) - m940D()) : 0;
                if (this.f1155b.canScrollHorizontally(-1)) {
                    iM941E = -((this.f1167n - m941E()) - m942F());
                } else {
                    iM941E = 0;
                }
            }
            if (iM943G != 0 || iM941E != 0) {
                this.f1155b.m520Z(iM941E, iM943G, true);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public abstract int mo485j(n52 n52Var);

    /* JADX INFO: renamed from: j0 */
    public final void m950j0(h52 h52Var) {
        for (int iM960v = m960v() - 1; iM960v >= 0; iM960v--) {
            if (!RecyclerView.m491G(m959u(iM960v)).m6653o()) {
                View viewM959u = m959u(iM960v);
                m953m0(iM960v);
                h52Var.m3620g(viewM959u);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo434k(n52 n52Var);

    /* JADX INFO: renamed from: k0 */
    public final void m951k0(h52 h52Var) {
        ArrayList arrayList;
        int size = h52Var.f4841a.size();
        int i = size - 1;
        while (true) {
            arrayList = h52Var.f4841a;
            if (i < 0) {
                break;
            }
            View view = ((q52) arrayList.get(i)).f10702a;
            q52 q52VarM491G = RecyclerView.m491G(view);
            if (!q52VarM491G.m6653o()) {
                q52VarM491G.m6652n(false);
                if (q52VarM491G.m6648j()) {
                    this.f1155b.removeDetachedView(view, false);
                }
                x42 x42Var = this.f1155b.f749R;
                if (x42Var != null) {
                    x42Var.mo4372d(q52VarM491G);
                }
                q52VarM491G.m6652n(true);
                q52 q52VarM491G2 = RecyclerView.m491G(view);
                q52VarM491G2.f10714m = null;
                q52VarM491G2.f10715n = false;
                q52VarM491G2.f10710i &= -33;
                h52Var.m3621h(q52VarM491G2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = h52Var.f4842b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f1155b.invalidate();
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo436l(n52 n52Var);

    /* JADX INFO: renamed from: l0 */
    public final void m952l0(View view, h52 h52Var) {
        o51 o51Var = this.f1154a;
        w73 w73Var = (w73) o51Var.f8859b;
        int iIndexOfChild = ((RecyclerView) w73Var.f13766a).indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((C0444i1) o51Var.f8860c).m3939f(iIndexOfChild)) {
                o51Var.m5784Q(view);
            }
            w73Var.m8167w(iIndexOfChild);
        }
        h52Var.m3620g(view);
    }

    /* JADX INFO: renamed from: m */
    public abstract int mo486m(n52 n52Var);

    /* JADX INFO: renamed from: m0 */
    public final void m953m0(int i) {
        if (m959u(i) != null) {
            o51 o51Var = this.f1154a;
            int iM5772C = o51Var.m5772C(i);
            w73 w73Var = (w73) o51Var.f8859b;
            View childAt = ((RecyclerView) w73Var.f13766a).getChildAt(iM5772C);
            if (childAt == null) {
                return;
            }
            if (((C0444i1) o51Var.f8860c).m3939f(iM5772C)) {
                o51Var.m5784Q(childAt);
            }
            w73Var.m8167w(iM5772C);
        }
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo439n(n52 n52Var);

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX INFO: renamed from: n0 */
    public boolean mo954n0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iM941E = m941E();
        int iM943G = m943G();
        int iM942F = this.f1167n - m942F();
        int iM940D = this.f1168o - m940D();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iM941E;
        int iMin = Math.min(0, i);
        int i2 = top - iM943G;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iM942F;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iM940D);
        if (m939C() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iM941E2 = m941E();
                int iM943G2 = m943G();
                int iM942F2 = this.f1167n - m942F();
                int iM940D2 = this.f1168o - m940D();
                Rect rect2 = this.f1155b.f777o;
                mo964y(focusedChild, rect2);
                if (rect2.left - i4 < iM942F2 && rect2.right - i4 > iM941E2 && rect2.top - i5 < iM940D2 && rect2.bottom - i5 > iM943G2) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                        return true;
                    }
                    recyclerView.m520Z(i4, i5, false);
                    return true;
                }
            }
        } else if (i4 == 0 || i5 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, i5);
                return true;
            }
            recyclerView.m520Z(i4, i5, false);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo441o(n52 n52Var);

    /* JADX INFO: renamed from: o0 */
    public final void m955o0() {
        RecyclerView recyclerView = this.f1155b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m956p(h52 h52Var) {
        for (int iM960v = m960v() - 1; iM960v >= 0; iM960v--) {
            View viewM959u = m959u(iM960v);
            q52 q52VarM491G = RecyclerView.m491G(viewM959u);
            if (!q52VarM491G.m6653o()) {
                if (!q52VarM491G.m6644f() || q52VarM491G.m6646h()) {
                    m959u(iM960v);
                    this.f1154a.m5798u(iM960v);
                    h52Var.m3622i(viewM959u);
                    this.f1155b.f765f.m7389o(q52VarM491G);
                } else {
                    this.f1155b.f783r.getClass();
                    m953m0(iM960v);
                    h52Var.m3621h(q52VarM491G);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public abstract int mo442p0(int i, h52 h52Var, n52 n52Var);

    /* JADX INFO: renamed from: q */
    public View mo487q(int i) {
        int iM960v = m960v();
        for (int i2 = 0; i2 < iM960v; i2++) {
            View viewM959u = m959u(i2);
            q52 q52VarM491G = RecyclerView.m491G(viewM959u);
            if (q52VarM491G != null && q52VarM491G.m6641c() == i && !q52VarM491G.m6653o() && (this.f1155b.f774m0.f8226g || !q52VarM491G.m6646h())) {
                return viewM959u;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public abstract void mo488q0(int i);

    /* JADX INFO: renamed from: r */
    public abstract c52 mo443r();

    /* JADX INFO: renamed from: r0 */
    public abstract int mo444r0(int i, h52 h52Var, n52 n52Var);

    /* JADX INFO: renamed from: s */
    public c52 mo445s(Context context, AttributeSet attributeSet) {
        return new c52(context, attributeSet);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m957s0(RecyclerView recyclerView) {
        m958t0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* JADX INFO: renamed from: t */
    public c52 mo446t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof c52) {
            return new c52((c52) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c52((ViewGroup.MarginLayoutParams) layoutParams) : new c52(layoutParams);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m958t0(int i, int i2) {
        this.f1167n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.f1165l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.f724F0;
        }
        this.f1168o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.f1166m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.f724F0;
        }
    }

    /* JADX INFO: renamed from: u */
    public final View m959u(int i) {
        o51 o51Var = this.f1154a;
        if (o51Var != null) {
            return o51Var.m5803z(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public void mo447u0(Rect rect, int i, int i2) {
        int iM942F = m942F() + m941E() + rect.width();
        int iM940D = m940D() + m943G() + rect.height();
        RecyclerView recyclerView = this.f1155b;
        WeakHashMap weakHashMap = fz2.f4305a;
        this.f1155b.setMeasuredDimension(m934g(i, iM942F, recyclerView.getMinimumWidth()), m934g(i2, iM940D, this.f1155b.getMinimumHeight()));
    }

    /* JADX INFO: renamed from: v */
    public final int m960v() {
        o51 o51Var = this.f1154a;
        if (o51Var != null) {
            return o51Var.m5771A();
        }
        return 0;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m961v0(int i, int i2) {
        int iM960v = m960v();
        if (iM960v == 0) {
            this.f1155b.m530l(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iM960v; i7++) {
            View viewM959u = m959u(i7);
            Rect rect = this.f1155b.f777o;
            mo964y(viewM959u, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.f1155b.f777o.set(i6, i4, i3, i5);
        mo447u0(this.f1155b.f777o, i, i2);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m962w0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1155b = null;
            this.f1154a = null;
            this.f1167n = 0;
            this.f1168o = 0;
        } else {
            this.f1155b = recyclerView;
            this.f1154a = recyclerView.f763e;
            this.f1167n = recyclerView.getWidth();
            this.f1168o = recyclerView.getHeight();
        }
        this.f1165l = 1073741824;
        this.f1166m = 1073741824;
    }

    /* JADX INFO: renamed from: x */
    public int mo448x(h52 h52Var, n52 n52Var) {
        return -1;
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m963x0(View view, int i, int i2, c52 c52Var) {
        return (!view.isLayoutRequested() && this.f1161h && m932M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c52Var).width) && m932M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c52Var).height)) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public void mo964y(View view, Rect rect) {
        int[] iArr = RecyclerView.f724F0;
        c52 c52Var = (c52) view.getLayoutParams();
        Rect rect2 = c52Var.f1573b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c52Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c52Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c52Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c52Var).bottomMargin);
    }

    /* JADX INFO: renamed from: y0 */
    public boolean mo489y0() {
        return false;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m965z0(View view, int i, int i2, c52 c52Var) {
        return (this.f1161h && m932M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c52Var).width) && m932M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) c52Var).height)) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    public void mo561Q() {
    }

    /* JADX INFO: renamed from: Z */
    public void mo422Z() {
    }

    /* JADX INFO: renamed from: R */
    public void mo945R(RecyclerView recyclerView) {
    }

    /* JADX INFO: renamed from: f0 */
    public void mo480f0(Parcelable parcelable) {
    }

    /* JADX INFO: renamed from: h0 */
    public void mo575h0(int i) {
    }

    /* JADX INFO: renamed from: Y */
    public void mo421Y(int i, int i2) {
    }

    /* JADX INFO: renamed from: a0 */
    public void mo423a0(int i, int i2) {
    }

    /* JADX INFO: renamed from: b0 */
    public void mo424b0(int i, int i2) {
    }

    /* JADX INFO: renamed from: c0 */
    public void mo425c0(int i, int i2) {
    }

    /* JADX INFO: renamed from: i */
    public void mo484i(int i, C0250cs c0250cs) {
    }

    /* JADX INFO: renamed from: W */
    public void mo419W(h52 h52Var, n52 n52Var, View view, C0517k2 c0517k2) {
    }

    /* JADX INFO: renamed from: h */
    public void mo483h(int i, int i2, n52 n52Var, C0250cs c0250cs) {
    }
}
