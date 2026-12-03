package p000;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class nl1 implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ol1 f8526a;

    public nl1(ol1 ol1Var) {
        this.f8526a = ol1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f8526a.mo4630c();
    }
}
