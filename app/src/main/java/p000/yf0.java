package p000;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class yf0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zf0 f14935a;

    public yf0(zf0 zf0Var) {
        this.f14935a = zf0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8851a(TextInputLayout textInputLayout) {
        zf0 zf0Var = this.f14935a;
        xf0 xf0Var = zf0Var.f15441B;
        if (zf0Var.f15460y == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = zf0Var.f15460y;
        if (editText != null) {
            editText.removeTextChangedListener(xf0Var);
            if (zf0Var.f15460y.getOnFocusChangeListener() == zf0Var.m9148a().mo187e()) {
                zf0Var.f15460y.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        zf0Var.f15460y = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(xf0Var);
        }
        zf0Var.m9148a().mo194l(zf0Var.f15460y);
        zf0Var.m9157j(zf0Var.m9148a());
    }
}
