package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class cj0 extends AnimatorListenerAdapter implements ns2 {

    /* JADX INFO: renamed from: a */
    public final View f1713a;

    /* JADX INFO: renamed from: b */
    public boolean f1714b = false;

    public cj0(View view) {
        this.f1713a = view;
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: b */
    public final void mo1404b() {
        View view = this.f1713a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? l03.f7010a.mo7153n(view) : 0.0f));
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: c */
    public final void mo1405c() {
        this.f1713a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        l03.f7010a.mo7154u(this.f1713a, 1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.f1714b;
        View view = this.f1713a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        r03 r03Var = l03.f7010a;
        r03Var.mo7154u(view, 1.0f);
        r03Var.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f1713a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f1714b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: a */
    public final void mo1403a(os2 os2Var) {
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: d */
    public final void mo1406d(os2 os2Var) {
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: e */
    public final void mo1407e(os2 os2Var) {
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: f */
    public final void mo1408f(os2 os2Var) {
    }
}
