package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class e50 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3336a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ q52 f3337b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f3338c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewPropertyAnimator f3339d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ j50 f3340e;

    public e50(j50 j50Var, q52 q52Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f3340e = j50Var;
        this.f3337b = q52Var;
        this.f3339d = viewPropertyAnimator;
        this.f3338c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f3336a) {
            case 1:
                this.f3338c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f3336a;
        q52 q52Var = this.f3337b;
        j50 j50Var = this.f3340e;
        ViewPropertyAnimator viewPropertyAnimator = this.f3339d;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.f3338c.setAlpha(1.0f);
                j50Var.m8475c(q52Var);
                j50Var.f6016q.remove(q52Var);
                j50Var.m4376i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                j50Var.m8475c(q52Var);
                j50Var.f6014o.remove(q52Var);
                j50Var.m4376i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f3336a) {
            case 0:
                this.f3340e.getClass();
                break;
            default:
                this.f3340e.getClass();
                break;
        }
    }

    public e50(j50 j50Var, q52 q52Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3340e = j50Var;
        this.f3337b = q52Var;
        this.f3338c = view;
        this.f3339d = viewPropertyAnimator;
    }
}
