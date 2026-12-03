package p000;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: c3 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0092c3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1542a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActionBarOverlayLayout f1543b;

    public /* synthetic */ RunnableC0092c3(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.f1542a = i;
        this.f1543b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1542a;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1543b;
        switch (i) {
            case 0:
                actionBarOverlayLayout.m329g();
                actionBarOverlayLayout.f495F = actionBarOverlayLayout.f504d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f496G);
                break;
            default:
                actionBarOverlayLayout.m329g();
                actionBarOverlayLayout.f495F = actionBarOverlayLayout.f504d.animate().translationY(-actionBarOverlayLayout.f504d.getHeight()).setListener(actionBarOverlayLayout.f496G);
                break;
        }
    }
}
