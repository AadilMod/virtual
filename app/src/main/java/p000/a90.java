package p000;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a90 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ds0 f112m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ b90 f113n;

    public a90(b90 b90Var, ds0 ds0Var) {
        this.f113n = b90Var;
        this.f112m = ds0Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: A */
    public final boolean mo114A() {
        return this.f112m.mo114A() || this.f113n.f1210r0;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: z */
    public final View mo115z(int i) {
        ds0 ds0Var = this.f112m;
        if (ds0Var.mo114A()) {
            return ds0Var.mo115z(i);
        }
        Dialog dialog = this.f113n.f1206n0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }
}
