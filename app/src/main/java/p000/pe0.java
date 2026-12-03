package p000;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class pe0 extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final TextView f10292a;

    /* JADX INFO: renamed from: b */
    public final ae0 f10293b;

    public pe0(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        ae0 ae0Var = new ae0(18);
        super(inputConnection, false);
        this.f10292a = textView;
        this.f10293b = ae0Var;
        if (je0.f6153k != null) {
            je0 je0VarM4466a = je0.m4466a();
            if (je0VarM4466a.m4467b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            fe0 fe0Var = je0VarM4466a.f6158e;
            fe0Var.getClass();
            Bundle bundle = editorInfo.extras;
            kn1 kn1Var = (kn1) fe0Var.f3904c.f5506b;
            int iM627b = kn1Var.m627b(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM627b != 0 ? ((ByteBuffer) kn1Var.f949d).getInt(iM627b + kn1Var.f946a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f10292a.getEditableText();
        this.f10293b.getClass();
        return ae0.m156f(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f10292a.getEditableText();
        this.f10293b.getClass();
        return ae0.m156f(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
