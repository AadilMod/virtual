package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.aadil.virtual.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class tr2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q */
    public static tr2 f12503q;

    /* JADX INFO: renamed from: r */
    public static tr2 f12504r;

    /* JADX INFO: renamed from: a */
    public final View f12505a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f12506b;

    /* JADX INFO: renamed from: c */
    public final int f12507c;

    /* JADX INFO: renamed from: d */
    public final sr2 f12508d;

    /* JADX INFO: renamed from: e */
    public final sr2 f12509e;

    /* JADX INFO: renamed from: f */
    public int f12510f;

    /* JADX INFO: renamed from: m */
    public int f12511m;

    /* JADX INFO: renamed from: n */
    public ur2 f12512n;

    /* JADX INFO: renamed from: o */
    public boolean f12513o;

    /* JADX INFO: renamed from: p */
    public boolean f12514p;

    /* JADX WARN: Type inference failed for: r0v0, types: [sr2] */
    /* JADX WARN: Type inference failed for: r0v1, types: [sr2] */
    public tr2(View view, CharSequence charSequence) {
        final int i = 0;
        this.f12508d = new Runnable(this) { // from class: sr2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ tr2 f12099b;

            {
                this.f12099b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                tr2 tr2Var = this.f12099b;
                switch (i2) {
                    case 0:
                        tr2Var.m7588c(false);
                        break;
                    default:
                        tr2Var.m7587a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f12509e = new Runnable(this) { // from class: sr2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ tr2 f12099b;

            {
                this.f12099b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                tr2 tr2Var = this.f12099b;
                switch (i3) {
                    case 0:
                        tr2Var.m7588c(false);
                        break;
                    default:
                        tr2Var.m7587a();
                        break;
                }
            }
        };
        this.f12505a = view;
        this.f12506b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = gz2.f4756a;
        this.f12507c = Build.VERSION.SDK_INT >= 28 ? AbstractC0940v8.m7932l(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f12514p = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: b */
    public static void m7586b(tr2 tr2Var) {
        tr2 tr2Var2 = f12503q;
        if (tr2Var2 != null) {
            tr2Var2.f12505a.removeCallbacks(tr2Var2.f12508d);
        }
        f12503q = tr2Var;
        if (tr2Var != null) {
            tr2Var.f12505a.postDelayed(tr2Var.f12508d, ViewConfiguration.getLongPressTimeout());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7587a() {
        tr2 tr2Var = f12504r;
        View view = this.f12505a;
        if (tr2Var == this) {
            f12504r = null;
            ur2 ur2Var = this.f12512n;
            if (ur2Var != null) {
                View view2 = (View) ur2Var.f12959b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) ur2Var.f12958a).getSystemService("window")).removeView(view2);
                }
                this.f12512n = null;
                this.f12514p = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f12503q == this) {
            m7586b(null);
        }
        view.removeCallbacks(this.f12509e);
    }

    /* JADX INFO: renamed from: c */
    public final void m7588c(boolean z) {
        int height;
        int i;
        int i2;
        int i3;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.f12505a;
        if (view.isAttachedToWindow()) {
            m7586b(null);
            tr2 tr2Var = f12504r;
            if (tr2Var != null) {
                tr2Var.m7587a();
            }
            f12504r = this;
            this.f12513o = z;
            ur2 ur2Var = new ur2(view.getContext());
            View view2 = (View) ur2Var.f12959b;
            Context context = (Context) ur2Var.f12958a;
            this.f12512n = ur2Var;
            int width = this.f12510f;
            int i4 = this.f12511m;
            boolean z2 = this.f12513o;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ur2Var.f12961d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) ur2Var.f12960c).setText(this.f12506b);
            int[] iArr = (int[]) ur2Var.f12964m;
            int[] iArr2 = (int[]) ur2Var.f12963f;
            Rect rect = (Rect) ur2Var.f12962e;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i4 + dimensionPixelOffset2;
                i = i4 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            int i5 = width;
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i3 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = 0;
                    i3 = 1;
                } else {
                    Resources resources = context.getResources();
                    i3 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i2 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i6 = iArr2[i2] - iArr[i2];
                iArr2[i2] = i6;
                iArr2[i3] = iArr2[i3] - iArr[i3];
                layoutParams.x = (i6 + i5) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, i2);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i7 = iArr2[i3];
                int i8 = ((i7 + i) - dimensionPixelOffset3) - measuredHeight;
                int i9 = i7 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i8 >= 0) {
                        layoutParams.y = i8;
                    } else {
                        layoutParams.y = i9;
                    }
                } else if (measuredHeight + i9 <= rect.height()) {
                    layoutParams.y = i9;
                } else {
                    layoutParams.y = i8;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f12513o) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = fz2.f4305a;
                if ((view.getWindowSystemUiVisibility() & 1) == i3) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            sr2 sr2Var = this.f12509e;
            view.removeCallbacks(sr2Var);
            view.postDelayed(sr2Var, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f12512n == null || !this.f12513o) {
            View view2 = this.f12505a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f12514p = true;
                        m7587a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f12512n == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.f12514p) {
                        this.f12510f = x;
                        this.f12511m = y;
                        this.f12514p = false;
                        m7586b(this);
                    } else {
                        int iAbs = Math.abs(x - this.f12510f);
                        int i = this.f12507c;
                        if (iAbs > i || Math.abs(y - this.f12511m) > i) {
                            this.f12510f = x;
                            this.f12511m = y;
                            this.f12514p = false;
                            m7586b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f12510f = view.getWidth() / 2;
        this.f12511m = view.getHeight() / 2;
        m7588c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m7587a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
