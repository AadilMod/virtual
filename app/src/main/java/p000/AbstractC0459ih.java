package p000;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import com.aadil.virtual.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: ih */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0459ih {

    /* JADX INFO: renamed from: a */
    public final int f5536a;

    /* JADX INFO: renamed from: b */
    public final int f5537b;

    /* JADX INFO: renamed from: c */
    public final int f5538c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f5539d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f5540e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f5541f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f5542g;

    /* JADX INFO: renamed from: h */
    public final Context f5543h;

    /* JADX INFO: renamed from: i */
    public final AbstractC0423hh f5544i;

    /* JADX INFO: renamed from: j */
    public final SnackbarContentLayout f5545j;

    /* JADX INFO: renamed from: k */
    public int f5546k;

    /* JADX INFO: renamed from: l */
    public final RunnableC0276dh f5547l;

    /* JADX INFO: renamed from: m */
    public int f5548m;

    /* JADX INFO: renamed from: n */
    public int f5549n;

    /* JADX INFO: renamed from: o */
    public int f5550o;

    /* JADX INFO: renamed from: p */
    public int f5551p;

    /* JADX INFO: renamed from: q */
    public int f5552q;

    /* JADX INFO: renamed from: r */
    public boolean f5553r;

    /* JADX INFO: renamed from: s */
    public final AccessibilityManager f5554s;

    /* JADX INFO: renamed from: t */
    public final C0349fh f5555t = new C0349fh(this);

    /* JADX INFO: renamed from: u */
    public static final jj0 f5530u = AbstractC0301e6.f3343b;

    /* JADX INFO: renamed from: v */
    public static final LinearInterpolator f5531v = AbstractC0301e6.f3342a;

    /* JADX INFO: renamed from: w */
    public static final jj0 f5532w = AbstractC0301e6.f3345d;

    /* JADX INFO: renamed from: y */
    public static final int[] f5534y = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: z */
    public static final String f5535z = AbstractC0459ih.class.getSimpleName();

    /* JADX INFO: renamed from: x */
    public static final Handler f5533x = new Handler(Looper.getMainLooper(), new C0106ch(0));

    public AbstractC0459ih(Context context, ViewGroup viewGroup, View view, SnackbarContentLayout snackbarContentLayout) {
        int i = 0;
        this.f5547l = new RunnableC0276dh(this, i);
        if (view == null) {
            pt1.m6581o("Transient bottom bar must have non-null content");
            throw null;
        }
        if (snackbarContentLayout == null) {
            pt1.m6581o("Transient bottom bar must have non-null callback");
            throw null;
        }
        this.f5542g = viewGroup;
        this.f5545j = snackbarContentLayout;
        this.f5543h = context;
        dy0.m2453d(context, dy0.f3240i, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f5534y);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        AbstractC0423hh abstractC0423hh = (AbstractC0423hh) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f5544i = abstractC0423hh;
        abstractC0423hh.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) view;
            float actionTextColorAlpha = abstractC0423hh.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout2.f2157b.setTextColor(ye3.m8848q(ye3.m8843k(snackbarContentLayout2, R.attr.colorSurface), actionTextColorAlpha, snackbarContentLayout2.f2157b.getCurrentTextColor()));
            }
            snackbarContentLayout2.setMaxInlineActionWidth(abstractC0423hh.getMaxInlineActionWidth());
        }
        abstractC0423hh.addView(view);
        abstractC0423hh.setAccessibilityLiveRegion(1);
        abstractC0423hh.setImportantForAccessibility(1);
        abstractC0423hh.setFitsSystemWindows(true);
        my0 my0Var = new my0(this, 9);
        WeakHashMap weakHashMap = fz2.f4305a;
        xy2.m8701c(abstractC0423hh, my0Var);
        fz2.m3213m(abstractC0423hh, new C0312eh(this, i));
        this.f5554s = (AccessibilityManager) context.getSystemService("accessibility");
        this.f5538c = zx0.m9303v(context, R.attr.motionDurationLong2, 250);
        this.f5536a = zx0.m9303v(context, R.attr.motionDurationLong2, 150);
        this.f5537b = zx0.m9303v(context, R.attr.motionDurationMedium1, 75);
        this.f5539d = zx0.m9304w(context, R.attr.motionEasingEmphasizedInterpolator, f5531v);
        this.f5541f = zx0.m9304w(context, R.attr.motionEasingEmphasizedInterpolator, f5532w);
        this.f5540e = zx0.m9304w(context, R.attr.motionEasingEmphasizedInterpolator, f5530u);
    }

    /* JADX INFO: renamed from: a */
    public final void m4099a(int i) {
        if2 if2VarM4024P = if2.m4024P();
        C0349fh c0349fh = this.f5555t;
        synchronized (if2VarM4024P.f5506b) {
            try {
                if (if2VarM4024P.m4046V(c0349fh)) {
                    if2VarM4024P.m4079r((di2) if2VarM4024P.f5508d, i);
                } else {
                    di2 di2Var = (di2) if2VarM4024P.f5509e;
                    if (di2Var != null && di2Var.f3012a.get() == c0349fh) {
                        if2VarM4024P.m4079r((di2) if2VarM4024P.f5509e, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4100b() {
        if2 if2VarM4024P = if2.m4024P();
        C0349fh c0349fh = this.f5555t;
        synchronized (if2VarM4024P.f5506b) {
            try {
                if (if2VarM4024P.m4046V(c0349fh)) {
                    if2VarM4024P.f5508d = null;
                    if (((di2) if2VarM4024P.f5509e) != null) {
                        if2VarM4024P.m4075n0();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.f5544i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f5544i);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4101c() {
        if2 if2VarM4024P = if2.m4024P();
        C0349fh c0349fh = this.f5555t;
        synchronized (if2VarM4024P.f5506b) {
            try {
                if (if2VarM4024P.m4046V(c0349fh)) {
                    if2VarM4024P.m4069k0((di2) if2VarM4024P.f5508d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4102d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z = true;
        AccessibilityManager accessibilityManager = this.f5554s;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z = false;
        }
        AbstractC0423hh abstractC0423hh = this.f5544i;
        if (z) {
            abstractC0423hh.post(new RunnableC0276dh(this, 2));
            return;
        }
        if (abstractC0423hh.getParent() != null) {
            abstractC0423hh.setVisibility(0);
        }
        m4101c();
    }

    /* JADX INFO: renamed from: e */
    public final void m4103e() {
        AbstractC0423hh abstractC0423hh = this.f5544i;
        ViewGroup.LayoutParams layoutParams = abstractC0423hh.getLayoutParams();
        boolean z = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = f5535z;
        if (!z) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (abstractC0423hh.f4977p == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (abstractC0423hh.getParent() == null) {
            return;
        }
        int i = this.f5548m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = abstractC0423hh.f4977p;
        int i2 = rect.bottom + i;
        int i3 = rect.left + this.f5549n;
        int i4 = rect.right + this.f5550o;
        int i5 = rect.top;
        boolean z2 = (marginLayoutParams.bottomMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.topMargin == i5) ? false : true;
        if (z2) {
            marginLayoutParams.bottomMargin = i2;
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i4;
            marginLayoutParams.topMargin = i5;
            abstractC0423hh.requestLayout();
        }
        if ((z2 || this.f5552q != this.f5551p) && Build.VERSION.SDK_INT >= 29 && this.f5551p > 0) {
            ViewGroup.LayoutParams layoutParams2 = abstractC0423hh.getLayoutParams();
            if ((layoutParams2 instanceof C0853sx) && (((C0853sx) layoutParams2).f12136a instanceof SwipeDismissBehavior)) {
                RunnableC0276dh runnableC0276dh = this.f5547l;
                abstractC0423hh.removeCallbacks(runnableC0276dh);
                abstractC0423hh.post(runnableC0276dh);
            }
        }
    }
}
