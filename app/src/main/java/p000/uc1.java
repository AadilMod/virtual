package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class uc1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vc1 f12742b;

    public /* synthetic */ uc1(vc1 vc1Var, int i) {
        this.f12741a = i;
        this.f12742b = vc1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f12741a) {
            case 1:
                super.onAnimationEnd(animator);
                vc1 vc1Var = this.f12742b;
                vc1Var.mo4183c();
                C0985wg c0985wg = vc1Var.f13291p;
                if (c0985wg != null) {
                    c0985wg.m8258a((a51) vc1Var.f10621a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f12741a) {
            case 0:
                super.onAnimationRepeat(animator);
                vc1 vc1Var = this.f12742b;
                vc1Var.f13288m = (vc1Var.f13288m + 1) % vc1Var.f13287f.f14951e.length;
                vc1Var.f13289n = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
