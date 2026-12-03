package p000;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class y80 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ b90 f14785a;

    public y80(b90 b90Var) {
        this.f14785a = b90Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        b90 b90Var = this.f14785a;
        Dialog dialog = b90Var.f1206n0;
        if (dialog != null) {
            b90Var.onCancel(dialog);
        }
    }
}
