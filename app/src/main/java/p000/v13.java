package p000;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v13 implements InterfaceC0262d3 {

    /* JADX INFO: renamed from: y */
    public static final AccelerateInterpolator f13086y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z */
    public static final DecelerateInterpolator f13087z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public Context f13088a;

    /* JADX INFO: renamed from: b */
    public Context f13089b;

    /* JADX INFO: renamed from: c */
    public ActionBarOverlayLayout f13090c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f13091d;

    /* JADX INFO: renamed from: e */
    public o40 f13092e;

    /* JADX INFO: renamed from: f */
    public ActionBarContextView f13093f;

    /* JADX INFO: renamed from: g */
    public final View f13094g;

    /* JADX INFO: renamed from: h */
    public boolean f13095h;

    /* JADX INFO: renamed from: i */
    public u13 f13096i;

    /* JADX INFO: renamed from: j */
    public u13 f13097j;

    /* JADX INFO: renamed from: k */
    public C0097c8 f13098k;

    /* JADX INFO: renamed from: l */
    public boolean f13099l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f13100m;

    /* JADX INFO: renamed from: n */
    public int f13101n;

    /* JADX INFO: renamed from: o */
    public boolean f13102o;

    /* JADX INFO: renamed from: p */
    public boolean f13103p;

    /* JADX INFO: renamed from: q */
    public boolean f13104q;

    /* JADX INFO: renamed from: r */
    public boolean f13105r;

    /* JADX INFO: renamed from: s */
    public ba0 f13106s;

    /* JADX INFO: renamed from: t */
    public boolean f13107t;

    /* JADX INFO: renamed from: u */
    public boolean f13108u;

    /* JADX INFO: renamed from: v */
    public final t13 f13109v;

    /* JADX INFO: renamed from: w */
    public final t13 f13110w;

    /* JADX INFO: renamed from: x */
    public final z42 f13111x;

    public v13(Activity activity, boolean z) {
        new ArrayList();
        this.f13100m = new ArrayList();
        this.f13101n = 0;
        this.f13102o = true;
        this.f13105r = true;
        this.f13109v = new t13(this, 0);
        this.f13110w = new t13(this, 1);
        this.f13111x = new z42(this);
        View decorView = activity.getWindow().getDecorView();
        m7869c(decorView);
        if (z) {
            return;
        }
        this.f13094g = decorView.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: a */
    public final void m7867a(boolean z) {
        e03 e03VarM320j;
        e03 e03VarM320j2;
        boolean z2 = this.f13104q;
        if (z) {
            if (!z2) {
                this.f13104q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f13090c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m7872f(false);
            }
        } else if (z2) {
            this.f13104q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f13090c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m7872f(false);
        }
        boolean zIsLaidOut = this.f13091d.isLaidOut();
        o40 o40Var = this.f13092e;
        if (!zIsLaidOut) {
            if (z) {
                ((rr2) o40Var).f11647a.setVisibility(4);
                this.f13093f.setVisibility(0);
                return;
            } else {
                ((rr2) o40Var).f11647a.setVisibility(0);
                this.f13093f.setVisibility(8);
                return;
            }
        }
        if (z) {
            rr2 rr2Var = (rr2) o40Var;
            e03VarM320j = fz2.m3201a(rr2Var.f11647a);
            e03VarM320j.m2488a(0.0f);
            e03VarM320j.m2490c(100L);
            e03VarM320j.m2491d(new qr2(rr2Var, 4));
            e03VarM320j2 = this.f13093f.m320j(0, 200L);
        } else {
            rr2 rr2Var2 = (rr2) o40Var;
            e03 e03VarM3201a = fz2.m3201a(rr2Var2.f11647a);
            e03VarM3201a.m2488a(1.0f);
            e03VarM3201a.m2490c(200L);
            e03VarM3201a.m2491d(new qr2(rr2Var2, 0));
            e03VarM320j = this.f13093f.m320j(8, 100L);
            e03VarM320j2 = e03VarM3201a;
        }
        ba0 ba0Var = new ba0();
        ArrayList arrayList = (ArrayList) ba0Var.f1213c;
        arrayList.add(e03VarM320j);
        View view = (View) e03VarM320j.f3268a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) e03VarM320j2.f3268a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(e03VarM320j2);
        ba0Var.m1000c();
    }

    /* JADX INFO: renamed from: b */
    public final Context m7868b() {
        if (this.f13089b == null) {
            TypedValue typedValue = new TypedValue();
            this.f13088a.getTheme().resolveAttribute(com.aadil.virtual.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f13089b = new ContextThemeWrapper(this.f13088a, i);
            } else {
                this.f13089b = this.f13088a;
            }
        }
        return this.f13089b;
    }

    /* JADX INFO: renamed from: c */
    public final void m7869c(View view) {
        o40 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.aadil.virtual.R.id.decor_content_parent);
        this.f13090c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.aadil.virtual.R.id.action_bar);
        if (callbackFindViewById instanceof o40) {
            wrapper = (o40) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f13092e = wrapper;
        this.f13093f = (ActionBarContextView) view.findViewById(com.aadil.virtual.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.aadil.virtual.R.id.action_bar_container);
        this.f13091d = actionBarContainer;
        o40 o40Var = this.f13092e;
        if (o40Var == null || this.f13093f == null || actionBarContainer == null) {
            C0933v1.m7860g(v13.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((rr2) o40Var).f11647a.getContext();
        this.f13088a = context;
        if ((((rr2) this.f13092e).f11648b & 4) != 0) {
            this.f13095h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.f13092e.getClass();
        m7871e(context.getResources().getBoolean(com.aadil.virtual.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f13088a.obtainStyledAttributes(null, k32.f6505a, com.aadil.virtual.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f13090c;
            if (!actionBarOverlayLayout2.f507m) {
                C0933v1.m7860g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.f13108u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f13091d;
            WeakHashMap weakHashMap = fz2.f4305a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: d */
    public final void m7870d(boolean z) {
        if (this.f13095h) {
            return;
        }
        int i = z ? 4 : 0;
        rr2 rr2Var = (rr2) this.f13092e;
        int i2 = rr2Var.f11648b;
        this.f13095h = true;
        rr2Var.m7082a((i & 4) | (i2 & (-5)));
    }

    /* JADX INFO: renamed from: e */
    public final void m7871e(boolean z) {
        if (z) {
            this.f13091d.setTabContainer(null);
            ((rr2) this.f13092e).getClass();
        } else {
            ((rr2) this.f13092e).getClass();
            this.f13091d.setTabContainer(null);
        }
        this.f13092e.getClass();
        ((rr2) this.f13092e).f11647a.setCollapsible(false);
        this.f13090c.setHasNonEmbeddedTabs(false);
    }

    /* JADX INFO: renamed from: f */
    public final void m7872f(boolean z) {
        boolean z2 = this.f13104q || !this.f13103p;
        boolean z3 = this.f13105r;
        z42 z42Var = this.f13111x;
        View view = this.f13094g;
        if (!z2) {
            if (z3) {
                this.f13105r = false;
                ba0 ba0Var = this.f13106s;
                if (ba0Var != null) {
                    ba0Var.m998a();
                }
                int i = this.f13101n;
                t13 t13Var = this.f13109v;
                if (i != 0 || (!this.f13107t && !z)) {
                    t13Var.mo2874a();
                    return;
                }
                this.f13091d.setAlpha(1.0f);
                this.f13091d.setTransitioning(true);
                ba0 ba0Var2 = new ba0();
                ArrayList arrayList = (ArrayList) ba0Var2.f1213c;
                float f = -this.f13091d.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.f13091d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                e03 e03VarM3201a = fz2.m3201a(this.f13091d);
                e03VarM3201a.m2492e(f);
                View view2 = (View) e03VarM3201a.f3268a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(z42Var != null ? new m70(z42Var, view2) : null);
                }
                if (!ba0Var2.f1212b) {
                    arrayList.add(e03VarM3201a);
                }
                if (this.f13102o && view != null) {
                    e03 e03VarM3201a2 = fz2.m3201a(view);
                    e03VarM3201a2.m2492e(f);
                    if (!ba0Var2.f1212b) {
                        arrayList.add(e03VarM3201a2);
                    }
                }
                boolean z4 = ba0Var2.f1212b;
                if (!z4) {
                    ba0Var2.f1214d = f13086y;
                }
                if (!z4) {
                    ba0Var2.f1211a = 250L;
                }
                if (!z4) {
                    ba0Var2.f1215e = t13Var;
                }
                this.f13106s = ba0Var2;
                ba0Var2.m1000c();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f13105r = true;
        ba0 ba0Var3 = this.f13106s;
        if (ba0Var3 != null) {
            ba0Var3.m998a();
        }
        this.f13091d.setVisibility(0);
        int i2 = this.f13101n;
        t13 t13Var2 = this.f13110w;
        if (i2 == 0 && (this.f13107t || z)) {
            this.f13091d.setTranslationY(0.0f);
            float f2 = -this.f13091d.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.f13091d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.f13091d.setTranslationY(f2);
            ba0 ba0Var4 = new ba0();
            ArrayList arrayList2 = (ArrayList) ba0Var4.f1213c;
            e03 e03VarM3201a3 = fz2.m3201a(this.f13091d);
            e03VarM3201a3.m2492e(0.0f);
            View view3 = (View) e03VarM3201a3.f3268a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(z42Var != null ? new m70(z42Var, view3) : null);
            }
            if (!ba0Var4.f1212b) {
                arrayList2.add(e03VarM3201a3);
            }
            if (this.f13102o && view != null) {
                view.setTranslationY(f2);
                e03 e03VarM3201a4 = fz2.m3201a(view);
                e03VarM3201a4.m2492e(0.0f);
                if (!ba0Var4.f1212b) {
                    arrayList2.add(e03VarM3201a4);
                }
            }
            boolean z5 = ba0Var4.f1212b;
            if (!z5) {
                ba0Var4.f1214d = f13087z;
            }
            if (!z5) {
                ba0Var4.f1211a = 250L;
            }
            if (!z5) {
                ba0Var4.f1215e = t13Var2;
            }
            this.f13106s = ba0Var4;
            ba0Var4.m1000c();
        } else {
            this.f13091d.setAlpha(1.0f);
            this.f13091d.setTranslationY(0.0f);
            if (this.f13102o && view != null) {
                view.setTranslationY(0.0f);
            }
            t13Var2.mo2874a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f13090c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = fz2.f4305a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public v13(Dialog dialog) {
        new ArrayList();
        this.f13100m = new ArrayList();
        this.f13101n = 0;
        this.f13102o = true;
        this.f13105r = true;
        this.f13109v = new t13(this, 0);
        this.f13110w = new t13(this, 1);
        this.f13111x = new z42(this);
        m7869c(dialog.getWindow().getDecorView());
    }
}
