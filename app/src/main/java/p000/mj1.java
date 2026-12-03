package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.focus.FocusRingDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class mj1 {

    /* JADX INFO: renamed from: a */
    public final MaterialButton f7842a;

    /* JADX INFO: renamed from: b */
    public rf2 f7843b;

    /* JADX INFO: renamed from: c */
    public xi2 f7844c;

    /* JADX INFO: renamed from: d */
    public ij1 f7845d;

    /* JADX INFO: renamed from: e */
    public int f7846e;

    /* JADX INFO: renamed from: f */
    public int f7847f;

    /* JADX INFO: renamed from: g */
    public int f7848g;

    /* JADX INFO: renamed from: h */
    public int f7849h;

    /* JADX INFO: renamed from: i */
    public int f7850i;

    /* JADX INFO: renamed from: j */
    public int f7851j;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f7852k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f7853l;

    /* JADX INFO: renamed from: m */
    public ColorStateList f7854m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f7855n;

    /* JADX INFO: renamed from: o */
    public sj1 f7856o;

    /* JADX INFO: renamed from: s */
    public boolean f7860s;

    /* JADX INFO: renamed from: u */
    public RippleDrawable f7862u;

    /* JADX INFO: renamed from: v */
    public int f7863v;

    /* JADX INFO: renamed from: p */
    public boolean f7857p = false;

    /* JADX INFO: renamed from: q */
    public boolean f7858q = false;

    /* JADX INFO: renamed from: r */
    public boolean f7859r = false;

    /* JADX INFO: renamed from: t */
    public boolean f7861t = true;

    public mj1(MaterialButton materialButton, rf2 rf2Var) {
        this.f7842a = materialButton;
        this.f7843b = rf2Var;
    }

    /* JADX INFO: renamed from: a */
    public final sj1 m5354a(boolean z) {
        RippleDrawable rippleDrawable = this.f7862u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (sj1) ((LayerDrawable) ((InsetDrawable) this.f7862u.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m5355b(int i, int i2, int i3, int i4) {
        MaterialButton materialButton = this.f7842a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i5 = this.f7846e;
        int i6 = this.f7848g;
        int i7 = this.f7847f;
        int i8 = this.f7849h;
        this.f7846e = i;
        this.f7848g = i2;
        this.f7847f = i3;
        this.f7849h = i4;
        if (!this.f7858q) {
            m5356c();
        }
        materialButton.setPaddingRelative((paddingStart + i) - i5, (paddingTop + i2) - i6, (paddingEnd + i3) - i7, (paddingBottom + i4) - i8);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112 A[LOOP:0: B:41:0x0100->B:46:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x010e A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m5356c() {
        LayerDrawable layerDrawable;
        Drawable drawable;
        sj1 sj1Var = new sj1(this.f7843b);
        xi2 xi2Var = this.f7844c;
        if (xi2Var != null) {
            sj1Var.m7305l(xi2Var);
        }
        ij1 ij1Var = this.f7845d;
        if (ij1Var != null) {
            sj1Var.f11996J = ij1Var;
        }
        MaterialButton materialButton = this.f7842a;
        Context context = materialButton.getContext();
        sj1Var.m7303j(context);
        sj1Var.setTintList(this.f7853l);
        PorterDuff.Mode mode = this.f7852k;
        if (mode != null) {
            sj1Var.setTintMode(mode);
        }
        float f = this.f7851j;
        ColorStateList colorStateList = this.f7854m;
        sj1Var.f11998b.f11012j = f;
        sj1Var.invalidateSelf();
        qj1 qj1Var = sj1Var.f11998b;
        if (qj1Var.f11006d != colorStateList) {
            qj1Var.f11006d = colorStateList;
            sj1Var.onStateChange(sj1Var.getState());
        }
        sj1 sj1Var2 = new sj1(this.f7843b);
        xi2 xi2Var2 = this.f7844c;
        if (xi2Var2 != null) {
            sj1Var2.m7305l(xi2Var2);
        }
        sj1Var2.setTint(0);
        float f2 = this.f7851j;
        int iM8843k = this.f7857p ? ye3.m8843k(materialButton, R.attr.colorSurface) : 0;
        sj1Var2.f11998b.f11012j = f2;
        sj1Var2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM8843k);
        qj1 qj1Var2 = sj1Var2.f11998b;
        if (qj1Var2.f11006d != colorStateListValueOf) {
            qj1Var2.f11006d = colorStateListValueOf;
            sj1Var2.onStateChange(sj1Var2.getState());
        }
        sj1 sj1Var3 = new sj1(this.f7843b);
        this.f7856o = sj1Var3;
        xi2 xi2Var3 = this.f7844c;
        if (xi2Var3 != null) {
            sj1Var3.m7305l(xi2Var3);
        }
        this.f7856o.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(ia2.m3995b(this.f7855n), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{sj1Var2, sj1Var}), this.f7846e, this.f7848g, this.f7847f, this.f7849h), this.f7856o);
        this.f7862u = rippleDrawable;
        FocusRingDrawable focusRingDrawable = null;
        FocusRingDrawable.m1599e(context, rippleDrawable, null);
        materialButton.setInternalBackground(this.f7862u);
        sj1 sj1VarM5354a = m5354a(false);
        if (sj1VarM5354a != null) {
            sj1VarM5354a.m7306m(this.f7863v);
            sj1VarM5354a.setState(materialButton.getDrawableState());
        }
        Drawable background = materialButton.getBackground();
        if (background instanceof FocusRingDrawable) {
            focusRingDrawable = (FocusRingDrawable) background;
        } else if (background instanceof DrawableWrapper) {
            Drawable drawable2 = ((DrawableWrapper) background).getDrawable();
            if (drawable2 instanceof FocusRingDrawable) {
                focusRingDrawable = (FocusRingDrawable) drawable2;
            } else if (background instanceof LayerDrawable) {
                layerDrawable = (LayerDrawable) background;
                for (int i = 0; i < layerDrawable.getNumberOfLayers(); i++) {
                    drawable = layerDrawable.getDrawable(i);
                    if (drawable instanceof FocusRingDrawable) {
                        focusRingDrawable = (FocusRingDrawable) drawable;
                        break;
                    }
                }
            }
        } else if (background instanceof LayerDrawable) {
            layerDrawable = (LayerDrawable) background;
            while (i < layerDrawable.getNumberOfLayers()) {
                drawable = layerDrawable.getDrawable(i);
                if (drawable instanceof FocusRingDrawable) {
                    focusRingDrawable = (FocusRingDrawable) drawable;
                    break;
                }
            }
        }
        if (focusRingDrawable != null) {
            focusRingDrawable.f2117n = new WeakReference(sj1VarM5354a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX INFO: renamed from: d */
    public final void m5357d() {
        dg2 dg2Var;
        sj1 sj1VarM5354a = m5354a(false);
        if (sj1VarM5354a != null) {
            sj1VarM5354a.m7308o(this.f7843b);
            xi2 xi2Var = this.f7844c;
            if (xi2Var != null) {
                sj1VarM5354a.m7305l(xi2Var);
            }
        }
        sj1 sj1VarM5354a2 = m5354a(true);
        if (sj1VarM5354a2 != null) {
            sj1VarM5354a2.m7308o(this.f7843b);
            xi2 xi2Var2 = this.f7844c;
            if (xi2Var2 != null) {
                sj1VarM5354a2.m7305l(xi2Var2);
            }
        }
        RippleDrawable rippleDrawable = this.f7862u;
        if (rippleDrawable != null) {
            Object objFindDrawableByLayerId = rippleDrawable.findDrawableByLayerId(android.R.id.mask);
            if (objFindDrawableByLayerId instanceof dg2) {
                dg2Var = (dg2) objFindDrawableByLayerId;
            } else {
                dg2Var = null;
            }
        } else {
            dg2Var = null;
        }
        if (dg2Var != null) {
            boolean z = dg2Var instanceof sj1;
            rf2 rf2Var = this.f7843b;
            if (!z) {
                dg2Var.setShapeAppearanceModel(rf2Var.mo6988c());
                return;
            }
            sj1 sj1Var = (sj1) dg2Var;
            sj1Var.m7308o(rf2Var);
            xi2 xi2Var3 = this.f7844c;
            if (xi2Var3 != null) {
                sj1Var.m7305l(xi2Var3);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5358e() {
        sj1 sj1VarM5354a = m5354a(false);
        sj1 sj1VarM5354a2 = m5354a(true);
        if (sj1VarM5354a != null) {
            float f = this.f7851j;
            ColorStateList colorStateList = this.f7854m;
            sj1VarM5354a.f11998b.f11012j = f;
            sj1VarM5354a.invalidateSelf();
            qj1 qj1Var = sj1VarM5354a.f11998b;
            if (qj1Var.f11006d != colorStateList) {
                qj1Var.f11006d = colorStateList;
                sj1VarM5354a.onStateChange(sj1VarM5354a.getState());
            }
            if (sj1VarM5354a2 != null) {
                float f2 = this.f7851j;
                int iM8843k = this.f7857p ? ye3.m8843k(this.f7842a, R.attr.colorSurface) : 0;
                sj1VarM5354a2.f11998b.f11012j = f2;
                sj1VarM5354a2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM8843k);
                qj1 qj1Var2 = sj1VarM5354a2.f11998b;
                if (qj1Var2.f11006d != colorStateListValueOf) {
                    qj1Var2.f11006d = colorStateListValueOf;
                    sj1VarM5354a2.onStateChange(sj1VarM5354a2.getState());
                }
            }
        }
    }
}
