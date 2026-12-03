package p000;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: renamed from: j8 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0486j8 implements InterfaceC0716p8, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public DialogInterfaceC0787r4 f6057a;

    /* JADX INFO: renamed from: b */
    public C0523k8 f6058b;

    /* JADX INFO: renamed from: c */
    public CharSequence f6059c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0754q8 f6060d;

    public DialogInterfaceOnClickListenerC0486j8(C0754q8 c0754q8) {
        this.f6060d = c0754q8;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: a */
    public final boolean mo4399a() {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4 = this.f6057a;
        if (dialogInterfaceC0787r4 != null) {
            return dialogInterfaceC0787r4.isShowing();
        }
        return false;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: b */
    public final int mo4400b() {
        return 0;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: d */
    public final Drawable mo4401d() {
        return null;
    }

    @Override // p000.InterfaceC0716p8
    public final void dismiss() {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4 = this.f6057a;
        if (dialogInterfaceC0787r4 != null) {
            dialogInterfaceC0787r4.dismiss();
            this.f6057a = null;
        }
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: f */
    public final void mo4402f(CharSequence charSequence) {
        this.f6059c = charSequence;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: g */
    public final void mo4403g(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: j */
    public final void mo4404j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: k */
    public final void mo4405k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: l */
    public final void mo4406l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: m */
    public final void mo4407m(int i, int i2) {
        if (this.f6058b == null) {
            return;
        }
        C0754q8 c0754q8 = this.f6060d;
        ug1 ug1Var = new ug1(c0754q8.getPopupContext());
        C0630n4 c0630n4 = (C0630n4) ug1Var.f12786c;
        CharSequence charSequence = this.f6059c;
        if (charSequence != null) {
            c0630n4.f8191d = charSequence;
        }
        C0523k8 c0523k8 = this.f6058b;
        int selectedItemPosition = c0754q8.getSelectedItemPosition();
        c0630n4.f8195h = c0523k8;
        c0630n4.f8196i = this;
        c0630n4.f8199l = selectedItemPosition;
        c0630n4.f8198k = true;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = ug1Var.mo232d();
        this.f6057a = dialogInterfaceC0787r4Mo232d;
        AlertController$RecycleListView alertController$RecycleListView = dialogInterfaceC0787r4Mo232d.f11357m.f10667e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.f6057a.show();
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: n */
    public final int mo4408n() {
        return 0;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: o */
    public final CharSequence mo4409o() {
        return this.f6059c;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C0754q8 c0754q8 = this.f6060d;
        c0754q8.setSelection(i);
        if (c0754q8.getOnItemClickListener() != null) {
            c0754q8.performItemClick(null, i, this.f6058b.getItemId(i));
        }
        dismiss();
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: p */
    public final void mo4410p(ListAdapter listAdapter) {
        this.f6058b = (C0523k8) listAdapter;
    }
}
