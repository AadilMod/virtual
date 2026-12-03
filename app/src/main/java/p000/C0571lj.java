package p000;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: lj */
/* JADX INFO: loaded from: classes.dex */
public final class C0571lj extends AbstractC0425hj {

    /* JADX INFO: renamed from: a */
    public final Boolean f7283a;

    /* JADX INFO: renamed from: b */
    public final y23 f7284b;

    /* JADX INFO: renamed from: c */
    public Window f7285c;

    /* JADX INFO: renamed from: d */
    public boolean f7286d;

    public C0571lj(View view, y23 y23Var) {
        this.f7284b = y23Var;
        sj1 sj1Var = BottomSheetBehavior.m1542B(view).f2044j;
        ColorStateList backgroundTintList = sj1Var != null ? sj1Var.f11998b.f11005c : view.getBackgroundTintList();
        if (backgroundTintList != null) {
            this.f7283a = Boolean.valueOf(ye3.m8847p(backgroundTintList.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListM9292h = zx0.m9292h(view.getBackground());
        Integer numValueOf = colorStateListM9292h != null ? Integer.valueOf(colorStateListM9292h.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.f7283a = Boolean.valueOf(ye3.m8847p(numValueOf.intValue()));
        } else {
            this.f7283a = null;
        }
    }

    @Override // p000.AbstractC0425hj
    /* JADX INFO: renamed from: a */
    public final void mo3722a(View view) {
        m5083d(view);
    }

    @Override // p000.AbstractC0425hj
    /* JADX INFO: renamed from: b */
    public final void mo3723b(View view) {
        m5083d(view);
    }

    @Override // p000.AbstractC0425hj
    /* JADX INFO: renamed from: c */
    public final void mo3724c(View view, int i) {
        m5083d(view);
    }

    /* JADX INFO: renamed from: d */
    public final void m5083d(View view) {
        gf2 a33Var;
        gf2 a33Var2;
        int top = view.getTop();
        y23 y23Var = this.f7284b;
        if (top < y23Var.m8720d()) {
            Window window = this.f7285c;
            if (window != null) {
                Boolean bool = this.f7283a;
                boolean zBooleanValue = bool == null ? this.f7286d : bool.booleanValue();
                wz1 wz1Var = new wz1(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    a33Var2 = new c33(window, wz1Var);
                } else if (i >= 30) {
                    a33Var2 = new b33(window, wz1Var);
                } else {
                    a33Var2 = i >= 26 ? new a33(window, wz1Var) : new z23(window, wz1Var);
                }
                a33Var2.mo888C(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), y23Var.m8720d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.f7285c;
            if (window2 != null) {
                boolean z = this.f7286d;
                wz1 wz1Var2 = new wz1(window2.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    a33Var = new c33(window2, wz1Var2);
                } else if (i2 >= 30) {
                    a33Var = new b33(window2, wz1Var2);
                } else {
                    a33Var = i2 >= 26 ? new a33(window2, wz1Var2) : new z23(window2, wz1Var2);
                }
                a33Var.mo888C(z);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5084e(Window window) {
        gf2 a33Var;
        if (this.f7285c == window) {
            return;
        }
        this.f7285c = window;
        if (window != null) {
            wz1 wz1Var = new wz1(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                a33Var = new c33(window, wz1Var);
            } else if (i >= 30) {
                a33Var = new b33(window, wz1Var);
            } else {
                a33Var = i >= 26 ? new a33(window, wz1Var) : new z23(window, wz1Var);
            }
            this.f7286d = a33Var.mo891s();
        }
    }
}
