package p000;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;

/* JADX INFO: renamed from: x8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1014x8 {

    /* JADX INFO: renamed from: a */
    public final TextView f14273a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0049ax f14274b;

    /* JADX INFO: renamed from: c */
    public Typeface f14275c;

    /* JADX INFO: renamed from: d */
    public Typeface f14276d;

    /* JADX INFO: renamed from: e */
    public String f14277e;

    public C1014x8(TextView textView, InterfaceC0049ax interfaceC0049ax) {
        this.f14273a = textView;
        this.f14274b = interfaceC0049ax;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8482a(String str) {
        int i;
        Typeface typeface = this.f14275c;
        TextView textView = this.f14273a;
        TextPaint paint = textView.getPaint();
        if (this.f14276d != paint.getTypeface()) {
            Log.w("FontVarSettings", "getPaint().getTypeface() changed unexpectedly. App code should not modify the result of getPaint().");
            typeface = paint.getTypeface();
        }
        if (Build.VERSION.SDK_INT < 31 || (i = textView.getContext().getResources().getConfiguration().fontWeightAdjustment) == Integer.MAX_VALUE) {
            i = 0;
        }
        if (i == Integer.MAX_VALUE) {
            i = 0;
        }
        Typeface typefaceM7651a = AbstractC0903u8.m7651a(typeface, str, i);
        if (typefaceM7651a == null) {
            return false;
        }
        this.f14276d = typefaceM7651a;
        this.f14274b.accept(typefaceM7651a);
        this.f14277e = str;
        return true;
    }
}
