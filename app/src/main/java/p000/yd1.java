package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class yd1 implements qg2 {

    /* JADX INFO: renamed from: G */
    public static final Method f14885G;

    /* JADX INFO: renamed from: H */
    public static final Method f14886H;

    /* JADX INFO: renamed from: B */
    public final Handler f14888B;

    /* JADX INFO: renamed from: D */
    public Rect f14890D;

    /* JADX INFO: renamed from: E */
    public boolean f14891E;

    /* JADX INFO: renamed from: F */
    public final C0061b8 f14892F;

    /* JADX INFO: renamed from: a */
    public final Context f14893a;

    /* JADX INFO: renamed from: b */
    public ListAdapter f14894b;

    /* JADX INFO: renamed from: c */
    public yc0 f14895c;

    /* JADX INFO: renamed from: f */
    public int f14898f;

    /* JADX INFO: renamed from: m */
    public int f14899m;

    /* JADX INFO: renamed from: o */
    public boolean f14901o;

    /* JADX INFO: renamed from: p */
    public boolean f14902p;

    /* JADX INFO: renamed from: q */
    public boolean f14903q;

    /* JADX INFO: renamed from: t */
    public wd1 f14906t;

    /* JADX INFO: renamed from: u */
    public View f14907u;

    /* JADX INFO: renamed from: v */
    public AdapterView.OnItemClickListener f14908v;

    /* JADX INFO: renamed from: w */
    public AdapterView.OnItemSelectedListener f14909w;

    /* JADX INFO: renamed from: d */
    public final int f14896d = -2;

    /* JADX INFO: renamed from: e */
    public int f14897e = -2;

    /* JADX INFO: renamed from: n */
    public final int f14900n = 1002;

    /* JADX INFO: renamed from: r */
    public int f14904r = 0;

    /* JADX INFO: renamed from: s */
    public final int f14905s = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: x */
    public final vd1 f14910x = new vd1(this, 1);

    /* JADX INFO: renamed from: y */
    public final an0 f14911y = new an0(this, 1);

    /* JADX INFO: renamed from: z */
    public final xd1 f14912z = new xd1(this);

    /* JADX INFO: renamed from: A */
    public final vd1 f14887A = new vd1(this, 0);

    /* JADX INFO: renamed from: C */
    public final Rect f14889C = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f14885G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                f14886H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public yd1(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.f14893a = context;
        this.f14888B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k32.f6519o, i, 0);
        this.f14898f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f14899m = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f14901o = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0061b8 c0061b8 = new C0061b8(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, k32.f6523s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            c0061b8.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c0061b8.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : xk1.m8590h(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f14892F = c0061b8;
        c0061b8.setInputMethodMode(1);
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: a */
    public final boolean mo5359a() {
        return this.f14892F.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public final int m8811b() {
        return this.f14898f;
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: c */
    public final void mo5360c() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        yc0 yc0Var;
        yc0 yc0Var2 = this.f14895c;
        Context context = this.f14893a;
        C0061b8 c0061b8 = this.f14892F;
        if (yc0Var2 == null) {
            yc0 yc0VarMo6791q = mo6791q(context, !this.f14891E);
            this.f14895c = yc0VarMo6791q;
            yc0VarMo6791q.setAdapter(this.f14894b);
            this.f14895c.setOnItemClickListener(this.f14908v);
            this.f14895c.setFocusable(true);
            this.f14895c.setFocusableInTouchMode(true);
            this.f14895c.setOnItemSelectedListener(new ud1(this));
            this.f14895c.setOnScrollListener(this.f14912z);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f14909w;
            if (onItemSelectedListener != null) {
                this.f14895c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c0061b8.setContentView(this.f14895c);
        }
        Drawable background = c0061b8.getBackground();
        Rect rect = this.f14889C;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.f14901o) {
                this.f14899m = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = c0061b8.getMaxAvailableHeight(this.f14907u, this.f14899m, c0061b8.getInputMethodMode() == 2);
        int i3 = this.f14896d;
        if (i3 == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i4 = this.f14897e;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iM8802a = this.f14895c.m8802a(iMakeMeasureSpec, maxAvailableHeight);
            paddingBottom = iM8802a + (iM8802a > 0 ? this.f14895c.getPaddingBottom() + this.f14895c.getPaddingTop() + i : 0);
        }
        boolean z = c0061b8.getInputMethodMode() == 2;
        c0061b8.setWindowLayoutType(this.f14900n);
        if (c0061b8.isShowing()) {
            if (this.f14907u.isAttachedToWindow()) {
                int width = this.f14897e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f14907u.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.f14897e;
                    if (z) {
                        c0061b8.setWidth(i5 == -1 ? -1 : 0);
                        c0061b8.setHeight(0);
                    } else {
                        c0061b8.setWidth(i5 == -1 ? -1 : 0);
                        c0061b8.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                c0061b8.setOutsideTouchable(true);
                int i6 = width;
                View view = this.f14907u;
                int i7 = this.f14898f;
                int i8 = this.f14899m;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                c0061b8.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.f14897e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f14907u.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        c0061b8.setWidth(width2);
        c0061b8.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f14885G;
            if (method != null) {
                try {
                    method.invoke(c0061b8, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            AbstractC0978w9.m8207k(c0061b8);
        }
        c0061b8.setOutsideTouchable(true);
        c0061b8.setTouchInterceptor(this.f14911y);
        if (this.f14903q) {
            c0061b8.setOverlapAnchor(this.f14902p);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f14886H;
            if (method2 != null) {
                try {
                    method2.invoke(c0061b8, this.f14890D);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            AbstractC0978w9.m8206j(c0061b8, this.f14890D);
        }
        c0061b8.showAsDropDown(this.f14907u, this.f14898f, this.f14899m, this.f14904r);
        this.f14895c.setSelection(-1);
        if ((!this.f14891E || this.f14895c.isInTouchMode()) && (yc0Var = this.f14895c) != null) {
            yc0Var.setListSelectionHidden(true);
            yc0Var.requestLayout();
        }
        if (this.f14891E) {
            return;
        }
        this.f14888B.post(this.f14887A);
    }

    /* JADX INFO: renamed from: d */
    public final Drawable m8812d() {
        return this.f14892F.getBackground();
    }

    @Override // p000.qg2
    public final void dismiss() {
        C0061b8 c0061b8 = this.f14892F;
        c0061b8.dismiss();
        c0061b8.setContentView(null);
        this.f14895c = null;
        this.f14888B.removeCallbacks(this.f14910x);
    }

    /* JADX INFO: renamed from: g */
    public final void m8813g(Drawable drawable) {
        this.f14892F.setBackgroundDrawable(drawable);
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: h */
    public final yc0 mo5362h() {
        return this.f14895c;
    }

    /* JADX INFO: renamed from: j */
    public final void m8814j(int i) {
        this.f14899m = i;
        this.f14901o = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m8815l(int i) {
        this.f14898f = i;
    }

    /* JADX INFO: renamed from: n */
    public final int m8816n() {
        if (this.f14901o) {
            return this.f14899m;
        }
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public void mo4410p(ListAdapter listAdapter) {
        wd1 wd1Var = this.f14906t;
        if (wd1Var == null) {
            this.f14906t = new wd1(this);
        } else {
            ListAdapter listAdapter2 = this.f14894b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(wd1Var);
            }
        }
        this.f14894b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f14906t);
        }
        yc0 yc0Var = this.f14895c;
        if (yc0Var != null) {
            yc0Var.setAdapter(this.f14894b);
        }
    }

    /* JADX INFO: renamed from: q */
    public yc0 mo6791q(Context context, boolean z) {
        return new yc0(context, z);
    }

    /* JADX INFO: renamed from: r */
    public final void m8817r(int i) {
        Drawable background = this.f14892F.getBackground();
        if (background == null) {
            this.f14897e = i;
            return;
        }
        Rect rect = this.f14889C;
        background.getPadding(rect);
        this.f14897e = rect.left + rect.right + i;
    }
}
