package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class z03 extends AnimatorListenerAdapter implements ns2 {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f15197a;

    /* JADX INFO: renamed from: b */
    public final View f15198b;

    /* JADX INFO: renamed from: c */
    public final View f15199c;

    /* JADX INFO: renamed from: d */
    public boolean f15200d = true;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ dj0 f15201e;

    public z03(dj0 dj0Var, ViewGroup viewGroup, View view, View view2) {
        this.f15201e = dj0Var;
        this.f15197a = viewGroup;
        this.f15198b = view;
        this.f15199c = view2;
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: d */
    public final void mo1406d(os2 os2Var) {
        os2Var.mo6331y(this);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: f */
    public final void mo1408f(os2 os2Var) {
        if (this.f15200d) {
            m8991g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8991g() {
        this.f15199c.setTag(R.id.save_overlay_view, null);
        this.f15197a.getOverlay().remove(this.f15198b);
        this.f15200d = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        m8991g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f15197a.getOverlay().remove(this.f15198b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f15198b;
        if (view.getParent() == null) {
            this.f15197a.getOverlay().add(view);
        } else {
            this.f15201e.mo6316c();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.f15199c;
            View view2 = this.f15198b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f15197a.getOverlay().add(view2);
            this.f15200d = true;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m8991g();
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: b */
    public final void mo1404b() {
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: c */
    public final void mo1405c() {
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: a */
    public final void mo1403a(os2 os2Var) {
    }
}
