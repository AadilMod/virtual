package p000;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class hn2 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5094a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SwipeRefreshLayout f5095b;

    public /* synthetic */ hn2(SwipeRefreshLayout swipeRefreshLayout, int i) {
        this.f5094a = i;
        this.f5095b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ln2 ln2Var;
        int i = this.f5094a;
        SwipeRefreshLayout swipeRefreshLayout = this.f5095b;
        switch (i) {
            case 0:
                if (!swipeRefreshLayout.f842c) {
                    swipeRefreshLayout.m581l();
                } else {
                    swipeRefreshLayout.f829F.setAlpha(255);
                    swipeRefreshLayout.f829F.start();
                    if (swipeRefreshLayout.f834K && (ln2Var = swipeRefreshLayout.f841b) != null) {
                        ln2Var.mo4112b();
                    }
                    swipeRefreshLayout.f853t = swipeRefreshLayout.f859z.getTop();
                }
                break;
            default:
                in2 in2Var = new in2(swipeRefreshLayout, 1);
                swipeRefreshLayout.f831H = in2Var;
                in2Var.setDuration(150L);
                C0357fp c0357fp = swipeRefreshLayout.f859z;
                c0357fp.f4084a = null;
                c0357fp.clearAnimation();
                swipeRefreshLayout.f859z.startAnimation(swipeRefreshLayout.f831H);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i = this.f5094a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i = this.f5094a;
    }

    /* JADX INFO: renamed from: a */
    private final void m3792a(Animation animation) {
    }

    /* JADX INFO: renamed from: b */
    private final void m3793b(Animation animation) {
    }

    /* JADX INFO: renamed from: c */
    private final void m3794c(Animation animation) {
    }

    /* JADX INFO: renamed from: d */
    private final void m3795d(Animation animation) {
    }
}
