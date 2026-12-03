package p000;

import android.view.LayoutInflater;

/* JADX INFO: renamed from: w6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0975w6 implements nu1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractActivityC1012x6 f13717a;

    public C0975w6(AbstractActivityC1012x6 abstractActivityC1012x6) {
        this.f13717a = abstractActivityC1012x6;
    }

    @Override // p000.nu1
    /* JADX INFO: renamed from: a */
    public final void mo3882a(AbstractActivityC0619mu abstractActivityC0619mu) {
        AbstractActivityC1012x6 abstractActivityC1012x6 = this.f13717a;
        AbstractC0450i7 abstractC0450i7M8477p = abstractActivityC1012x6.m8477p();
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) abstractC0450i7M8477p;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(layoutInflaterFactory2C0752q7.f10779q);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(layoutInflaterFactory2C0752q7);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        ((ev1) abstractActivityC1012x6.f8038d.f3683c).m2839l("androidx:appcompat");
        abstractC0450i7M8477p.mo3979b();
    }
}
