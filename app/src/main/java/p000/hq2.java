package p000;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hq2 {
    /* JADX INFO: renamed from: a */
    public static C0365fx m3824a(C0976w7 c0976w7, C0365fx c0365fx) {
        CharSequence charSequenceCoerceToStyledText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Objects.toString(c0365fx);
        }
        InterfaceC0328ex interfaceC0328ex = c0365fx.f4244a;
        if (interfaceC0328ex.mo2410c() == 2) {
            return c0365fx;
        }
        ClipData clipDataMo2411e = interfaceC0328ex.mo2411e();
        int flags = interfaceC0328ex.getFlags();
        Editable editable = (Editable) c0976w7.getText();
        Context context = c0976w7.getContext();
        boolean z = false;
        for (int i = 0; i < clipDataMo2411e.getItemCount(); i++) {
            ClipData.Item itemAt = clipDataMo2411e.getItemAt(i);
            if ((flags & 1) != 0) {
                charSequenceCoerceToStyledText = itemAt.coerceToText(context);
                if (charSequenceCoerceToStyledText instanceof Spanned) {
                    charSequenceCoerceToStyledText = charSequenceCoerceToStyledText.toString();
                }
            } else {
                charSequenceCoerceToStyledText = itemAt.coerceToStyledText(context);
            }
            if (charSequenceCoerceToStyledText != null) {
                if (z) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceCoerceToStyledText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, iMax2);
                    editable.replace(iMax, iMax2, charSequenceCoerceToStyledText);
                    z = true;
                }
            }
        }
        return null;
    }
}
