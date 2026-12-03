package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: g9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0378g9 extends ToggleButton {

    /* JADX INFO: renamed from: a */
    public final C0482j4 f4400a;

    /* JADX INFO: renamed from: b */
    public final C1051y8 f4401b;

    /* JADX INFO: renamed from: c */
    public C1013x7 f4402c;

    public C0378g9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        iq2.m4192a(this, getContext());
        C0482j4 c0482j4 = new C0482j4(this);
        this.f4400a = c0482j4;
        c0482j4.m4355m(attributeSet, R.attr.buttonStyleToggle);
        C1051y8 c1051y8 = new C1051y8(this);
        this.f4401b = c1051y8;
        c1051y8.m8749h(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().m8479b(attributeSet, R.attr.buttonStyleToggle);
    }

    private C1013x7 getEmojiTextViewHelper() {
        if (this.f4402c == null) {
            this.f4402c = new C1013x7(this);
        }
        return this.f4402c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C1051y8 c1051y8 = this.f4401b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f4401b.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f4401b.m8748g();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m8480c(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f4401b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f4401b;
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
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f4400a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f4401b;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f4401b;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }
}
