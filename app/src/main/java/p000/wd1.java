package p000;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class wd1 extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yd1 f13840a;

    public wd1(yd1 yd1Var) {
        this.f13840a = yd1Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        yd1 yd1Var = this.f13840a;
        if (yd1Var.f14892F.isShowing()) {
            yd1Var.mo5360c();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f13840a.dismiss();
    }
}
