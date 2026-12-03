package p000;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class re0 implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final TextView f11484a;

    /* JADX INFO: renamed from: b */
    public qe0 f11485b;

    public re0(TextView textView) {
        this.f11484a = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r1 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.f11484a;
        if (!textView.isInEditMode()) {
            int iM4467b = je0.m4466a().m4467b();
            if (iM4467b != 0) {
                if (iM4467b == 1) {
                    if ((i4 != 0 || i3 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i != 0 || i2 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i, i2);
                        }
                        return je0.m4466a().m4470e(charSequence, 0, charSequence.length());
                    }
                }
            }
            je0 je0VarM4466a = je0.m4466a();
            if (this.f11485b == null) {
                this.f11485b = new qe0(textView, this);
            }
            je0VarM4466a.m4471f(this.f11485b);
            return charSequence;
        }
        return charSequence;
    }
}
