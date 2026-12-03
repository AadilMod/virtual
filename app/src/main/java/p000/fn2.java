package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class fn2 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f4073a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4074b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gn2 f4075c;

    public fn2(gn2 gn2Var, ViewGroup.LayoutParams layoutParams, int i) {
        this.f4075c = gn2Var;
        this.f4073a = layoutParams;
        this.f4074b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gn2 gn2Var = this.f4075c;
        C0777qv c0777qv = gn2Var.f4600f;
        View view = gn2Var.f4599e;
        AbstractC0071bi abstractC0071bi = (AbstractC0071bi) c0777qv.f11180b;
        if (abstractC0071bi.mo1050b() != null) {
            abstractC0071bi.mo1050b().onClick(view);
        }
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        int i = this.f4074b;
        ViewGroup.LayoutParams layoutParams = this.f4073a;
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }
}
