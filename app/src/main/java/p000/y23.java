package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y23 {

    /* JADX INFO: renamed from: b */
    public static final y23 f14700b;

    /* JADX INFO: renamed from: a */
    public final v23 f14701a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f14700b = t23.f12214w;
        } else if (i >= 30) {
            f14700b = r23.f11339v;
        } else {
            f14700b = v23.f13123b;
        }
    }

    public y23(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.f14701a = new u23(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.f14701a = new t23(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.f14701a = new s23(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.f14701a = new r23(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f14701a = new q23(this, windowInsets);
        } else if (i >= 28) {
            this.f14701a = new p23(this, windowInsets);
        } else {
            this.f14701a = new o23(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: e */
    public static a61 m8715e(a61 a61Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, a61Var.f76a - i);
        int iMax2 = Math.max(0, a61Var.f77b - i2);
        int iMax3 = Math.max(0, a61Var.f78c - i3);
        int iMax4 = Math.max(0, a61Var.f79d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? a61Var : a61.m96c(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: g */
    public static y23 m8716g(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        y23 y23Var = new y23(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = fz2.f4305a;
            y23 y23VarM8986a = yy2.m8986a(view);
            v23 v23Var = y23Var.f14701a;
            v23Var.mo5536v(y23VarM8986a);
            View rootView = view.getRootView();
            v23Var.mo5524d(rootView);
            v23Var.mo5530o(rootView);
            v23Var.mo5531p();
            v23Var.mo5537x(view.getWindowSystemUiVisibility());
        }
        return y23Var;
    }

    /* JADX INFO: renamed from: a */
    public final int m8717a() {
        return this.f14701a.mo5529m().f79d;
    }

    /* JADX INFO: renamed from: b */
    public final int m8718b() {
        return this.f14701a.mo5529m().f76a;
    }

    /* JADX INFO: renamed from: c */
    public final int m8719c() {
        return this.f14701a.mo5529m().f78c;
    }

    /* JADX INFO: renamed from: d */
    public final int m8720d() {
        return this.f14701a.mo5529m().f77b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y23) {
            return Objects.equals(this.f14701a, ((y23) obj).f14701a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final WindowInsets m8721f() {
        v23 v23Var = this.f14701a;
        if (v23Var instanceof n23) {
            return ((n23) v23Var).f8153c;
        }
        return null;
    }

    public final int hashCode() {
        v23 v23Var = this.f14701a;
        if (v23Var == null) {
            return 0;
        }
        return v23Var.hashCode();
    }

    public y23() {
        this.f14701a = new v23(this);
    }
}
