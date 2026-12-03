package p000;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public class xm2 extends b90 {

    /* JADX INFO: renamed from: s0 */
    public Dialog f14510s0;

    /* JADX INFO: renamed from: t0 */
    public DialogInterface.OnCancelListener f14511t0;

    /* JADX INFO: renamed from: u0 */
    public AlertDialog f14512u0;

    @Override // p000.b90
    /* JADX INFO: renamed from: W */
    public final Dialog mo994W() {
        Dialog dialog = this.f14510s0;
        if (dialog != null) {
            return dialog;
        }
        this.f1202j0 = false;
        if (this.f14512u0 == null) {
            Context contextM3854o = m3854o();
            do0.m2306i(contextM3854o);
            this.f14512u0 = new AlertDialog.Builder(contextM3854o).create();
        }
        return this.f14512u0;
    }

    @Override // p000.b90, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f14511t0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
