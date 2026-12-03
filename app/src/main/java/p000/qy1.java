package p000;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qy1 {

    /* JADX INFO: renamed from: a */
    public final TextPaint f11276a;

    /* JADX INFO: renamed from: b */
    public final TextDirectionHeuristic f11277b;

    /* JADX INFO: renamed from: c */
    public final int f11278c;

    /* JADX INFO: renamed from: d */
    public final int f11279d;

    public qy1(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            wd0.m8241i(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
        }
        this.f11276a = textPaint;
        this.f11277b = textDirectionHeuristic;
        this.f11278c = i;
        this.f11279d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qy1)) {
            return false;
        }
        qy1 qy1Var = (qy1) obj;
        int i = qy1Var.f11278c;
        TextPaint textPaint = qy1Var.f11276a;
        if (this.f11278c != i || this.f11279d != qy1Var.f11279d) {
            return false;
        }
        TextPaint textPaint2 = this.f11276a;
        if (textPaint2.getTextSize() != textPaint.getTextSize() || textPaint2.getTextScaleX() != textPaint.getTextScaleX() || textPaint2.getTextSkewX() != textPaint.getTextSkewX() || textPaint2.getLetterSpacing() != textPaint.getLetterSpacing() || !TextUtils.equals(textPaint2.getFontFeatureSettings(), textPaint.getFontFeatureSettings()) || textPaint2.getFlags() != textPaint.getFlags() || !textPaint2.getTextLocales().equals(textPaint.getTextLocales())) {
            return false;
        }
        if (textPaint2.getTypeface() == null) {
            if (textPaint.getTypeface() != null) {
                return false;
            }
        } else if (!textPaint2.getTypeface().equals(textPaint.getTypeface())) {
            return false;
        }
        return this.f11277b == qy1Var.f11277b;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f11276a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f11277b, Integer.valueOf(this.f11278c), Integer.valueOf(this.f11279d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f11276a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        if (Build.VERSION.SDK_INT >= 26) {
            sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb.append(", textDir=" + this.f11277b);
        sb.append(", breakStrategy=" + this.f11278c);
        sb.append(", hyphenationFrequency=" + this.f11279d);
        sb.append("}");
        return sb.toString();
    }

    public qy1(PrecomputedText.Params params) {
        this.f11276a = params.getTextPaint();
        this.f11277b = params.getTextDirection();
        this.f11278c = params.getBreakStrategy();
        this.f11279d = params.getHyphenationFrequency();
    }
}
