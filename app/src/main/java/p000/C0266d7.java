package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: d7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0266d7 extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    public final C0302e7 f2876a;

    /* JADX INFO: renamed from: b */
    public final C0482j4 f2877b;

    /* JADX INFO: renamed from: c */
    public final C1051y8 f2878c;

    /* JADX INFO: renamed from: d */
    public C1013x7 f2879d;

    public C0266d7(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        iq2.m4192a(this, getContext());
        C1051y8 c1051y8 = new C1051y8(this);
        this.f2878c = c1051y8;
        c1051y8.m8749h(attributeSet, R.attr.checkedTextViewStyle);
        c1051y8.m8745b();
        C0482j4 c0482j4 = new C0482j4(this);
        this.f2877b = c0482j4;
        c0482j4.m4355m(attributeSet, R.attr.checkedTextViewStyle);
        this.f2876a = new C0302e7(this);
        Context context2 = getContext();
        int[] iArr = k32.f6516l;
        s31 s31VarM7171L = s31.m7171L(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        fz2.m3212l(this, getContext(), iArr, attributeSet, (TypedArray) s31VarM7171L.f11802c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(xk1.m8590h(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(xk1.m8590h(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(xk1.m8590h(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(s31VarM7171L.m7211v(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(pc0.m6445c(typedArray.getInt(3, -1), null));
            }
            s31VarM7171L.m7189Q();
            getEmojiTextViewHelper().m8479b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            s31VarM7171L.m7189Q();
            throw th;
        }
    }

    private C1013x7 getEmojiTextViewHelper() {
        if (this.f2879d == null) {
            this.f2879d = new C1013x7(this);
        }
        return this.f2879d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1051y8 c1051y8 = this.f2878c;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C0302e7 c0302e7 = this.f2876a;
        if (c0302e7 != null) {
            c0302e7.m2603b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zx0.m9281C(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0302e7 c0302e7 = this.f2876a;
        if (c0302e7 != null) {
            return c0302e7.f3356a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0302e7 c0302e7 = this.f2876a;
        if (c0302e7 != null) {
            return c0302e7.f3357b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2878c.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2878c.m8748g();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        mb1.m5313u(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m8480c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0302e7 c0302e7 = this.f2876a;
        if (c0302e7 != null) {
            if (c0302e7.f3360e) {
                c0302e7.f3360e = false;
            } else {
                c0302e7.f3360e = true;
                c0302e7.m2603b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f2878c;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f2878c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f2877b;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0302e7 c0302e7 = this.f2876a;
        if (c0302e7 != null) {
            c0302e7.f3356a = colorStateList;
            c0302e7.f3358c = true;
            c0302e7.m2603b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0302e7 c0302e7 = this.f2876a;
        if (c0302e7 != null) {
            c0302e7.f3357b = mode;
            c0302e7.f3359d = true;
            c0302e7.m2603b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f2878c;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f2878c;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1051y8 c1051y8 = this.f2878c;
        if (c1051y8 != null) {
            c1051y8.m8750i(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(xk1.m8590h(getContext(), i));
    }
}
