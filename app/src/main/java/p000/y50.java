package p000;

import android.view.View;
import android.view.animation.Animation;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y50 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ui2 f14734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z50 f14735b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f14736c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ v50 f14737d;

    public y50(ui2 ui2Var, z50 z50Var, View view, v50 v50Var) {
        this.f14734a = ui2Var;
        this.f14735b = z50Var;
        this.f14736c = view;
        this.f14737d = v50Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        z50 z50Var = this.f14735b;
        z50Var.f15252a.post(new RunnableC0563lb(z50Var, this.f14736c, this.f14737d, 7));
        if (at0.m668F(2)) {
            Objects.toString(this.f14734a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
        if (at0.m668F(2)) {
            Objects.toString(this.f14734a);
        }
    }
}
