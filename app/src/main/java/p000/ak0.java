package p000;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class ak0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f296c;

    public /* synthetic */ ak0(int i, Object obj, Object obj2) {
        this.f294a = i;
        this.f295b = obj;
        this.f296c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f294a;
        Object obj = this.f296c;
        Object obj2 = this.f295b;
        switch (i) {
            case 0:
                super.onAnimationEnd(animator);
                ((ViewGroup) obj2).animate().translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(((Application) obj).getResources().getInteger(R.integer.config_longAnimTime)).setListener(null);
                break;
            case 1:
                View view = (View) obj2;
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) obj;
                hideBottomViewOnScrollBehavior.f1976k = null;
                if (hideBottomViewOnScrollBehavior.f1975j == 1 && view.getVisibility() == 0) {
                    view.setVisibility(4);
                    break;
                }
                break;
            case 2:
                View view2 = (View) obj2;
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) obj;
                hideViewOnScrollBehavior.f1989k = null;
                if (hideViewOnScrollBehavior.f1988j == 1 && view2.getVisibility() == 0) {
                    view2.setVisibility(4);
                    break;
                }
                break;
            case 3:
                ((C0942va) obj2).remove(animator);
                ((os2) obj).f9952u.remove(animator);
                break;
            default:
                d23 d23Var = (d23) obj2;
                d23Var.f2835a.mo887e(1.0f);
                y13.m8710f((View) obj, d23Var);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f294a) {
            case 3:
                ((os2) this.f296c).f9952u.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ak0(int i, Object obj, Object obj2, boolean z) {
        this.f294a = i;
        this.f296c = obj;
        this.f295b = obj2;
    }
}
