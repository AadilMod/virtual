package p000;

import android.view.View;

/* JADX INFO: renamed from: q9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0755q9 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10811a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogInterfaceC0787r4 f10812b;

    public /* synthetic */ ViewOnClickListenerC0755q9(DialogInterfaceC0787r4 dialogInterfaceC0787r4, int i) {
        this.f10811a = i;
        this.f10812b = dialogInterfaceC0787r4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f10811a;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4 = this.f10812b;
        switch (i) {
            case 0:
                dialogInterfaceC0787r4.dismiss();
                break;
            case 1:
                dialogInterfaceC0787r4.dismiss();
                break;
            default:
                dialogInterfaceC0787r4.dismiss();
                break;
        }
    }
}
