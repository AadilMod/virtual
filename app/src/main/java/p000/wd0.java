package p000;

import android.text.PrecomputedText;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class wd0 {
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ PrecomputedText.Params.Builder m8241i(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m8250r(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
