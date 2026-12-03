package p000;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.Objects;

/* JADX INFO: renamed from: u8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0903u8 {

    /* JADX INFO: renamed from: a */
    public static final qg1 f12690a = new qg1(30);

    /* JADX INFO: renamed from: b */
    public static Paint f12691b;

    /* JADX INFO: renamed from: a */
    public static Typeface m7651a(Typeface typeface, String str, int i) {
        FontVariationAxis[] fontVariationAxisArr;
        C0866t8 c0866t8 = new C0866t8(typeface, str, i);
        qg1 qg1Var = f12690a;
        Typeface typeface2 = (Typeface) qg1Var.m6754f(c0866t8);
        if (typeface2 != null) {
            return typeface2;
        }
        Paint paint = f12691b;
        if (paint == null) {
            paint = new Paint();
            f12691b = paint;
        }
        if (i != 0) {
            if (TextUtils.isEmpty(str)) {
                fontVariationAxisArr = new FontVariationAxis[0];
            } else {
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(str);
                if (fontVariationAxisArrFromFontVariationSettings != null) {
                    fontVariationAxisArr = fontVariationAxisArrFromFontVariationSettings;
                }
            }
            int i2 = 0;
            boolean z = false;
            while (true) {
                if (i2 >= fontVariationAxisArr.length) {
                    break;
                }
                FontVariationAxis fontVariationAxis = fontVariationAxisArr[i2];
                if ("wght".equals(fontVariationAxis.getTag())) {
                    float styleValue = fontVariationAxis.getStyleValue() + i;
                    fontVariationAxisArr[i2] = new FontVariationAxis("wght", styleValue >= 1.0f ? Math.min(styleValue, 1000.0f) : 1.0f);
                    z = true;
                }
                i2++;
            }
            if (!z) {
                FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[fontVariationAxisArr.length + 1];
                System.arraycopy(fontVariationAxisArr, 0, fontVariationAxisArr2, 0, fontVariationAxisArr.length);
                float f = i + 400;
                fontVariationAxisArr2[fontVariationAxisArr.length] = new FontVariationAxis("wght", f >= 1.0f ? Math.min(f, 1000.0f) : 1.0f);
                fontVariationAxisArr = fontVariationAxisArr2;
            }
            str = FontVariationAxis.toFontVariationSettings(fontVariationAxisArr);
        }
        if (Objects.equals(paint.getFontVariationSettings(), str)) {
            paint.setFontVariationSettings(null);
        }
        paint.setTypeface(typeface);
        if (!paint.setFontVariationSettings(str)) {
            return null;
        }
        Typeface typeface3 = paint.getTypeface();
        qg1Var.m6758j(c0866t8, typeface3);
        return typeface3;
    }

    /* JADX INFO: renamed from: b */
    public static int m7652b(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    /* JADX INFO: renamed from: c */
    public static String m7653c(TextView textView) {
        return textView.getFontVariationSettings();
    }

    /* JADX INFO: renamed from: d */
    public static void m7654d(TextView textView, int i, int i2, int i3) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, 0);
    }

    /* JADX INFO: renamed from: e */
    public static void m7655e(TextView textView, int[] iArr) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, 0);
    }

    /* JADX INFO: renamed from: f */
    public static void m7656f(TextView textView, String str) {
        if (Objects.equals(textView.getFontVariationSettings(), str)) {
            textView.setFontVariationSettings("");
        }
        textView.setFontVariationSettings(str);
    }
}
