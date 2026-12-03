package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: hp */
/* JADX INFO: loaded from: classes.dex */
public final class C0431hp extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0467ip f5117b;

    public /* synthetic */ C0431hp(C0467ip c0467ip, int i) {
        this.f5116a = i;
        this.f5117b = c0467ip;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f5116a) {
            case 1:
                super.onAnimationEnd(animator);
                C0467ip c0467ip = this.f5117b;
                c0467ip.mo4183c();
                C0985wg c0985wg = c0467ip.f5709p;
                if (c0985wg != null) {
                    c0985wg.m8258a((a51) c0467ip.f10621a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f5116a) {
            case 0:
                super.onAnimationRepeat(animator);
                C0467ip c0467ip = this.f5117b;
                c0467ip.f5706m = (c0467ip.f5706m + 4) % c0467ip.f5705f.f14951e.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
