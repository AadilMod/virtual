package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: renamed from: ah */
/* JADX INFO: loaded from: classes.dex */
public final class C0018ah extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f271a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0459ih f272b;

    public /* synthetic */ C0018ah(AbstractC0459ih abstractC0459ih, int i) {
        this.f271a = i;
        this.f272b = abstractC0459ih;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f271a;
        AbstractC0459ih abstractC0459ih = this.f272b;
        switch (i) {
            case 0:
                abstractC0459ih.m4100b();
                break;
            case 1:
                abstractC0459ih.m4101c();
                break;
            case 2:
                abstractC0459ih.m4100b();
                break;
            default:
                abstractC0459ih.m4101c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.f271a;
        AbstractC0459ih abstractC0459ih = this.f272b;
        switch (i) {
            case 1:
                SnackbarContentLayout snackbarContentLayout = abstractC0459ih.f5545j;
                int i2 = abstractC0459ih.f5538c;
                int i3 = abstractC0459ih.f5536a;
                int i4 = i2 - i3;
                snackbarContentLayout.f2156a.setAlpha(0.0f);
                long j = i3;
                ViewPropertyAnimator duration = snackbarContentLayout.f2156a.animate().alpha(1.0f).setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.f2159d;
                long j2 = i4;
                duration.setInterpolator(timeInterpolator).setStartDelay(j2).start();
                if (snackbarContentLayout.f2157b.getVisibility() == 0) {
                    snackbarContentLayout.f2157b.setAlpha(0.0f);
                    snackbarContentLayout.f2157b.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j2).start();
                }
                break;
            case 2:
                SnackbarContentLayout snackbarContentLayout2 = abstractC0459ih.f5545j;
                int i5 = abstractC0459ih.f5537b;
                snackbarContentLayout2.f2156a.setAlpha(1.0f);
                long j3 = i5;
                ViewPropertyAnimator duration2 = snackbarContentLayout2.f2156a.animate().alpha(0.0f).setDuration(j3);
                TimeInterpolator timeInterpolator2 = snackbarContentLayout2.f2159d;
                duration2.setInterpolator(timeInterpolator2).setStartDelay(0L).start();
                if (snackbarContentLayout2.f2157b.getVisibility() == 0) {
                    snackbarContentLayout2.f2157b.setAlpha(1.0f);
                    snackbarContentLayout2.f2157b.animate().alpha(0.0f).setDuration(j3).setInterpolator(timeInterpolator2).setStartDelay(0L).start();
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ C0018ah(AbstractC0459ih abstractC0459ih, int i, int i2) {
        this.f271a = i2;
        this.f272b = abstractC0459ih;
    }
}
