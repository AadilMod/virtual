package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class oj1 extends C0096c7 {

    /* JADX INFO: renamed from: E */
    public static final int[] f9079E = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: F */
    public static final int[] f9080F = {R.attr.state_error};

    /* JADX INFO: renamed from: G */
    public static final int[][] f9081G = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: H */
    public static final int f9082H = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: A */
    public CharSequence f9083A;

    /* JADX INFO: renamed from: B */
    public CompoundButton.OnCheckedChangeListener f9084B;

    /* JADX INFO: renamed from: C */
    public final C0007a6 f9085C;

    /* JADX INFO: renamed from: D */
    public final C0985wg f9086D;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f9087e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet f9088f;

    /* JADX INFO: renamed from: m */
    public ColorStateList f9089m;

    /* JADX INFO: renamed from: n */
    public boolean f9090n;

    /* JADX INFO: renamed from: o */
    public boolean f9091o;

    /* JADX INFO: renamed from: p */
    public boolean f9092p;

    /* JADX INFO: renamed from: q */
    public CharSequence f9093q;

    /* JADX INFO: renamed from: r */
    public Drawable f9094r;

    /* JADX INFO: renamed from: s */
    public Drawable f9095s;

    /* JADX INFO: renamed from: t */
    public boolean f9096t;

    /* JADX INFO: renamed from: u */
    public ColorStateList f9097u;

    /* JADX INFO: renamed from: v */
    public ColorStateList f9098v;

    /* JADX INFO: renamed from: w */
    public PorterDuff.Mode f9099w;

    /* JADX INFO: renamed from: x */
    public int f9100x;

    /* JADX INFO: renamed from: y */
    public int[] f9101y;

    /* JADX INFO: renamed from: z */
    public boolean f9102z;

    public oj1(Context context, AttributeSet attributeSet) {
        super(gf2.m3343J(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet);
        this.f9087e = new LinkedHashSet();
        this.f9088f = new LinkedHashSet();
        Context context2 = getContext();
        C0007a6 c0007a6 = new C0007a6(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = z82.f15309a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        c0007a6.f12157a = drawable;
        drawable.setCallback(c0007a6.f71f);
        new C1085z5(c0007a6.f12157a.getConstantState(), 0);
        this.f9085C = c0007a6;
        this.f9086D = new C0985wg(this, 2);
        Context context3 = getContext();
        this.f9094r = getButtonDrawable();
        this.f9097u = getSuperButtonTintList();
        setSupportButtonTintList(null);
        s31 s31VarM2465p = dy0.m2465p(context3, attributeSet, j32.f5974n, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArray = (TypedArray) s31VarM2465p.f11802c;
        this.f9095s = s31VarM2465p.m7212w(2);
        if (this.f9094r != null && r43.m6906q(context3.getTheme(), R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f9082H && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f9094r = xk1.m8590h(context3, R.drawable.mtrl_checkbox_button);
                this.f9096t = true;
                if (this.f9095s == null) {
                    this.f9095s = xk1.m8590h(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f9098v = ho3.m3802f(context3, s31VarM2465p, 3);
        this.f9099w = dy0.m2466s(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f9090n = typedArray.getBoolean(11, false);
        this.f9091o = typedArray.getBoolean(6, true);
        this.f9092p = typedArray.getBoolean(9, false);
        this.f9093q = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        if (typedArray.hasValue(10)) {
            setRippleColor(ho3.m3802f(context3, s31VarM2465p, 10));
        }
        s31VarM2465p.m7189Q();
        m5882a();
    }

    private String getButtonStateDescription() {
        int i = this.f9100x;
        if (i == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f9089m == null) {
            int iM8843k = ye3.m8843k(this, R.attr.colorControlActivated);
            int iM8843k2 = ye3.m8843k(this, R.attr.colorError);
            int iM8843k3 = ye3.m8843k(this, R.attr.colorSurface);
            int iM8843k4 = ye3.m8843k(this, R.attr.colorOnSurface);
            this.f9089m = new ColorStateList(f9081G, new int[]{ye3.m8848q(iM8843k3, 1.0f, iM8843k2), ye3.m8848q(iM8843k3, 1.0f, iM8843k), ye3.m8848q(iM8843k3, 0.54f, iM8843k4), ye3.m8848q(iM8843k3, 0.38f, iM8843k4), ye3.m8848q(iM8843k3, 0.38f, iM8843k4)});
        }
        return this.f9089m;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f9097u;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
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

    /* JADX INFO: renamed from: a */
    public final void m5882a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0056b3 c0056b3;
        Drawable drawableMutate = this.f9094r;
        ColorStateList colorStateList3 = this.f9097u;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.f9094r = drawableMutate;
        Drawable drawableMutate2 = this.f9095s;
        ColorStateList colorStateList4 = this.f9098v;
        PorterDuff.Mode mode = this.f9099w;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
        }
        this.f9095s = drawableMutate2;
        if (this.f9096t) {
            C0007a6 c0007a6 = this.f9085C;
            if (c0007a6 != null) {
                C1048y5 c1048y5 = c0007a6.f67b;
                Drawable drawable = c0007a6.f12157a;
                C0985wg c0985wg = this.f9086D;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (c0985wg.f13868a == null) {
                        c0985wg.f13868a = new C0863t5(c0985wg);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(c0985wg.f13868a);
                }
                ArrayList arrayList = c0007a6.f70e;
                if (arrayList != null && c0985wg != null) {
                    arrayList.remove(c0985wg);
                    if (c0007a6.f70e.size() == 0 && (c0056b3 = c0007a6.f69d) != null) {
                        c1048y5.f14731b.removeListener(c0056b3);
                        c0007a6.f69d = null;
                    }
                }
                Drawable drawable2 = c0007a6.f12157a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (c0985wg.f13868a == null) {
                        c0985wg.f13868a = new C0863t5(c0985wg);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(c0985wg.f13868a);
                } else if (c0985wg != null) {
                    if (c0007a6.f70e == null) {
                        c0007a6.f70e = new ArrayList();
                    }
                    if (!c0007a6.f70e.contains(c0985wg)) {
                        c0007a6.f70e.add(c0985wg);
                        if (c0007a6.f69d == null) {
                            c0007a6.f69d = new C0056b3(c0007a6, 1);
                        }
                        c1048y5.f14731b.addListener(c0007a6.f69d);
                    }
                }
            }
            Drawable drawable3 = this.f9094r;
            if ((drawable3 instanceof AnimatedStateListDrawable) && c0007a6 != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, c0007a6, false);
                ((AnimatedStateListDrawable) this.f9094r).addTransition(R.id.indeterminate, R.id.unchecked, c0007a6, false);
            }
        }
        Drawable drawable4 = this.f9094r;
        if (drawable4 != null && (colorStateList2 = this.f9097u) != null) {
            drawable4.setTintList(colorStateList2);
        }
        Drawable drawable5 = this.f9095s;
        if (drawable5 != null && (colorStateList = this.f9098v) != null) {
            drawable5.setTintList(colorStateList);
        }
        Drawable drawable6 = this.f9094r;
        Drawable drawable7 = this.f9095s;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f9094r;
    }

    public Drawable getButtonIconDrawable() {
        return this.f9095s;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f9098v;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f9099w;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f9097u;
    }

    public int getCheckedState() {
        return this.f9100x;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f9093q;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f9100x == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f9090n && this.f9097u == null && this.f9098v == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9079E);
        }
        if (this.f9092p) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f9080F);
        }
        for (int i2 = 0; i2 < iArrOnCreateDrawableState.length; i2++) {
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
            }
            this.f9101y = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f9101y = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f9091o || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f9092p) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f9093q));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof nj1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        nj1 nj1Var = (nj1) parcelable;
        super.onRestoreInstanceState(nj1Var.getSuperState());
        setCheckedState(nj1Var.f8497a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        nj1 nj1Var = new nj1(super.onSaveInstanceState());
        nj1Var.f8497a = getCheckedState();
        return nj1Var;
    }

    @Override // p000.C0096c7, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(xk1.m8590h(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f9095s = drawable;
        m5882a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(xk1.m8590h(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f9098v == colorStateList) {
            return;
        }
        this.f9098v = colorStateList;
        m5882a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f9099w == mode) {
            return;
        }
        this.f9099w = mode;
        m5882a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f9097u == colorStateList) {
            return;
        }
        this.f9097u = colorStateList;
        m5882a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m5882a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.f9091o = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f9100x != i) {
            this.f9100x = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && this.f9083A == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f9102z) {
                return;
            }
            this.f9102z = true;
            LinkedHashSet linkedHashSet = this.f9088f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw hl0.m3739d(it);
                }
            }
            if (this.f9100x != 2 && (onCheckedChangeListener = this.f9084B) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i2 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f9102z = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f9093q = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.f9092p == z) {
            return;
        }
        this.f9092p = z;
        refreshDrawableState();
        Iterator it = this.f9087e.iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f9084B = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f9083A = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f9090n = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // p000.C0096c7, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f9094r = drawable;
        this.f9096t = false;
        m5882a();
    }
}
