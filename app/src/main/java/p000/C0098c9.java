package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: c9 */
/* JADX INFO: loaded from: classes.dex */
public class C0098c9 extends TextView implements InterfaceC0676od {

    /* JADX INFO: renamed from: a */
    public final C0482j4 f1610a;

    /* JADX INFO: renamed from: b */
    public final C1051y8 f1611b;

    /* JADX INFO: renamed from: c */
    public final C0097c8 f1612c;

    /* JADX INFO: renamed from: d */
    public C1013x7 f1613d;

    /* JADX INFO: renamed from: e */
    public boolean f1614e;

    /* JADX INFO: renamed from: f */
    public C0777qv f1615f;

    /* JADX INFO: renamed from: m */
    public Future f1616m;

    /* JADX INFO: renamed from: n */
    public C1014x8 f1617n;

    public C0098c9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1614e = false;
        this.f1615f = null;
        iq2.m4192a(this, getContext());
        C0482j4 c0482j4 = new C0482j4(this);
        this.f1610a = c0482j4;
        c0482j4.m4355m(attributeSet, i);
        C1051y8 c1051y8 = new C1051y8(this);
        this.f1611b = c1051y8;
        c1051y8.m8749h(attributeSet, i);
        c1051y8.m8745b();
        C0097c8 c0097c8 = new C0097c8(12, false);
        c0097c8.f1599b = this;
        this.f1612c = c0097c8;
        getEmojiTextViewHelper().m8479b(attributeSet, i);
    }

    private C1013x7 getEmojiTextViewHelper() {
        if (this.f1613d == null) {
            this.f1613d = new C1013x7(this);
        }
        return this.f1613d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (m03.f7576c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            return Math.round(c1051y8.f14779i.f3837e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (m03.f7576c) {
            return super.getAutoSizeMinTextSize();
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            return Math.round(c1051y8.f14779i.f3836d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (m03.f7576c) {
            return super.getAutoSizeStepGranularity();
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            return Math.round(c1051y8.f14779i.f3835c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (m03.f7576c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1051y8 c1051y8 = this.f1611b;
        return c1051y8 != null ? c1051y8.f14779i.f3838f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (m03.f7576c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            return c1051y8.f14779i.f3833a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zx0.m9281C(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().f14277e;
    }

    public C1014x8 getFontVariationSettingsManager() {
        if (this.f1617n == null) {
            this.f1617n = new C1014x8(this, new C1086z6(this, 2));
        }
        return this.f1617n;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1088z8 getSuperCaller() {
        if (this.f1615f == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.f1615f = new C0062b9(this);
            } else if (i >= 28) {
                this.f1615f = new C0010a9(this);
            } else if (i >= 26) {
                this.f1615f = new C0777qv(this, 7);
            }
        }
        return this.f1615f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1611b.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1611b.m8748g();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f1616m;
        if (future != null) {
            try {
                this.f1616m = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                zx0.m9296m(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0097c8 c0097c8;
        if (Build.VERSION.SDK_INT >= 28 || (c0097c8 = this.f1612c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c0097c8.f1600c;
        return textClassifier == null ? AbstractC0595m6.m5237e((TextView) c0097c8.f1599b) : textClassifier;
    }

    public qy1 getTextMetricsParamsCompat() {
        return zx0.m9296m(this);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().f14275c : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1611b.getClass();
        C1051y8.m8743j(editorInfo, inputConnectionOnCreateInputConnection, this);
        mb1.m5313u(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 == null || m03.f7576c) {
            return;
        }
        c1051y8.f14779i.m3002a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.f1616m;
        if (future != null) {
            try {
                this.f1616m = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                zx0.m9296m(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            C0341f9 c0341f9 = c1051y8.f14779i;
            if (m03.f7576c || !c0341f9.m3004f()) {
                return;
            }
            c0341f9.m3002a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m8480c(z);
    }

    @Override // android.widget.TextView, p000.InterfaceC0676od
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (m03.f7576c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8751k(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (m03.f7576c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8752l(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (m03.f7576c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8753m(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? xk1.m8590h(context, i) : null, i2 != 0 ? xk1.m8590h(context, i2) : null, i3 != 0 ? xk1.m8590h(context, i3) : null, i4 != 0 ? xk1.m8590h(context, i4) : null);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? xk1.m8590h(context, i) : null, i2 != 0 ? xk1.m8590h(context, i2) : null, i3 != 0 ? xk1.m8590h(context, i3) : null, i4 != 0 ? xk1.m8590h(context, i4) : null);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zx0.m9282D(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m8481d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m8478a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo113v(i);
        } else {
            zx0.m9306y(this, i);
        }
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().m8482a(str);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo112h(i);
        } else {
            zx0.m9307z(this, i);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().mo983y(i, f);
        } else if (i2 >= 34) {
            AbstractC0408h2.m3602j(this, i, f);
        } else {
            zx0.m9279A(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(ry1 ry1Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        zx0.m9296m(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f1610a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f1611b;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f1611b;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8750i(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0097c8 c0097c8;
        if (Build.VERSION.SDK_INT >= 28 || (c0097c8 = this.f1612c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0097c8.f1600c = textClassifier;
        }
    }

    public void setTextFuture(Future<ry1> future) {
        this.f1616m = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(qy1 qy1Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = qy1Var.f11277b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(qy1Var.f11276a);
        setBreakStrategy(qy1Var.f11278c);
        setHyphenationFrequency(qy1Var.f11279d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = m03.f7576c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            C0341f9 c0341f9 = c1051y8.f14779i;
            if (z || c0341f9.m3004f()) {
                return;
            }
            c0341f9.m3005g(i, f);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        if (this.f1614e) {
            return;
        }
        if (typeface != null && i > 0) {
            Context context = getContext();
            gf2 gf2Var = mt2.f8033a;
            if (context == null) {
                pt1.m6581o("Context cannot be null");
                return;
            }
            typeface = Typeface.create(typeface, i);
        }
        this.f1614e = true;
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f1614e = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        zx0.m9279A(this, i);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT >= 26) {
            C1014x8 fontVariationSettingsManager = getFontVariationSettingsManager();
            fontVariationSettingsManager.f14275c = typeface;
            fontVariationSettingsManager.f14276d = typeface;
            fontVariationSettingsManager.f14274b.accept(typeface);
            return;
        }
        super.setTypeface(typeface);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f1611b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    public C0098c9(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
