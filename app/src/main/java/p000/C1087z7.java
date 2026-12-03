package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: z7 */
/* JADX INFO: loaded from: classes.dex */
public class C1087z7 extends ImageView {

    /* JADX INFO: renamed from: a */
    public final C0482j4 f15278a;

    /* JADX INFO: renamed from: b */
    public final d10 f15279b;

    /* JADX INFO: renamed from: c */
    public boolean f15280c;

    public C1087z7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15280c = false;
        iq2.m4192a(this, getContext());
        C0482j4 c0482j4 = new C0482j4(this);
        this.f15278a = c0482j4;
        c0482j4.m4355m(attributeSet, i);
        d10 d10Var = new d10(this);
        this.f15279b = d10Var;
        d10Var.m2148e(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        d10 d10Var = this.f15279b;
        if (d10Var != null) {
            d10Var.m2145a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0963vv c0963vv;
        d10 d10Var = this.f15279b;
        if (d10Var == null || (c0963vv = (C0963vv) d10Var.f2811d) == null) {
            return null;
        }
        return (ColorStateList) c0963vv.f13555c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0963vv c0963vv;
        d10 d10Var = this.f15279b;
        if (d10Var == null || (c0963vv = (C0963vv) d10Var.f2811d) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0963vv.f13556d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f15279b.f2810c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        d10 d10Var = this.f15279b;
        if (d10Var != null) {
            d10Var.m2145a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        d10 d10Var = this.f15279b;
        if (d10Var != null && drawable != null && !this.f15280c) {
            d10Var.f2809b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (d10Var != null) {
            d10Var.m2145a();
            if (this.f15280c) {
                return;
            }
            ImageView imageView = (ImageView) d10Var.f2810c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(d10Var.f2809b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f15280c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        d10 d10Var = this.f15279b;
        if (d10Var != null) {
            ImageView imageView = (ImageView) d10Var.f2810c;
            if (i != 0) {
                Drawable drawableM8590h = xk1.m8590h(imageView.getContext(), i);
                if (drawableM8590h != null) {
                    pc0.m6443a(drawableM8590h);
                }
                imageView.setImageDrawable(drawableM8590h);
            } else {
                imageView.setImageDrawable(null);
            }
            d10Var.m2145a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        d10 d10Var = this.f15279b;
        if (d10Var != null) {
            d10Var.m2145a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f15278a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        d10 d10Var = this.f15279b;
        if (d10Var != null) {
            if (((C0963vv) d10Var.f2811d) == null) {
                d10Var.f2811d = new C0963vv();
            }
            C0963vv c0963vv = (C0963vv) d10Var.f2811d;
            c0963vv.f13555c = colorStateList;
            c0963vv.f13554b = true;
            d10Var.m2145a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        d10 d10Var = this.f15279b;
        if (d10Var != null) {
            if (((C0963vv) d10Var.f2811d) == null) {
                d10Var.f2811d = new C0963vv();
            }
            C0963vv c0963vv = (C0963vv) d10Var.f2811d;
            c0963vv.f13556d = mode;
            c0963vv.f13553a = true;
            d10Var.m2145a();
        }
    }

    public C1087z7(Context context) {
        this(context, null, 0);
    }
}
