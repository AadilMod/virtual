package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class g50 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4365a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h50 f4366b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f4367c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ View f4368d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ j50 f4369e;

    public /* synthetic */ g50(j50 j50Var, h50 h50Var, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.f4365a = i;
        this.f4369e = j50Var;
        this.f4366b = h50Var;
        this.f4367c = viewPropertyAnimator;
        this.f4368d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f4365a;
        h50 h50Var = this.f4366b;
        j50 j50Var = this.f4369e;
        View view = this.f4368d;
        ViewPropertyAnimator viewPropertyAnimator = this.f4367c;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                j50Var.m8475c(h50Var.f4832a);
                j50Var.f6017r.remove(h50Var.f4832a);
                j50Var.m4376i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                j50Var.m8475c(h50Var.f4833b);
                j50Var.f6017r.remove(h50Var.f4833b);
                j50Var.m4376i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f4365a) {
            case 0:
                this.f4369e.getClass();
                break;
            default:
                this.f4369e.getClass();
                break;
        }
    }
}
