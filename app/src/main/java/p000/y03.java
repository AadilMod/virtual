package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class y03 extends AnimatorListenerAdapter implements ns2 {

    /* JADX INFO: renamed from: a */
    public final View f14650a;

    /* JADX INFO: renamed from: b */
    public final int f14651b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f14652c;

    /* JADX INFO: renamed from: e */
    public boolean f14654e;

    /* JADX INFO: renamed from: f */
    public boolean f14655f = false;

    /* JADX INFO: renamed from: d */
    public final boolean f14653d = true;

    public y03(View view, int i) {
        this.f14650a = view;
        this.f14651b = i;
        this.f14652c = (ViewGroup) view.getParent();
        m8709g(true);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: b */
    public final void mo1404b() {
        m8709g(false);
        if (this.f14655f) {
            return;
        }
        l03.m4912b(this.f14650a, this.f14651b);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: c */
    public final void mo1405c() {
        m8709g(true);
        if (this.f14655f) {
            return;
        }
        l03.m4912b(this.f14650a, 0);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: d */
    public final void mo1406d(os2 os2Var) {
        os2Var.mo6331y(this);
    }

    /* JADX INFO: renamed from: g */
    public final void m8709g(boolean z) {
        ViewGroup viewGroup;
        if (!this.f14653d || this.f14654e == z || (viewGroup = this.f14652c) == null) {
            return;
        }
        this.f14654e = z;
        by0.m1259z(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f14655f = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        if (!this.f14655f) {
            l03.m4912b(this.f14650a, this.f14651b);
            ViewGroup viewGroup = this.f14652c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m8709g(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            l03.m4912b(this.f14650a, 0);
            ViewGroup viewGroup = this.f14652c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f14655f) {
            l03.m4912b(this.f14650a, this.f14651b);
            ViewGroup viewGroup = this.f14652c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m8709g(false);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: a */
    public final void mo1403a(os2 os2Var) {
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: f */
    public final void mo1408f(os2 os2Var) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
