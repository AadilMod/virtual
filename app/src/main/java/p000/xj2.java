package p000;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class xj2 {

    /* JADX INFO: renamed from: a */
    public CharSequence f14450a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f14451b;

    /* JADX INFO: renamed from: c */
    public final int f14452c;

    /* JADX INFO: renamed from: d */
    public int f14453d;

    /* JADX INFO: renamed from: k */
    public boolean f14460k;

    /* JADX INFO: renamed from: m */
    public ij1 f14462m;

    /* JADX INFO: renamed from: e */
    public Layout.Alignment f14454e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f */
    public int f14455f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g */
    public float f14456g = 0.0f;

    /* JADX INFO: renamed from: h */
    public float f14457h = 1.0f;

    /* JADX INFO: renamed from: i */
    public int f14458i = 1;

    /* JADX INFO: renamed from: j */
    public boolean f14459j = true;

    /* JADX INFO: renamed from: l */
    public TextUtils.TruncateAt f14461l = null;

    public xj2(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f14450a = charSequence;
        this.f14451b = textPaint;
        this.f14452c = i;
        this.f14453d = charSequence.length();
    }

    /* JADX INFO: renamed from: a */
    public final StaticLayout m8565a() {
        if (this.f14450a == null) {
            this.f14450a = "";
        }
        int iMax = Math.max(0, this.f14452c);
        CharSequence charSequenceEllipsize = this.f14450a;
        int i = this.f14455f;
        TextPaint textPaint = this.f14451b;
        if (i == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f14461l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f14453d);
        this.f14453d = iMin;
        if (this.f14460k && this.f14455f == 1) {
            this.f14454e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f14454e);
        builderObtain.setIncludePad(this.f14459j);
        builderObtain.setTextDirection(this.f14460k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f14461l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f14455f);
        float f = this.f14456g;
        if (f != 0.0f || this.f14457h != 1.0f) {
            builderObtain.setLineSpacing(f, this.f14457h);
        }
        if (this.f14455f > 1) {
            builderObtain.setHyphenationFrequency(this.f14458i);
        }
        ij1 ij1Var = this.f14462m;
        if (ij1Var != null) {
            builderObtain.setBreakStrategy(((TextInputLayout) ij1Var.f5621b).f2178A.getBreakStrategy());
        }
        return builderObtain.build();
    }
}
