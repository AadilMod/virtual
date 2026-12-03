package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class pj1 extends C0267d8 {

    /* JADX INFO: renamed from: m */
    public static final int[][] f10357m = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    public ColorStateList f10358e;

    /* JADX INFO: renamed from: f */
    public boolean f10359f;

    public pj1(Context context, AttributeSet attributeSet) {
        super(gf2.m3343J(context, attributeSet, com.aadil.virtual.R.attr.radioButtonStyle, com.aadil.virtual.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayM2464o = dy0.m2464o(context2, attributeSet, j32.f5976p, com.aadil.virtual.R.attr.radioButtonStyle, com.aadil.virtual.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayM2464o.hasValue(0)) {
            setButtonTintList(ho3.m3803g(context2, typedArrayM2464o, 0));
        }
        if (typedArrayM2464o.hasValue(1)) {
            setRippleColor(ho3.m3803g(context2, typedArrayM2464o, 1));
        }
        this.f10359f = typedArrayM2464o.getBoolean(2, false);
        typedArrayM2464o.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f10358e == null) {
            int iM8843k = ye3.m8843k(this, com.aadil.virtual.R.attr.colorControlActivated);
            int iM8843k2 = ye3.m8843k(this, com.aadil.virtual.R.attr.colorOnSurface);
            int iM8843k3 = ye3.m8843k(this, com.aadil.virtual.R.attr.colorSurface);
            this.f10358e = new ColorStateList(f10357m, new int[]{ye3.m8848q(iM8843k3, 1.0f, iM8843k), ye3.m8848q(iM8843k3, 0.54f, iM8843k2), ye3.m8848q(iM8843k3, 0.38f, iM8843k2), ye3.m8848q(iM8843k3, 0.38f, iM8843k2)});
        }
        return this.f10358e;
    }

    private void setRippleColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof DrawableWrapper) {
            background = ((DrawableWrapper) background).getDrawable();
        }
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10359f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f10359f = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
