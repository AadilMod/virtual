package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.MultiAutoCompleteTextView;

/* JADX INFO: renamed from: a8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0009a8 extends MultiAutoCompleteTextView {

    /* JADX INFO: renamed from: d */
    public static final int[] f95d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a */
    public final C0482j4 f96a;

    /* JADX INFO: renamed from: b */
    public final C1051y8 f97b;

    /* JADX INFO: renamed from: c */
    public final C0097c8 f98c;

    public C0009a8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.aadil.virtual.R.attr.autoCompleteTextViewStyle);
        iq2.m4192a(this, getContext());
        s31 s31VarM7171L = s31.m7171L(getContext(), attributeSet, f95d, com.aadil.virtual.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) s31VarM7171L.f11802c).hasValue(0)) {
            setDropDownBackgroundDrawable(s31VarM7171L.m7212w(0));
        }
        s31VarM7171L.m7189Q();
        C0482j4 c0482j4 = new C0482j4(this);
        this.f96a = c0482j4;
        c0482j4.m4355m(attributeSet, com.aadil.virtual.R.attr.autoCompleteTextViewStyle);
        C1051y8 c1051y8 = new C1051y8(this);
        this.f97b = c1051y8;
        c1051y8.m8749h(attributeSet, com.aadil.virtual.R.attr.autoCompleteTextViewStyle);
        c1051y8.m8745b();
        C0097c8 c0097c8 = new C0097c8((EditText) this, 11);
        this.f98c = c0097c8;
        c0097c8.mo1337n(attributeSet, com.aadil.virtual.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerM1334k = c0097c8.m1334k(keyListener);
        if (keyListenerM1334k == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM1334k);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C1051y8 c1051y8 = this.f97b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f97b.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f97b.m8748g();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        mb1.m5313u(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.f98c.m1338o(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f97b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f97b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(xk1.m8590h(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f98c.m1324B(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f98c.m1334k(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f96a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f97b;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f97b;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1051y8 c1051y8 = this.f97b;
        if (c1051y8 != null) {
            c1051y8.m8750i(context, i);
        }
    }
}
