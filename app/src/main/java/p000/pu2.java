package p000;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class pu2 implements Spannable {

    /* JADX INFO: renamed from: a */
    public boolean f10513a = false;

    /* JADX INFO: renamed from: b */
    public Spannable f10514b;

    public pu2(Spannable spannable) {
        this.f10514b = spannable;
    }

    /* JADX INFO: renamed from: a */
    public final void m6592a() {
        Spannable spannable = this.f10514b;
        if (!this.f10513a) {
            if ((Build.VERSION.SDK_INT < 28 ? new eh1(13) : new ou2(13)).mo2726m(spannable)) {
                this.f10514b = new SpannableString(spannable);
            }
        }
        this.f10513a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f10514b.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f10514b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f10514b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f10514b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f10514b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f10514b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.f10514b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f10514b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.f10514b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m6592a();
        this.f10514b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        m6592a();
        this.f10514b.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f10514b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f10514b.toString();
    }
}
