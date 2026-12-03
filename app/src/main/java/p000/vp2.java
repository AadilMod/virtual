package p000;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class vp2 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ f40 f13493i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xp2 f13494j;

    public vp2(xp2 xp2Var, f40 f40Var) {
        this.f13494j = xp2Var;
        this.f13493i = f40Var;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: s */
    public final void mo6918s(int i) {
        this.f13494j.f14554n = true;
        this.f13493i.mo2970q(i);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: t */
    public final void mo6919t(Typeface typeface) {
        xp2 xp2Var = this.f13494j;
        Typeface typefaceCreate = Typeface.create(typeface, xp2Var.f14544d);
        xp2Var.f14556p = typefaceCreate;
        xp2Var.f14554n = true;
        this.f13493i.mo2971r(typefaceCreate, false);
    }
}
