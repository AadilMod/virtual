package p000;

import android.animation.Animator;
import android.graphics.Matrix;
import com.jsibbold.zoomage.ZoomageView;

/* JADX INFO: renamed from: mp */
/* JADX INFO: loaded from: classes.dex */
public final class C0614mp implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7961b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7962c;

    public /* synthetic */ C0614mp(int i, Object obj, Object obj2) {
        this.f7960a = i;
        this.f7962c = obj;
        this.f7961b = obj2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.f7960a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f7960a) {
            case 0:
                break;
            default:
                ((ZoomageView) this.f7962c).setImageMatrix((Matrix) this.f7961b);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f7960a) {
            case 0:
                C0696op c0696op = (C0696op) this.f7962c;
                C0651np c0651np = (C0651np) this.f7961b;
                c0696op.m6281a(1.0f, c0651np, true);
                c0651np.f8620k = c0651np.f8614e;
                c0651np.f8621l = c0651np.f8615f;
                c0651np.f8622m = c0651np.f8616g;
                c0651np.m5665a((c0651np.f8619j + 1) % c0651np.f8618i.length);
                if (!c0696op.f9900f) {
                    c0696op.f9899e += 1.0f;
                } else {
                    c0696op.f9900f = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    if (c0651np.f8623n) {
                        c0651np.f8623n = false;
                    }
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f7960a) {
            case 0:
                ((C0696op) this.f7962c).f9899e = 0.0f;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m5395a(Animator animator) {
    }

    /* JADX INFO: renamed from: b */
    private final void m5396b(Animator animator) {
    }

    /* JADX INFO: renamed from: c */
    private final void m5397c(Animator animator) {
    }

    /* JADX INFO: renamed from: d */
    private final void m5398d(Animator animator) {
    }

    /* JADX INFO: renamed from: e */
    private final void m5399e(Animator animator) {
    }
}
