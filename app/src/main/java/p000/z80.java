package p000;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class z80 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ b90 f15297a;

    public z80(b90 b90Var) {
        this.f15297a = b90Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        b90 b90Var = this.f15297a;
        Dialog dialog = b90Var.f1206n0;
        if (dialog != null) {
            b90Var.onDismiss(dialog);
        }
    }
}
