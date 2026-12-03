package p000;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.aadil.virtual.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: mj */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC0608mj extends AbstractDialogC0827s7 {

    /* JADX INFO: renamed from: m */
    public BottomSheetBehavior f7830m;

    /* JADX INFO: renamed from: n */
    public FrameLayout f7831n;

    /* JADX INFO: renamed from: o */
    public CoordinatorLayout f7832o;

    /* JADX INFO: renamed from: p */
    public FrameLayout f7833p;

    /* JADX INFO: renamed from: q */
    public boolean f7834q;

    /* JADX INFO: renamed from: r */
    public boolean f7835r;

    /* JADX INFO: renamed from: s */
    public boolean f7836s;

    /* JADX INFO: renamed from: t */
    public C0571lj f7837t;

    /* JADX INFO: renamed from: u */
    public boolean f7838u;

    /* JADX INFO: renamed from: v */
    public s31 f7839v;

    /* JADX INFO: renamed from: w */
    public C0534kj f7840w;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f7830m == null) {
            m5352g();
        }
        super.cancel();
    }

    /* JADX INFO: renamed from: g */
    public final void m5352g() {
        if (this.f7831n == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f7831n = frameLayout;
            this.f7832o = (CoordinatorLayout) this.f7831n.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f7831n.findViewById(R.id.design_bottom_sheet);
            this.f7833p = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorM1542B = BottomSheetBehavior.m1542B(frameLayout2);
            this.f7830m = bottomSheetBehaviorM1542B;
            C0534kj c0534kj = this.f7840w;
            ArrayList arrayList = bottomSheetBehaviorM1542B.f2027a0;
            if (!arrayList.contains(c0534kj)) {
                arrayList.add(c0534kj);
            }
            this.f7830m.m1549I(this.f7834q);
            this.f7839v = new s31(this.f7830m, this.f7833p);
        }
    }

    /* JADX INFO: renamed from: h */
    public final FrameLayout m5353h(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m5352g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f7831n.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f7838u) {
            FrameLayout frameLayout = this.f7831n;
            my0 my0Var = new my0(this, 10);
            WeakHashMap weakHashMap = fz2.f4305a;
            xy2.m8701c(frameLayout, my0Var);
        }
        this.f7833p.removeAllViews();
        FrameLayout frameLayout2 = this.f7833p;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new ViewOnClickListenerC0004a3(this, 2));
        fz2.m3213m(this.f7833p, new C0312eh(this, 1));
        this.f7833p.setOnTouchListener(new ViewOnTouchListenerC0386gh(1));
        return this.f7831n;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (this.f7838u) {
                if (Color.alpha(Build.VERSION.SDK_INT < 35 ? window.getNavigationBarColor() : 0) < 255) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.f7831n;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.f7832o;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            mb1.m5316x(window, !z);
            C0571lj c0571lj = this.f7837t;
            if (c0571lj != null) {
                c0571lj.m5084e(window);
            }
        }
        s31 s31Var = this.f7839v;
        if (s31Var == null) {
            return;
        }
        View view = (View) s31Var.f11803d;
        boolean z2 = this.f7834q;
        ej1 ej1Var = (ej1) s31Var.f11801b;
        if (z2) {
            if (ej1Var != null) {
                ej1Var.m2739b((dj1) s31Var.f11802c, view, false);
            }
        } else if (ej1Var != null) {
            ej1Var.m2740c(view);
        }
    }

    @Override // p000.AbstractDialogC0827s7, p000.DialogC0738pu, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(0);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ej1 ej1Var;
        C0571lj c0571lj = this.f7837t;
        if (c0571lj != null) {
            c0571lj.m5084e(null);
        }
        s31 s31Var = this.f7839v;
        if (s31Var == null || (ej1Var = (ej1) s31Var.f11801b) == null) {
            return;
        }
        ej1Var.m2740c((View) s31Var.f11803d);
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f7830m;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f2015P != 5) {
            return;
        }
        bottomSheetBehavior.m1551K(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        s31 s31Var;
        super.setCancelable(z);
        if (this.f7834q != z) {
            this.f7834q = z;
            BottomSheetBehavior bottomSheetBehavior = this.f7830m;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m1549I(z);
            }
            if (getWindow() == null || (s31Var = this.f7839v) == null) {
                return;
            }
            View view = (View) s31Var.f11803d;
            boolean z2 = this.f7834q;
            ej1 ej1Var = (ej1) s31Var.f11801b;
            if (z2) {
                if (ej1Var != null) {
                    ej1Var.m2739b((dj1) s31Var.f11802c, view, false);
                }
            } else if (ej1Var != null) {
                ej1Var.m2740c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f7834q) {
            this.f7834q = true;
        }
        this.f7835r = z;
        this.f7836s = true;
    }

    @Override // p000.AbstractDialogC0827s7, p000.DialogC0738pu, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(m5353h(view, 0, null));
    }

    @Override // p000.AbstractDialogC0827s7, p000.DialogC0738pu, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(m5353h(null, i, null));
    }

    @Override // p000.AbstractDialogC0827s7, p000.DialogC0738pu, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m5353h(view, 0, layoutParams));
    }
}
