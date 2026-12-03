package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x50 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z50 f14243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f14244b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f14245c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ui2 f14246d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ v50 f14247e;

    public x50(z50 z50Var, View view, boolean z, ui2 ui2Var, v50 v50Var) {
        this.f14243a = z50Var;
        this.f14244b = view;
        this.f14245c = z;
        this.f14246d = ui2Var;
        this.f14247e = v50Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.f14243a.f15252a;
        View view = this.f14244b;
        viewGroup.endViewTransition(view);
        boolean z = this.f14245c;
        ui2 ui2Var = this.f14246d;
        if (z) {
            int i = ui2Var.f12812a;
            view.getClass();
            hl0.m3736a(view, i);
        }
        this.f14247e.m6621e();
        if (at0.m668F(2)) {
            Objects.toString(ui2Var);
        }
    }
}
