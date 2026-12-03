package p000;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class fl1 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, rl1 {

    /* JADX INFO: renamed from: a */
    public im2 f4026a;

    /* JADX INFO: renamed from: b */
    public DialogInterfaceC0787r4 f4027b;

    /* JADX INFO: renamed from: c */
    public td1 f4028c;

    @Override // p000.rl1
    /* JADX INFO: renamed from: f */
    public final void mo3093f(el1 el1Var, boolean z) {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4;
        if ((z || el1Var == this.f4026a) && (dialogInterfaceC0787r4 = this.f4027b) != null) {
            dialogInterfaceC0787r4.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        im2 im2Var = this.f4026a;
        td1 td1Var = this.f4028c;
        if (td1Var.f12352f == null) {
            td1Var.f12352f = new sd1(td1Var);
        }
        im2Var.m2772q(td1Var.f12352f.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f4028c.mo5128f(this.f4026a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        im2 im2Var = this.f4026a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f4027b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f4027b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                im2Var.m2758c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return im2Var.performShortcut(i, keyEvent, 0);
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: v */
    public final boolean mo3094v(el1 el1Var) {
        return false;
    }
}
