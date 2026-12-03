package p000;

import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class aq2 {

    /* JADX INFO: renamed from: c */
    public float f931c;

    /* JADX INFO: renamed from: d */
    public float f932d;

    /* JADX INFO: renamed from: f */
    public final WeakReference f934f;

    /* JADX INFO: renamed from: g */
    public xp2 f935g;

    /* JADX INFO: renamed from: a */
    public final TextPaint f929a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    public final zp2 f930b = new zp2(this);

    /* JADX INFO: renamed from: e */
    public boolean f933e = true;

    public aq2(C1095zf c1095zf) {
        this.f934f = new WeakReference(null);
        this.f934f = new WeakReference(c1095zf);
    }

    /* JADX INFO: renamed from: a */
    public final void m605a(String str) {
        TextPaint textPaint = this.f929a;
        this.f931c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.f932d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f933e = false;
    }
}
