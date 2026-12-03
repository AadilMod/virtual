package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class f50 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q52 f3786a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3787b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f3788c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f3789d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f3790e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ j50 f3791f;

    public f50(j50 j50Var, q52 q52Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3791f = j50Var;
        this.f3786a = q52Var;
        this.f3787b = i;
        this.f3788c = view;
        this.f3789d = i2;
        this.f3790e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.f3787b;
        View view = this.f3788c;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f3789d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3790e.setListener(null);
        j50 j50Var = this.f3791f;
        q52 q52Var = this.f3786a;
        j50Var.m8475c(q52Var);
        j50Var.f6015p.remove(q52Var);
        j50Var.m4376i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f3791f.getClass();
    }
}
