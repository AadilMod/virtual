package p000;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class pg0 extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public Dialog f10310a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f10311b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f10312c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f10311b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f10310a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f10312c == null) {
            Activity activity = getActivity();
            do0.m2306i(activity);
            this.f10312c = new AlertDialog.Builder(activity).create();
        }
        return this.f10312c;
    }
}
