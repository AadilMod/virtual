package p000;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class qe0 extends he0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f10880a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f10881b;

    public qe0(TextView textView, re0 re0Var) {
        this.f10880a = new WeakReference(textView);
        this.f10881b = new WeakReference(re0Var);
    }

    @Override // p000.he0
    /* JADX INFO: renamed from: b */
    public final void mo3689b() throws Throwable {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f10880a.get();
        InputFilter inputFilter = (InputFilter) this.f10881b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    je0 je0VarM4466a = je0.m4466a();
                    if (text == null) {
                        length = 0;
                    } else {
                        je0VarM4466a.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceM4470e = je0VarM4466a.m4470e(text, 0, length);
                    if (text == charSequenceM4470e) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(charSequenceM4470e);
                    int selectionEnd = Selection.getSelectionEnd(charSequenceM4470e);
                    textView.setText(charSequenceM4470e);
                    if (charSequenceM4470e instanceof Spannable) {
                        Spannable spannable = (Spannable) charSequenceM4470e;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
