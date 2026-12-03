package p000;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class dn2 extends ay0 {

    /* JADX INFO: renamed from: m */
    public int f3063m;

    /* JADX INFO: renamed from: n */
    public int f3064n = -1;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ SwipeDismissBehavior f3065o;

    public dn2(SwipeDismissBehavior swipeDismissBehavior) {
        this.f3065o = swipeDismissBehavior;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: C */
    public final void mo760C(View view, int i) {
        this.f3064n = i;
        this.f3063m = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f3065o;
            swipeDismissBehavior.f1995d = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f1995d = false;
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: D */
    public final void mo761D(int i) {
        w73 w73Var = this.f3065o.f1993b;
        if (w73Var != null) {
            C0349fh c0349fh = ((AbstractC0459ih) w73Var.f13766a).f5555t;
            if (i == 0) {
                if2.m4024P().m4064h0(c0349fh);
            } else if (i == 1 || i == 2) {
                if2.m4024P().m4054c0(c0349fh);
            }
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: E */
    public final void mo762E(View view, int i, int i2) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f3065o;
        float f = width * swipeDismissBehavior.f1997f;
        float width2 = view.getWidth() * swipeDismissBehavior.f1998g;
        float fAbs = Math.abs(i - this.f3063m);
        if (fAbs <= f) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    @Override // p000.ay0
    /* JADX INFO: renamed from: F */
    public final void mo763F(View view, float f, float f2) {
        int i;
        int left;
        int i2;
        w73 w73Var;
        this.f3064n = -1;
        int width = view.getWidth();
        boolean z = false;
        SwipeDismissBehavior swipeDismissBehavior = this.f3065o;
        int i3 = 1;
        if (f != 0.0f) {
            boolean z2 = view.getLayoutDirection() == 1;
            int i4 = swipeDismissBehavior.f1996e;
            if (i4 != 2 && (i4 != 0 ? i4 != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                i = this.f3063m;
            } else {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.f3063m;
                    if (left < i2) {
                        i = this.f3063m - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.f3063m - width;
                }
                z = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.f3063m) >= Math.round(view.getWidth() * 0.5f)) {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.f3063m;
                    if (left < i2) {
                        i = this.f3063m - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.f3063m - width;
                }
                z = true;
            } else {
                i = this.f3063m;
            }
        }
        if (swipeDismissBehavior.f1992a.m4313n(i, view.getTop())) {
            view.postOnAnimation(new r71(i3, swipeDismissBehavior, view, z));
        } else {
            if (!z || (w73Var = swipeDismissBehavior.f1993b) == null) {
                return;
            }
            w73Var.m8166u(view);
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: T */
    public final boolean mo774T(View view, int i) {
        int i2 = this.f3064n;
        return (i2 == -1 || i2 == i) && this.f3065o.mo1540v(view);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: d */
    public final int mo775d(View view, int i) {
        int width;
        int width2;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = this.f3065o.f1996e;
        if (i2 == 0) {
            width = this.f3063m;
            if (z) {
                width -= view.getWidth();
                width2 = this.f3063m;
            } else {
                width2 = view.getWidth() + width;
            }
        } else {
            int i3 = this.f3063m;
            if (i2 != 1) {
                width = i3 - view.getWidth();
                width2 = this.f3063m + view.getWidth();
            } else if (z) {
                width2 = view.getWidth() + i3;
                width = i3;
            } else {
                width = i3 - view.getWidth();
                width2 = this.f3063m;
            }
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: e */
    public final int mo776e(View view, int i) {
        return view.getTop();
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: o */
    public final int mo778o(View view) {
        return view.getWidth();
    }
}
