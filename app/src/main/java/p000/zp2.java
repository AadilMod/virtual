package p000;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class zp2 extends f40 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ aq2 f15693s;

    public zp2(aq2 aq2Var) {
        this.f15693s = aq2Var;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: q */
    public final void mo2970q(int i) {
        aq2 aq2Var = this.f15693s;
        aq2Var.f933e = true;
        C1095zf c1095zf = (C1095zf) aq2Var.f934f.get();
        if (c1095zf != null) {
            c1095zf.invalidateSelf();
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: r */
    public final void mo2971r(Typeface typeface, boolean z) {
        if (z) {
            return;
        }
        aq2 aq2Var = this.f15693s;
        aq2Var.f933e = true;
        C1095zf c1095zf = (C1095zf) aq2Var.f934f.get();
        if (c1095zf != null) {
            c1095zf.invalidateSelf();
        }
    }
}
