package p000;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class bq2 implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public int f1385a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EditText f1386b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TextInputLayout f1387c;

    public bq2(TextInputLayout textInputLayout, EditText editText) {
        this.f1387c = textInputLayout;
        this.f1386b = editText;
        this.f1385a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f1387c;
        textInputLayout.m1638w(!textInputLayout.f2193H0, false);
        if (textInputLayout.f2238r) {
            textInputLayout.m1631p(editable);
        }
        if (textInputLayout.f2254z) {
            textInputLayout.m1639x(editable);
        }
        EditText editText = this.f1386b;
        int lineCount = editText.getLineCount();
        int i = this.f1385a;
        if (lineCount != i) {
            if (lineCount < i) {
                int minimumHeight = editText.getMinimumHeight();
                int i2 = textInputLayout.f2179A0;
                if (minimumHeight != i2) {
                    editText.setMinimumHeight(i2);
                }
            }
            this.f1385a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
