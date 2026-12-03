package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class nj0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f8495a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oj0 f8496b;

    public nj0(oj0 oj0Var) {
        this.f8496b = oj0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f8495a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f8495a) {
            this.f8495a = false;
            return;
        }
        oj0 oj0Var = this.f8496b;
        if (((Float) oj0Var.f9078z.getAnimatedValue()).floatValue() == 0.0f) {
            oj0Var.f9051A = 0;
            oj0Var.m5880e(0);
        } else {
            oj0Var.f9051A = 2;
            oj0Var.f9071s.invalidate();
        }
    }
}
