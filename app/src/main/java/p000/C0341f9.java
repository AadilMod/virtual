package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: f9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0341f9 {

    /* JADX INFO: renamed from: l */
    public static final RectF f3831l = new RectF();

    /* JADX INFO: renamed from: m */
    public static final ConcurrentHashMap f3832m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public int f3833a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f3834b = false;

    /* JADX INFO: renamed from: c */
    public float f3835c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f3836d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f3837e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f3838f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f3839g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f3840h;

    /* JADX INFO: renamed from: i */
    public final TextView f3841i;

    /* JADX INFO: renamed from: j */
    public final Context f3842j;

    /* JADX INFO: renamed from: k */
    public final C0304e9 f3843k;

    public C0341f9(TextView textView) {
        this.f3841i = textView;
        this.f3842j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3843k = new C0268d9();
        } else {
            this.f3843k = new C0304e9();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int[] m2999b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public static Method m3000d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f3832m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m3001e(Object obj, Object obj2, String str) {
        try {
            return m3000d(str).invoke(obj, null);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3002a() {
        if (m3004f()) {
            if (this.f3834b) {
                if (this.f3841i.getMeasuredHeight() <= 0 || this.f3841i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f3843k.mo2202b(this.f3841i) ? 1048576 : (this.f3841i.getMeasuredWidth() - this.f3841i.getTotalPaddingLeft()) - this.f3841i.getTotalPaddingRight();
                int height = (this.f3841i.getHeight() - this.f3841i.getCompoundPaddingBottom()) - this.f3841i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f3831l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM3003c = m3003c(rectF);
                        if (fM3003c != this.f3841i.getTextSize()) {
                            m3005g(0, fM3003c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f3834b = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3003c(RectF rectF) {
        CharSequence transformation;
        int length = this.f3838f.length;
        if (length == 0) {
            C0933v1.m7860g("No available text sizes to choose from.");
            return 0;
        }
        int i = length - 1;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            int[] iArr = this.f3838f;
            if (i3 > i) {
                return iArr[i2];
            }
            int i4 = (i3 + i) / 2;
            int i5 = iArr[i4];
            TextView textView = this.f3841i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f3840h;
            if (textPaint == null) {
                this.f3840h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f3840h.set(textView.getPaint());
            this.f3840h.setTextSize(i5);
            Layout.Alignment alignment = (Layout.Alignment) m3001e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment");
            int iRound = Math.round(rectF.right);
            TextPaint textPaint2 = this.f3840h;
            C0304e9 c0304e9 = this.f3843k;
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint2, iRound);
            builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
            try {
                c0304e9.mo2201a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            StaticLayout staticLayoutBuild = builderObtain.build();
            if ((maxLines == -1 || (staticLayoutBuild.getLineCount() <= maxLines && staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) == text.length())) && staticLayoutBuild.getHeight() <= rectF.bottom) {
                int i6 = i4 + 1;
                i2 = i3;
                i3 = i6;
            } else {
                i2 = i4 - 1;
                i = i2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3004f() {
        return m3008j() && this.f3833a != 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m3005g(int i, float f) {
        Context context = this.f3842j;
        float fApplyDimension = TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f3841i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f3834b = false;
                try {
                    Method methodM3000d = m3000d("nullLayouts");
                    if (methodM3000d != null) {
                        methodM3000d.invoke(textView, null);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3006h() {
        if (m3008j() && this.f3833a == 1) {
            if (!this.f3839g || this.f3838f.length == 0) {
                int iFloor = ((int) Math.floor((this.f3837e - this.f3836d) / this.f3835c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round((i * this.f3835c) + this.f3836d);
                }
                this.f3838f = m2999b(iArr);
            }
            this.f3834b = true;
        } else {
            this.f3834b = false;
        }
        return this.f3834b;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3007i() {
        int[] iArr = this.f3838f;
        int length = iArr.length;
        boolean z = length > 0;
        this.f3839g = z;
        if (z) {
            this.f3833a = 1;
            this.f3836d = iArr[0];
            this.f3837e = iArr[length - 1];
            this.f3835c = -1.0f;
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3008j() {
        return !(this.f3841i instanceof C0976w7);
    }

    /* JADX INFO: renamed from: k */
    public final void m3009k(float f, float f2, float f3) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
        this.f3833a = 1;
        this.f3836d = f;
        this.f3837e = f2;
        this.f3835c = f3;
        this.f3839g = false;
    }
}
