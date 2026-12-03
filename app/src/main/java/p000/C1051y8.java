package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: y8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1051y8 {

    /* JADX INFO: renamed from: a */
    public final TextView f14771a;

    /* JADX INFO: renamed from: b */
    public C0963vv f14772b;

    /* JADX INFO: renamed from: c */
    public C0963vv f14773c;

    /* JADX INFO: renamed from: d */
    public C0963vv f14774d;

    /* JADX INFO: renamed from: e */
    public C0963vv f14775e;

    /* JADX INFO: renamed from: f */
    public C0963vv f14776f;

    /* JADX INFO: renamed from: g */
    public C0963vv f14777g;

    /* JADX INFO: renamed from: h */
    public C0963vv f14778h;

    /* JADX INFO: renamed from: i */
    public final C0341f9 f14779i;

    /* JADX INFO: renamed from: l */
    public Typeface f14782l;

    /* JADX INFO: renamed from: n */
    public boolean f14784n;

    /* JADX INFO: renamed from: j */
    public int f14780j = 0;

    /* JADX INFO: renamed from: k */
    public int f14781k = -1;

    /* JADX INFO: renamed from: m */
    public String f14783m = null;

    public C1051y8(TextView textView) {
        this.f14771a = textView;
        this.f14779i = new C0341f9(textView);
    }

    /* JADX INFO: renamed from: d */
    public static void m8741d(TextView textView, Typeface typeface, int i) {
        int i2 = Build.VERSION.SDK_INT;
        String str = null;
        if (i2 >= 26) {
            String strM7653c = AbstractC0903u8.m7653c(textView);
            if (!TextUtils.isEmpty(strM7653c)) {
                AbstractC0903u8.m7656f(textView, null);
            }
            str = strM7653c;
        }
        textView.setTypeface(typeface, i);
        if (i2 < 26 || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC0903u8.m7656f(textView, str);
    }

    /* JADX INFO: renamed from: e */
    public static C0963vv m8742e(Context context, C0902u7 c0902u7, int i) {
        ColorStateList colorStateListM7663g;
        synchronized (c0902u7) {
            colorStateListM7663g = c0902u7.f12683a.m7663g(context, i);
        }
        if (colorStateListM7663g == null) {
            return null;
        }
        C0963vv c0963vv = new C0963vv();
        c0963vv.f13554b = true;
        c0963vv.f13555c = colorStateListM7663g;
        return c0963vv;
    }

    /* JADX INFO: renamed from: j */
    public static void m8743j(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            AbstractC0334f2.m2887g(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            AbstractC0334f2.m2887g(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            ye3.m8849y(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            ye3.m8849y(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            ye3.m8849y(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(text.length() - i2, i8 - Math.min(i4, (int) (((double) i8) * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        ye3.m8849y(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + iMin2), text.subSequence(i2, iMin + i2)) : text.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m8744a(Drawable drawable, C0963vv c0963vv) {
        if (drawable == null || c0963vv == null) {
            return;
        }
        C0902u7.m7649e(drawable, c0963vv, this.f14771a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m8745b() {
        C0963vv c0963vv = this.f14772b;
        TextView textView = this.f14771a;
        if (c0963vv != null || this.f14773c != null || this.f14774d != null || this.f14775e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m8744a(compoundDrawables[0], this.f14772b);
            m8744a(compoundDrawables[1], this.f14773c);
            m8744a(compoundDrawables[2], this.f14774d);
            m8744a(compoundDrawables[3], this.f14775e);
        }
        if (this.f14776f == null && this.f14777g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m8744a(compoundDrawablesRelative[0], this.f14776f);
        m8744a(compoundDrawablesRelative[2], this.f14777g);
    }

    /* JADX INFO: renamed from: c */
    public final void m8746c(boolean z) {
        Typeface typeface = this.f14782l;
        TextView textView = this.f14771a;
        if (typeface != null) {
            if (this.f14781k == -1) {
                textView.setTypeface(typeface, this.f14780j);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z) {
            textView.setTypeface(null);
        }
        String str = this.f14783m;
        if (str == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        AbstractC0903u8.m7656f(textView, str);
    }

    /* JADX INFO: renamed from: f */
    public final ColorStateList m8747f() {
        C0963vv c0963vv = this.f14778h;
        if (c0963vv != null) {
            return (ColorStateList) c0963vv.f13555c;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final PorterDuff.Mode m8748g() {
        C0963vv c0963vv = this.f14778h;
        if (c0963vv != null) {
            return (PorterDuff.Mode) c0963vv.f13556d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:211:0x0364  */
    /* JADX WARN: Code duplicated, block: B:213:0x0369  */
    /* JADX WARN: Code duplicated, block: B:216:0x0370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0372  */
    /* JADX WARN: Code duplicated, block: B:219:0x0377  */
    /* JADX WARN: Code duplicated, block: B:221:0x037d  */
    /* JADX WARN: Code duplicated, block: B:223:0x0381  */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final void m8749h(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String string;
        float dimensionPixelSize;
        int i2;
        ColorStateList colorStateList;
        int resourceId;
        int i3;
        int resourceId2;
        TextView textView = this.f14771a;
        Context context = textView.getContext();
        C0902u7 c0902u7M7646a = C0902u7.m7646a();
        int[] iArr = k32.f6512h;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, i);
        fz2.m3212l(textView, textView.getContext(), iArr, attributeSet, (TypedArray) s31VarM7171L.f11802c, i);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f14772b = m8742e(context, c0902u7M7646a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f14773c = m8742e(context, c0902u7M7646a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f14774d = m8742e(context, c0902u7M7646a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f14775e = m8742e(context, c0902u7M7646a, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f14776f = m8742e(context, c0902u7M7646a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f14777g = m8742e(context, c0902u7M7646a, typedArray.getResourceId(6, 0));
        }
        s31VarM7171L.m7189Q();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int i4 = 21;
        int[] iArr2 = k32.f6527w;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            s31 s31Var = new s31(i4, context, typedArrayObtainStyledAttributes);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            m8756p(context, s31Var);
            string = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            s31Var.m7189Q();
        } else {
            z = false;
            z2 = false;
            string = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        s31 s31Var2 = new s31(i4, context, typedArrayObtainStyledAttributes2);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z2 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (Build.VERSION.SDK_INT >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m8756p(context, s31Var2);
        s31Var2.m7189Q();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        m8746c(false);
        if (string != null) {
            textView.setTextLocales(LocaleList.forLanguageTags(string));
        }
        C0341f9 c0341f9 = this.f14779i;
        Context context2 = c0341f9.f3842j;
        int[] iArr3 = k32.f6513i;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = c0341f9.f3841i;
        fz2.m3212l(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c0341f9.f3833a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i5 = 0; i5 < length; i5++) {
                    iArr4[i5] = typedArrayObtainTypedArray.getDimensionPixelSize(i5, -1);
                }
                c0341f9.f3838f = C0341f9.m2999b(iArr4);
                c0341f9.m3007i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c0341f9.m3008j()) {
            c0341f9.f3833a = 0;
        } else if (c0341f9.f3833a == 1) {
            if (!c0341f9.f3839g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i3 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i3 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i3, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c0341f9.m3009k(dimension2, dimension3, dimension);
            }
            c0341f9.m3006h();
        }
        if (m03.f7576c && c0341f9.f3833a != 0) {
            int[] iArr5 = c0341f9.f3838f;
            if (iArr5.length > 0) {
                if (AbstractC0903u8.m7652b(textView) != -1.0f) {
                    AbstractC0903u8.m7654d(textView, Math.round(c0341f9.f3836d), Math.round(c0341f9.f3837e), Math.round(c0341f9.f3835c));
                } else {
                    AbstractC0903u8.m7655e(textView, iArr5);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM7650b = resourceId4 != -1 ? c0902u7M7646a.m7650b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM7650b2 = resourceId5 != -1 ? c0902u7M7646a.m7650b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM7650b3 = resourceId6 != -1 ? c0902u7M7646a.m7650b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM7650b4 = resourceId7 != -1 ? c0902u7M7646a.m7650b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM7650b5 = resourceId8 != -1 ? c0902u7M7646a.m7650b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM7650b6 = resourceId9 != -1 ? c0902u7M7646a.m7650b(context, resourceId9) : null;
        if (drawableM7650b5 != null || drawableM7650b6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableM7650b5 == null) {
                drawableM7650b5 = compoundDrawablesRelative[0];
            }
            if (drawableM7650b2 == null) {
                drawableM7650b2 = compoundDrawablesRelative[1];
            }
            if (drawableM7650b6 == null) {
                drawableM7650b6 = compoundDrawablesRelative[2];
            }
            if (drawableM7650b4 == null) {
                drawableM7650b4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM7650b5, drawableM7650b2, drawableM7650b6, drawableM7650b4);
        } else if (drawableM7650b != null || drawableM7650b2 != null || drawableM7650b3 != null || drawableM7650b4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM7650b == null) {
                    drawableM7650b = compoundDrawables[0];
                }
                if (drawableM7650b2 == null) {
                    drawableM7650b2 = compoundDrawables[1];
                }
                if (drawableM7650b3 == null) {
                    drawableM7650b3 = compoundDrawables[2];
                }
                if (drawableM7650b4 == null) {
                    drawableM7650b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM7650b, drawableM7650b2, drawableM7650b3, drawableM7650b4);
            } else {
                if (drawableM7650b2 == null) {
                    drawableM7650b2 = compoundDrawablesRelative2[1];
                }
                if (drawableM7650b4 == null) {
                    drawableM7650b4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableM7650b2, compoundDrawablesRelative2[2], drawableM7650b4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = by0.m1248m(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(pc0.m6445c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i6 = typedValuePeekValue.data;
                i2 = i6 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i6);
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != -1) {
                zx0.m9306y(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != -1) {
                zx0.m9307z(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != -1.0f) {
                if (i2 == -1) {
                    zx0.m9279A(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    AbstractC0408h2.m3602j(textView, i2, dimensionPixelSize);
                } else {
                    zx0.m9279A(textView, Math.round(TypedValue.applyDimension(i2, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        dimensionPixelSize = -1.0f;
        i2 = -1;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != -1) {
            zx0.m9306y(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            zx0.m9307z(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (i2 == -1) {
                zx0.m9279A(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0408h2.m3602j(textView, i2, dimensionPixelSize);
            } else {
                zx0.m9279A(textView, Math.round(TypedValue.applyDimension(i2, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8750i(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, k32.f6527w);
        s31 s31Var = new s31(21, context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f14771a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        boolean zM8756p = m8756p(context, s31Var);
        s31Var.m7189Q();
        m8746c(zM8756p);
    }

    /* JADX INFO: renamed from: k */
    public final void m8751k(int i, int i2, int i3, int i4) {
        C0341f9 c0341f9 = this.f14779i;
        if (c0341f9.m3008j()) {
            DisplayMetrics displayMetrics = c0341f9.f3842j.getResources().getDisplayMetrics();
            c0341f9.m3009k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c0341f9.m3006h()) {
                c0341f9.m3002a();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8752l(int[] iArr, int i) {
        C0341f9 c0341f9 = this.f14779i;
        if (c0341f9.m3008j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0341f9.f3842j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c0341f9.f3838f = C0341f9.m2999b(iArrCopyOf);
                if (!c0341f9.m3007i()) {
                    pt1.m6580n(Arrays.toString(iArr), "None of the preset sizes is valid: ");
                    return;
                }
            } else {
                c0341f9.f3839g = false;
            }
            if (c0341f9.m3006h()) {
                c0341f9.m3002a();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m8753m(int i) {
        C0341f9 c0341f9 = this.f14779i;
        if (c0341f9.m3008j()) {
            if (i == 0) {
                c0341f9.f3833a = 0;
                c0341f9.f3836d = -1.0f;
                c0341f9.f3837e = -1.0f;
                c0341f9.f3835c = -1.0f;
                c0341f9.f3838f = new int[0];
                c0341f9.f3834b = false;
                return;
            }
            if (i != 1) {
                pt1.m6581o(hl0.m3740e(i, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = c0341f9.f3842j.getResources().getDisplayMetrics();
            c0341f9.m3009k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0341f9.m3006h()) {
                c0341f9.m3002a();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m8754n(ColorStateList colorStateList) {
        if (this.f14778h == null) {
            this.f14778h = new C0963vv();
        }
        C0963vv c0963vv = this.f14778h;
        c0963vv.f13555c = colorStateList;
        c0963vv.f13554b = colorStateList != null;
        this.f14772b = c0963vv;
        this.f14773c = c0963vv;
        this.f14774d = c0963vv;
        this.f14775e = c0963vv;
        this.f14776f = c0963vv;
        this.f14777g = c0963vv;
    }

    /* JADX INFO: renamed from: o */
    public final void m8755o(PorterDuff.Mode mode) {
        if (this.f14778h == null) {
            this.f14778h = new C0963vv();
        }
        C0963vv c0963vv = this.f14778h;
        c0963vv.f13556d = mode;
        c0963vv.f13553a = mode != null;
        this.f14772b = c0963vv;
        this.f14773c = c0963vv;
        this.f14774d = c0963vv;
        this.f14775e = c0963vv;
        this.f14776f = c0963vv;
        this.f14777g = c0963vv;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m8756p(Context context, s31 s31Var) {
        String string;
        int i;
        Typeface typeface;
        int i2 = this.f14780j;
        TypedArray typedArray = (TypedArray) s31Var.f11802c;
        this.f14780j = typedArray.getInt(2, i2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int i4 = typedArray.getInt(11, -1);
            this.f14781k = i4;
            if (i4 != -1) {
                this.f14780j &= 2;
            }
        }
        if (i3 >= 26 && typedArray.hasValue(13)) {
            this.f14783m = typedArray.getString(13);
        }
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.f14782l = null;
            int i5 = typedArray.hasValue(12) ? 12 : 10;
            int i6 = this.f14781k;
            int i7 = this.f14780j;
            if (!context.isRestricted()) {
                try {
                    Typeface typefaceM7214y = s31Var.m7214y(i5, this.f14780j, new C0791r8(this, i6, i7, new WeakReference(this.f14771a)));
                    if (typefaceM7214y != null) {
                        if (i3 < 28 || this.f14781k == -1) {
                            this.f14782l = typefaceM7214y;
                        } else {
                            this.f14782l = AbstractC0940v8.m7921a(Typeface.create(typefaceM7214y, 0), this.f14781k, (this.f14780j & 2) != 0);
                        }
                    }
                    this.f14784n = this.f14782l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f14782l == null && (string = typedArray.getString(i5)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f14781k == -1) {
                    this.f14782l = Typeface.create(string, this.f14780j);
                } else {
                    this.f14782l = AbstractC0940v8.m7921a(Typeface.create(string, 0), this.f14781k, (this.f14780j & 2) != 0);
                }
            }
        } else {
            if (!typedArray.hasValue(1)) {
                if (i3 < 28 || (i = this.f14781k) == -1 || (typeface = this.f14782l) == null) {
                    return false;
                }
                this.f14782l = AbstractC0940v8.m7921a(typeface, i, (this.f14780j & 2) != 0);
                return true;
            }
            this.f14784n = false;
            int i8 = typedArray.getInt(1, 1);
            if (i8 == 1) {
                this.f14782l = Typeface.SANS_SERIF;
                return true;
            }
            if (i8 == 2) {
                this.f14782l = Typeface.SERIF;
                return true;
            }
            if (i8 == 3) {
                this.f14782l = Typeface.MONOSPACE;
                return true;
            }
        }
        return true;
    }
}
