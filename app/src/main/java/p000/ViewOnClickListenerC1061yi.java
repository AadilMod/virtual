package p000;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.BootActivity;
import com.aadil.virtual.ui.activities.imageview.ImageViewActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;

/* JADX INFO: renamed from: yi */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1061yi implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14983a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14984b;

    public /* synthetic */ ViewOnClickListenerC1061yi(Object obj, int i) {
        this.f14983a = i;
        this.f14984b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f14983a;
        boolean z = false;
        Object obj = this.f14984b;
        switch (i) {
            case 0:
                int i2 = BootActivity.f1811d;
                ((BootActivity) obj).m1465a();
                break;
            case 1:
                C0578lq c0578lq = (C0578lq) obj;
                EditText editText = c0578lq.f7412i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (view.hasFocus()) {
                        c0578lq.f7412i.requestFocus();
                    }
                    if (text != null) {
                        text.clear();
                    }
                    c0578lq.m198p();
                    break;
                }
                break;
            case 2:
                ((ed0) obj).m2651t();
                break;
            case 3:
                int i3 = ImageViewActivity.f1816H;
                ((ImageViewActivity) obj).finish();
                break;
            case 4:
                ks0 ks0VarM3852m = ((j61) obj).m3852m();
                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                if (mainActivity != null) {
                    int i4 = MainActivity.f1823M;
                    mainActivity.m1487t(R.id.nav_games, false);
                }
                break;
            case 5:
                ew1 ew1Var = (ew1) obj;
                EditText editText2 = ew1Var.f3688f;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = ew1Var.f3688f;
                    if (editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        z = true;
                    }
                    EditText editText4 = ew1Var.f3688f;
                    if (z) {
                        editText4.setTransformationMethod(null);
                    } else {
                        editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        ew1Var.f3688f.setSelection(selectionEnd);
                    }
                    ew1Var.m198p();
                    break;
                }
                break;
            default:
                ((DialogC0608mj) obj).dismiss();
                break;
        }
    }
}
