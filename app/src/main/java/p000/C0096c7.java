package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: c7 */
/* JADX INFO: loaded from: classes.dex */
public class C0096c7 extends CheckBox implements hr2 {

    /* JADX INFO: renamed from: a */
    public final C0302e7 f1582a;

    /* JADX INFO: renamed from: b */
    public final C0482j4 f1583b;

    /* JADX INFO: renamed from: c */
    public final C1051y8 f1584c;

    /* JADX INFO: renamed from: d */
    public C1013x7 f1585d;

    public C0096c7(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkboxStyle);
        iq2.m4192a(this, getContext());
        C0302e7 c0302e7 = new C0302e7(this);
        this.f1582a = c0302e7;
        c0302e7.m2604c(attributeSet, R.attr.checkboxStyle);
        C0482j4 c0482j4 = new C0482j4(this);
        this.f1583b = c0482j4;
        c0482j4.m4355m(attributeSet, R.attr.checkboxStyle);
        C1051y8 c1051y8 = new C1051y8(this);
        this.f1584c = c1051y8;
        c1051y8.m8749h(attributeSet, R.attr.checkboxStyle);
        getEmojiTextViewHelper().m8479b(attributeSet, R.attr.checkboxStyle);
    }

    private C1013x7 getEmojiTextViewHelper() {
        if (this.f1585d == null) {
            this.f1585d = new C1013x7(this);
        }
        return this.f1585d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C1051y8 c1051y8 = this.f1584c;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    @Override // p000.hr2
    public ColorStateList getSupportButtonTintList() {
        C0302e7 c0302e7 = this.f1582a;
        if (c0302e7 != null) {
            return c0302e7.f3356a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0302e7 c0302e7 = this.f1582a;
        if (c0302e7 != null) {
            return c0302e7.f3357b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1584c.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1584c.m8748g();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m8480c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0302e7 c0302e7 = this.f1582a;
        if (c0302e7 != null) {
            if (c0302e7.f3360e) {
                c0302e7.f3360e = false;
            } else {
                c0302e7.f3360e = true;
                c0302e7.m2602a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f1584c;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f1584c;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m8481d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m8478a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f1583b;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    @Override // p000.hr2
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0302e7 c0302e7 = this.f1582a;
        if (c0302e7 != null) {
            c0302e7.f3356a = colorStateList;
            c0302e7.f3358c = true;
            c0302e7.m2602a();
        }
    }

    @Override // p000.hr2
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0302e7 c0302e7 = this.f1582a;
        if (c0302e7 != null) {
            c0302e7.f3357b = mode;
            c0302e7.f3359d = true;
            c0302e7.m2602a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f1584c;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f1584c;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(xk1.m8590h(getContext(), i));
    }
}
