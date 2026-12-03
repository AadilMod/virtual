package p000;

import android.view.ViewGroup;

/* JADX INFO: renamed from: j7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0485j7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C0752q7 f6041b;

    public /* synthetic */ RunnableC0485j7(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7, int i) {
        this.f6040a = i;
        this.f6041b = layoutInflaterFactory2C0752q7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.f6040a;
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f6041b;
        switch (i) {
            case 0:
                if ((layoutInflaterFactory2C0752q7.f10770e0 & 1) != 0) {
                    layoutInflaterFactory2C0752q7.m6675t(0);
                }
                if ((layoutInflaterFactory2C0752q7.f10770e0 & 4096) != 0) {
                    layoutInflaterFactory2C0752q7.m6675t(108);
                }
                layoutInflaterFactory2C0752q7.f10769d0 = false;
                layoutInflaterFactory2C0752q7.f10770e0 = 0;
                break;
            default:
                layoutInflaterFactory2C0752q7.f10741B.showAtLocation(layoutInflaterFactory2C0752q7.f10740A, 55, 0, 0);
                e03 e03Var = layoutInflaterFactory2C0752q7.f10743D;
                if (e03Var != null) {
                    e03Var.m2489b();
                }
                if (layoutInflaterFactory2C0752q7.f10745F && (viewGroup = layoutInflaterFactory2C0752q7.f10746G) != null && viewGroup.isLaidOut()) {
                    layoutInflaterFactory2C0752q7.f10740A.setAlpha(0.0f);
                    e03 e03VarM3201a = fz2.m3201a(layoutInflaterFactory2C0752q7.f10740A);
                    e03VarM3201a.m2488a(1.0f);
                    layoutInflaterFactory2C0752q7.f10743D = e03VarM3201a;
                    e03VarM3201a.m2491d(new C0522k7(this, 0));
                } else {
                    layoutInflaterFactory2C0752q7.f10740A.setAlpha(1.0f);
                    layoutInflaterFactory2C0752q7.f10740A.setVisibility(0);
                }
                break;
        }
    }
}
