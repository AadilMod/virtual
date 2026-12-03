package p000;

import android.os.SystemClock;

/* JADX INFO: renamed from: vg */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0948vg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1022xg f13360b;

    public /* synthetic */ RunnableC0948vg(AbstractC1022xg abstractC1022xg, int i) {
        this.f13359a = i;
        this.f13360b = abstractC1022xg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13359a;
        AbstractC1022xg abstractC1022xg = this.f13360b;
        switch (i) {
            case 0:
                if (abstractC1022xg.f14382d > 0) {
                    abstractC1022xg.f14383e = SystemClock.uptimeMillis();
                }
                abstractC1022xg.setVisibility(0);
                break;
            default:
                ((rc0) abstractC1022xg.getCurrentDrawable()).m6947d(false, false, true);
                if ((abstractC1022xg.getProgressDrawable() == null || !abstractC1022xg.getProgressDrawable().isVisible()) && (abstractC1022xg.getIndeterminateDrawable() == null || !abstractC1022xg.getIndeterminateDrawable().isVisible())) {
                    abstractC1022xg.setVisibility(4);
                }
                abstractC1022xg.f14383e = -1L;
                break;
        }
    }
}
