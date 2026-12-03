package p000;

import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class cq2 extends C1044y1 {

    /* JADX INFO: renamed from: d */
    public final TextInputLayout f2541d;

    public cq2(TextInputLayout textInputLayout) {
        this.f2541d = textInputLayout;
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: d */
    public final void mo1798d(View view, C0517k2 c0517k2) {
        CharSequence charSequence;
        CharSequence charSequence2;
        AccessibilityNodeInfo accessibilityNodeInfo = c0517k2.f6481a;
        this.f14657a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f2541d;
        EditText editText = textInputLayout.getEditText();
        Editable text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence helperText = textInputLayout.getHelperText();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean z = textInputLayout.f2181B0;
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z2 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : "";
        if (TextUtils.isEmpty(helperText)) {
            charSequence = error;
            charSequence2 = counterOverflowDescription;
        } else {
            k51 k51Var = textInputLayout.f2236q;
            charSequence = error;
            charSequence2 = counterOverflowDescription;
            if (k51Var.f6588o == 2 && k51Var.f6598y != null && !TextUtils.isEmpty(k51Var.f6596w)) {
                if (TextUtils.isEmpty(string)) {
                    string = helperText.toString();
                } else {
                    string = string + ", " + ((Object) helperText);
                }
            }
        }
        nj2 nj2Var = textInputLayout.f2212b;
        C0098c9 c0098c9 = nj2Var.f8499b;
        if (c0098c9.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(c0098c9);
            accessibilityNodeInfo.setTraversalAfter(c0098c9);
        } else {
            accessibilityNodeInfo.setTraversalAfter(nj2Var.f8501d);
        }
        if (!zIsEmpty) {
            accessibilityNodeInfo.setText(text);
        } else if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfo.setText(string);
            if (!z && placeholderText != null) {
                accessibilityNodeInfo.setText(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            accessibilityNodeInfo.setText(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i = Build.VERSION.SDK_INT;
            if (i < 26) {
                if (!zIsEmpty) {
                    string = ((Object) text) + ", " + string;
                }
                accessibilityNodeInfo.setText(string);
            } else if (i >= 26) {
                accessibilityNodeInfo.setHintText(string);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", string);
            }
            if (i >= 26) {
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            } else {
                c0517k2.m4622d(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z2) {
            accessibilityNodeInfo.setError(!zIsEmpty3 ? charSequence : charSequence2);
        }
        textInputLayout.f2214c.m9148a().mo195m(c0517k2);
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: e */
    public final void mo1799e(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1799e(view, accessibilityEvent);
        this.f2541d.f2214c.m9148a().mo196n(accessibilityEvent);
    }
}
