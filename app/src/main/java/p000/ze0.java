package p000;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class ze0 implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final EditText f15415a;

    /* JADX INFO: renamed from: b */
    public ye0 f15416b;

    /* JADX INFO: renamed from: c */
    public boolean f15417c = true;

    public ze0(EditText editText) {
        this.f15415a = editText;
    }

    /* JADX INFO: renamed from: a */
    public static void m9137a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            je0 je0VarM4466a = je0.m4466a();
            if (editableText == null) {
                length = 0;
            } else {
                je0VarM4466a.getClass();
                length = editableText.length();
            }
            je0VarM4466a.m4470e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.f15415a;
        if (editText.isInEditMode() || !this.f15417c || je0.f6153k == null || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM4467b = je0.m4466a().m4467b();
        if (iM4467b != 0) {
            if (iM4467b == 1) {
                je0.m4466a().m4470e((Spannable) charSequence, i, i3 + i);
                return;
            } else if (iM4467b != 3) {
                return;
            }
        }
        je0 je0VarM4466a = je0.m4466a();
        if (this.f15416b == null) {
            this.f15416b = new ye0(editText);
        }
        je0VarM4466a.m4471f(this.f15416b);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
