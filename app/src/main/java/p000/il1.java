package p000;

import android.view.ActionProvider;

/* JADX INFO: loaded from: classes.dex */
public final class il1 implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a */
    public w73 f5654a;

    /* JADX INFO: renamed from: b */
    public final ActionProvider f5655b;

    public il1(ll1 ll1Var, ActionProvider actionProvider) {
        this.f5655b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        w73 w73Var = this.f5654a;
        if (w73Var != null) {
            el1 el1Var = ((hl1) w73Var.f13766a).f5053t;
            el1Var.f3556n = true;
            el1Var.m2771p(true);
        }
    }
}
