package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: renamed from: a7 */
/* JADX INFO: loaded from: classes.dex */
public class C0008a7 extends Button implements InterfaceC0676od {

    /* JADX INFO: renamed from: a */
    public final C0482j4 f86a;

    /* JADX INFO: renamed from: b */
    public final C1051y8 f87b;

    /* JADX INFO: renamed from: c */
    public C1013x7 f88c;

    /* JADX INFO: renamed from: d */
    public C1014x8 f89d;

    public C0008a7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        iq2.m4192a(this, getContext());
        C0482j4 c0482j4 = new C0482j4(this);
        this.f86a = c0482j4;
        c0482j4.m4355m(attributeSet, i);
        C1051y8 c1051y8 = new C1051y8(this);
        this.f87b = c1051y8;
        c1051y8.m8749h(attributeSet, i);
        c1051y8.m8745b();
        getEmojiTextViewHelper().m8479b(attributeSet, i);
    }

    private C1013x7 getEmojiTextViewHelper() {
        if (this.f88c == null) {
            this.f88c = new C1013x7(this);
        }
        return this.f88c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C1051y8 c1051y8 = this.f87b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (m03.f7576c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1051y8 c1051y8 = this.f87b;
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
        C1051y8 c1051y8 = this.f87b;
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
        C1051y8 c1051y8 = this.f87b;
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
        C1051y8 c1051y8 = this.f87b;
        return c1051y8 != null ? c1051y8.f14779i.f3838f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (m03.f7576c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1051y8 c1051y8 = this.f87b;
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
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().f14277e;
    }

    public C1014x8 getFontVariationSettingsManager() {
        if (this.f89d == null) {
            this.f89d = new C1014x8(this, new C1086z6(this, 0));
        }
        return this.f89d;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f87b.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f87b.m8748g();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().f14275c : super.getTypeface();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1051y8 c1051y8 = this.f87b;
        if (c1051y8 == null || m03.f7576c) {
            return;
        }
        c1051y8.f14779i.m3002a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C1051y8 c1051y8 = this.f87b;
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
        C1051y8 c1051y8 = this.f87b;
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
        C1051y8 c1051y8 = this.f87b;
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
        C1051y8 c1051y8 = this.f87b;
        if (c1051y8 != null) {
            c1051y8.m8753m(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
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
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().m8482a(str);
    }

    public void setSupportAllCaps(boolean z) {
        C1051y8 c1051y8 = this.f87b;
        if (c1051y8 != null) {
            c1051y8.f14771a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f86a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f87b;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f87b;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1051y8 c1051y8 = this.f87b;
        if (c1051y8 != null) {
            c1051y8.m8750i(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = m03.f7576c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C1051y8 c1051y8 = this.f87b;
        if (c1051y8 != null) {
            C0341f9 c0341f9 = c1051y8.f14779i;
            if (z || c0341f9.m3004f()) {
                return;
            }
            c0341f9.m3005g(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT < 26) {
            super.setTypeface(typeface);
            return;
        }
        C1014x8 fontVariationSettingsManager = getFontVariationSettingsManager();
        fontVariationSettingsManager.f14275c = typeface;
        fontVariationSettingsManager.f14276d = typeface;
        fontVariationSettingsManager.f14274b.accept(typeface);
    }
}
