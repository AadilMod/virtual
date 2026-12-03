package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: kq */
/* JADX INFO: loaded from: classes.dex */
public final class C0541kq extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6901a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0578lq f6902b;

    public /* synthetic */ C0541kq(C0578lq c0578lq, int i) {
        this.f6901a = i;
        this.f6902b = c0578lq;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f6901a) {
            case 1:
                this.f6902b.f265b.m9155h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6901a) {
            case 0:
                this.f6902b.f265b.m9155h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
