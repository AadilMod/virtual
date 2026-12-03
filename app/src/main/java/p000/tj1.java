package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class tj1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f12413a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12414b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ uj1 f12415c;

    public tj1(uj1 uj1Var, boolean z, int i) {
        this.f12415c = uj1Var;
        this.f12413a = z;
        this.f12414b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        uj1 uj1Var = this.f12415c;
        uj1Var.f1716b.setTranslationX(0.0f);
        uj1Var.m7765a(0.0f, this.f12413a, this.f12414b);
    }
}
