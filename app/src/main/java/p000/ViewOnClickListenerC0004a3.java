package p000;

import android.R;
import android.content.res.TypedArray;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: a3 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0004a3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f44b;

    public /* synthetic */ ViewOnClickListenerC0004a3(Object obj, int i) {
        this.f43a = i;
        this.f44b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f43a;
        Object obj = this.f44b;
        switch (i) {
            case 0:
                ((AbstractC0861t3) obj).mo4115a();
                break;
            case 1:
                C0749q4 c0749q4 = (C0749q4) obj;
                c0749q4.f10686x.obtainMessage(1, c0749q4.f10664b).sendToTarget();
                break;
            case 2:
                DialogC0608mj dialogC0608mj = (DialogC0608mj) obj;
                if (dialogC0608mj.f7834q && dialogC0608mj.isShowing()) {
                    if (!dialogC0608mj.f7836s) {
                        TypedArray typedArrayObtainStyledAttributes = dialogC0608mj.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        dialogC0608mj.f7835r = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        dialogC0608mj.f7836s = true;
                    }
                    if (dialogC0608mj.f7835r) {
                        dialogC0608mj.cancel();
                    }
                    break;
                }
                break;
            case 3:
                hl1 itemData = ((fq1) view).getItemData();
                C0072bj c0072bj = (C0072bj) obj;
                boolean zM2772q = c0072bj.f6338S.f5144a.m2772q(itemData, c0072bj.f6337R, 0);
                if (itemData != null && itemData.isCheckable()) {
                    if (!zM2772q || itemData.isChecked()) {
                        c0072bj.setCheckedItem(itemData);
                    }
                    break;
                }
                break;
            default:
                mr2 mr2Var = ((Toolbar) obj).f563R;
                hl1 hl1Var = mr2Var == null ? null : mr2Var.f7997b;
                if (hl1Var != null) {
                    hl1Var.collapseActionView();
                }
                break;
        }
    }
}
