package p000;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class vz2 extends u42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13657a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13658b;

    public /* synthetic */ vz2(Object obj, int i) {
        this.f13657a = i;
        this.f13658b = obj;
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: a */
    public final void mo4380a() {
        int i = this.f13657a;
        Object obj = this.f13658b;
        switch (i) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                viewPager2.f865e = true;
                viewPager2.f872r.f13325l = true;
                break;
            default:
                ((if2) obj).m4076o0();
                break;
        }
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: b */
    public final void mo4381b(int i, Object obj, int i2) {
        mo4380a();
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: c */
    public final void mo4382c(int i, int i2) {
        mo4380a();
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: d */
    public final void mo4383d(int i, int i2) {
        mo4380a();
    }

    @Override // p000.u42
    /* JADX INFO: renamed from: e */
    public final void mo4384e(int i, int i2) {
        mo4380a();
    }
}
