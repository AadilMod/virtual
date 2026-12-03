package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: jp */
/* JADX INFO: loaded from: classes.dex */
public final class C0503jp extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6301a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0540kp f6302b;

    public /* synthetic */ C0503jp(C0540kp c0540kp, int i) {
        this.f6301a = i;
        this.f6302b = c0540kp;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f6301a) {
            case 1:
                super.onAnimationEnd(animator);
                C0540kp c0540kp = this.f6302b;
                c0540kp.mo4183c();
                C0985wg c0985wg = c0540kp.f6887p;
                if (c0985wg != null) {
                    c0985wg.m8258a((a51) c0540kp.f10621a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f6301a) {
            case 0:
                super.onAnimationRepeat(animator);
                C0540kp c0540kp = this.f6302b;
                c0540kp.f6884m = (c0540kp.f6884m + C0540kp.f6876r.length) % c0540kp.f6883f.f14951e.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
