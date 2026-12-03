package p000;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: renamed from: is */
/* JADX INFO: loaded from: classes.dex */
public final class C0470is {

    /* JADX INFO: renamed from: B */
    public CharSequence f5747B;

    /* JADX INFO: renamed from: C */
    public CharSequence f5748C;

    /* JADX INFO: renamed from: D */
    public boolean f5749D;

    /* JADX INFO: renamed from: F */
    public float f5751F;

    /* JADX INFO: renamed from: G */
    public float f5752G;

    /* JADX INFO: renamed from: H */
    public float f5753H;

    /* JADX INFO: renamed from: I */
    public float f5754I;

    /* JADX INFO: renamed from: J */
    public float f5755J;

    /* JADX INFO: renamed from: K */
    public int f5756K;

    /* JADX INFO: renamed from: L */
    public int f5757L;

    /* JADX INFO: renamed from: M */
    public int[] f5758M;

    /* JADX INFO: renamed from: N */
    public boolean f5759N;

    /* JADX INFO: renamed from: O */
    public final TextPaint f5760O;

    /* JADX INFO: renamed from: P */
    public final TextPaint f5761P;

    /* JADX INFO: renamed from: Q */
    public TimeInterpolator f5762Q;

    /* JADX INFO: renamed from: R */
    public TimeInterpolator f5763R;

    /* JADX INFO: renamed from: S */
    public float f5764S;

    /* JADX INFO: renamed from: T */
    public float f5765T;

    /* JADX INFO: renamed from: U */
    public float f5766U;

    /* JADX INFO: renamed from: V */
    public ColorStateList f5767V;

    /* JADX INFO: renamed from: W */
    public float f5768W;

    /* JADX INFO: renamed from: X */
    public float f5769X;

    /* JADX INFO: renamed from: Y */
    public float f5770Y;

    /* JADX INFO: renamed from: Z */
    public StaticLayout f5771Z;

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f5772a;

    /* JADX INFO: renamed from: a0 */
    public float f5773a0;

    /* JADX INFO: renamed from: b */
    public float f5774b;

    /* JADX INFO: renamed from: b0 */
    public float f5775b0;

    /* JADX INFO: renamed from: c */
    public final Rect f5776c;

    /* JADX INFO: renamed from: c0 */
    public float f5777c0;

    /* JADX INFO: renamed from: d */
    public final Rect f5778d;

    /* JADX INFO: renamed from: d0 */
    public CharSequence f5779d0;

    /* JADX INFO: renamed from: e */
    public final RectF f5780e;

    /* JADX INFO: renamed from: j */
    public ColorStateList f5790j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f5792k;

    /* JADX INFO: renamed from: k0 */
    public boolean f5793k0;

    /* JADX INFO: renamed from: l */
    public int f5794l;

    /* JADX INFO: renamed from: m */
    public float f5795m;

    /* JADX INFO: renamed from: n */
    public float f5796n;

    /* JADX INFO: renamed from: o */
    public float f5797o;

    /* JADX INFO: renamed from: p */
    public float f5798p;

    /* JADX INFO: renamed from: q */
    public float f5799q;

    /* JADX INFO: renamed from: r */
    public float f5800r;

    /* JADX INFO: renamed from: s */
    public Typeface f5801s;

    /* JADX INFO: renamed from: t */
    public Typeface f5802t;

    /* JADX INFO: renamed from: u */
    public Typeface f5803u;

    /* JADX INFO: renamed from: v */
    public Typeface f5804v;

    /* JADX INFO: renamed from: w */
    public Typeface f5805w;

    /* JADX INFO: renamed from: x */
    public Typeface f5806x;

    /* JADX INFO: renamed from: y */
    public Typeface f5807y;

    /* JADX INFO: renamed from: z */
    public C0354fm f5808z;

    /* JADX INFO: renamed from: f */
    public int f5782f = 16;

    /* JADX INFO: renamed from: g */
    public int f5784g = 16;

    /* JADX INFO: renamed from: h */
    public float f5786h = 15.0f;

    /* JADX INFO: renamed from: i */
    public float f5788i = 15.0f;

    /* JADX INFO: renamed from: A */
    public final TextUtils.TruncateAt f5746A = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: E */
    public final boolean f5750E = true;

    /* JADX INFO: renamed from: e0 */
    public int f5781e0 = 1;

    /* JADX INFO: renamed from: f0 */
    public int f5783f0 = 1;

    /* JADX INFO: renamed from: g0 */
    public final float f5785g0 = 1.0f;

    /* JADX INFO: renamed from: h0 */
    public final int f5787h0 = 1;

    /* JADX INFO: renamed from: i0 */
    public int f5789i0 = -1;

    /* JADX INFO: renamed from: j0 */
    public int f5791j0 = -1;

    public C0470is(TextInputLayout textInputLayout) {
        this.f5772a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f5760O = textPaint;
        this.f5761P = new TextPaint(textPaint);
        this.f5778d = new Rect();
        this.f5776c = new Rect();
        this.f5780e = new RectF();
        m4209i(textInputLayout.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public static int m4201a(int i, float f, int i2) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), Math.round((Color.red(i2) * f) + (Color.red(i) * f2)), Math.round((Color.green(i2) * f) + (Color.green(i) * f2)), Math.round((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    /* JADX INFO: renamed from: h */
    public static float m4202h(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AbstractC0301e6.m2597a(f, f2, f3);
    }

    /* JADX INFO: renamed from: b */
    public final void m4203b() {
        float f = this.f5774b;
        Rect rect = this.f5776c;
        float f2 = rect.left;
        Rect rect2 = this.f5778d;
        float fM4202h = m4202h(f2, rect2.left, f, this.f5762Q);
        RectF rectF = this.f5780e;
        rectF.left = fM4202h;
        rectF.top = m4202h(this.f5795m, this.f5796n, f, this.f5762Q);
        rectF.right = m4202h(rect.right, rect2.right, f, this.f5762Q);
        rectF.bottom = m4202h(rect.bottom, rect2.bottom, f, this.f5762Q);
        this.f5799q = m4202h(this.f5797o, this.f5798p, f, this.f5762Q);
        this.f5800r = m4202h(this.f5795m, this.f5796n, f, this.f5762Q);
        m4205d(f, false);
        TextInputLayout textInputLayout = this.f5772a;
        textInputLayout.postInvalidateOnAnimation();
        float f3 = this.f5768W;
        float f4 = this.f5769X;
        TextPaint textPaint = this.f5760O;
        if (f3 != f4) {
            textPaint.setLetterSpacing(m4202h(f4, f3, f, AbstractC0301e6.f3343b));
        } else {
            textPaint.setLetterSpacing(f3);
        }
        jj0 jj0Var = AbstractC0301e6.f3343b;
        this.f5775b0 = 1.0f - m4202h(0.0f, 1.0f, 1.0f - f, jj0Var);
        textInputLayout.postInvalidateOnAnimation();
        this.f5777c0 = m4202h(1.0f, 0.0f, f, jj0Var);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f5792k;
        ColorStateList colorStateList2 = this.f5790j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m4201a(m4208g(colorStateList2), f, m4208g(this.f5792k)));
        } else {
            textPaint.setColor(m4208g(colorStateList));
        }
        this.f5753H = AbstractC0301e6.m2597a(0.0f, this.f5764S, f);
        this.f5754I = AbstractC0301e6.m2597a(0.0f, this.f5765T, f);
        this.f5755J = AbstractC0301e6.m2597a(0.0f, this.f5766U, f);
        int iM4201a = m4201a(0, f, m4208g(this.f5767V));
        this.f5756K = iM4201a;
        textPaint.setShadowLayer(this.f5753H, this.f5754I, this.f5755J, iM4201a);
        textInputLayout.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4204c(CharSequence charSequence) {
        boolean z = this.f5772a.getLayoutDirection() == 1;
        if (this.f5750E) {
            return (z ? yp2.f15079d : yp2.f15078c).m3087c(charSequence, charSequence.length());
        }
        return z;
    }

    /* JADX INFO: renamed from: d */
    public final void m4205d(float f, boolean z) {
        float f2;
        Typeface typeface;
        float f3;
        if (this.f5747B == null) {
            return;
        }
        float fWidth = this.f5778d.width();
        float fWidth2 = this.f5776c.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f2 = m4215o() ? this.f5788i : this.f5786h;
            f3 = m4215o() ? this.f5768W : this.f5769X;
            this.f5751F = m4215o() ? 1.0f : m4202h(this.f5786h, this.f5788i, f, this.f5763R) / this.f5786h;
            if (!m4215o()) {
                fWidth = fWidth2;
            }
            typeface = this.f5801s;
            fWidth2 = fWidth;
        } else {
            f2 = this.f5786h;
            float f4 = this.f5769X;
            typeface = this.f5804v;
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.f5751F = 1.0f;
            } else {
                this.f5751F = m4202h(this.f5786h, this.f5788i, f, this.f5763R) / this.f5786h;
            }
            float f5 = this.f5788i / this.f5786h;
            float f6 = fWidth2 * f5;
            if (!z && f6 > fWidth && m4215o()) {
                fWidth2 = Math.min(fWidth / f5, fWidth2);
            }
            f3 = f4;
        }
        int i = f < 0.5f ? this.f5781e0 : this.f5783f0;
        TextPaint textPaint = this.f5760O;
        boolean z2 = false;
        if (fWidth2 > 0.0f) {
            boolean z3 = this.f5752G != f2;
            boolean z4 = this.f5770Y != f3;
            boolean z5 = this.f5807y != typeface;
            StaticLayout staticLayout = this.f5771Z;
            boolean z6 = z3 || z4 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || (this.f5757L != i) || this.f5759N;
            this.f5752G = f2;
            this.f5770Y = f3;
            this.f5807y = typeface;
            this.f5759N = false;
            this.f5757L = i;
            textPaint.setLinearText(this.f5751F != 1.0f);
            z2 = z6;
        }
        if (this.f5748C == null || z2) {
            textPaint.setTextSize(this.f5752G);
            textPaint.setTypeface(this.f5807y);
            textPaint.setLetterSpacing(this.f5770Y);
            boolean zM4204c = m4204c(this.f5747B);
            this.f5749D = zM4204c;
            StaticLayout staticLayoutM4206e = m4206e(((this.f5781e0 > 1 || this.f5783f0 > 1) && !zM4204c) ? i : 1, textPaint, this.f5747B, fWidth2 * (m4215o() ? 1.0f : this.f5751F), this.f5749D);
            this.f5771Z = staticLayoutM4206e;
            this.f5748C = staticLayoutM4206e.getText();
        }
    }

    /* JADX INFO: renamed from: e */
    public final StaticLayout m4206e(int i, TextPaint textPaint, CharSequence charSequence, float f, boolean z) {
        Layout.Alignment alignment;
        if (i == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(this.f5782f, this.f5749D ? 1 : 0) & 7;
            if (absoluteGravity != 1) {
                boolean z2 = this.f5749D;
                if (absoluteGravity != 5) {
                    alignment = z2 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = z2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
        }
        xj2 xj2Var = new xj2(charSequence, textPaint, (int) f);
        xj2Var.f14461l = this.f5746A;
        xj2Var.f14460k = z;
        xj2Var.f14454e = alignment;
        xj2Var.f14459j = false;
        xj2Var.f14455f = i;
        xj2Var.f14456g = 0.0f;
        xj2Var.f14457h = this.f5785g0;
        xj2Var.f14458i = this.f5787h0;
        xj2Var.f14462m = null;
        StaticLayout staticLayoutM8565a = xj2Var.m8565a();
        staticLayoutM8565a.getClass();
        return staticLayoutM8565a;
    }

    /* JADX INFO: renamed from: f */
    public final float m4207f() {
        int i = this.f5789i0;
        if (i != -1) {
            return i;
        }
        float f = this.f5788i;
        TextPaint textPaint = this.f5761P;
        textPaint.setTextSize(f);
        textPaint.setTypeface(this.f5801s);
        textPaint.setLetterSpacing(this.f5768W);
        return -textPaint.ascent();
    }

    /* JADX INFO: renamed from: g */
    public final int m4208g(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f5758M;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: i */
    public final void m4209i(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f5803u;
            if (typeface != null) {
                this.f5802t = r43.m6903n(configuration, typeface);
            }
            Typeface typeface2 = this.f5806x;
            if (typeface2 != null) {
                this.f5805w = r43.m6903n(configuration, typeface2);
            }
            Typeface typeface3 = this.f5802t;
            if (typeface3 == null) {
                typeface3 = this.f5803u;
            }
            this.f5801s = typeface3;
            Typeface typeface4 = this.f5805w;
            if (typeface4 == null) {
                typeface4 = this.f5806x;
            }
            this.f5804v = typeface4;
            m4210j(true);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4210j(boolean z) {
        float fMeasureText;
        TextInputLayout textInputLayout = this.f5772a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z) {
            return;
        }
        m4205d(1.0f, z);
        CharSequence charSequence = this.f5748C;
        TextPaint textPaint = this.f5760O;
        if (charSequence != null && this.f5771Z != null) {
            boolean zM4215o = m4215o();
            CharSequence charSequenceEllipsize = this.f5748C;
            if (zM4215o) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, this.f5771Z.getWidth(), this.f5746A);
            }
            this.f5779d0 = charSequenceEllipsize;
        }
        CharSequence charSequence2 = this.f5779d0;
        if (charSequence2 != null) {
            this.f5773a0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f5773a0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f5784g, this.f5749D ? 1 : 0);
        int i = absoluteGravity & 112;
        Rect rect = this.f5778d;
        if (i == 48) {
            this.f5796n = rect.top;
        } else if (i != 80) {
            this.f5796n = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f5796n = textPaint.ascent() + rect.bottom;
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.f5798p = rect.centerX() - (this.f5773a0 / 2.0f);
        } else if (i2 != 5) {
            this.f5798p = rect.left;
        } else {
            this.f5798p = rect.right - this.f5773a0;
        }
        if (this.f5773a0 <= rect.width()) {
            float f = this.f5798p;
            float fMax = Math.max(0.0f, rect.left - f) + f;
            this.f5798p = fMax;
            this.f5798p = Math.min(0.0f, rect.right - (this.f5773a0 + fMax)) + fMax;
        }
        float f2 = this.f5788i;
        TextPaint textPaint2 = this.f5761P;
        textPaint2.setTextSize(f2);
        textPaint2.setTypeface(this.f5801s);
        textPaint2.setLetterSpacing(this.f5768W);
        if (textPaint2.descent() + (-textPaint2.ascent()) <= rect.height()) {
            float f3 = this.f5796n;
            float fMax2 = Math.max(0.0f, rect.top - f3) + f3;
            this.f5796n = fMax2;
            this.f5796n = Math.min(0.0f, rect.bottom - (m4207f() + fMax2)) + fMax2;
        }
        m4205d(0.0f, z);
        StaticLayout staticLayout = this.f5771Z;
        float height = staticLayout != null ? staticLayout.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f5771Z;
        if (staticLayout2 == null || this.f5781e0 <= 1) {
            CharSequence charSequence3 = this.f5748C;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f5771Z;
        this.f5794l = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f5782f, this.f5749D ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        Rect rect2 = this.f5776c;
        if (i3 == 48) {
            this.f5795m = rect2.top;
        } else if (i3 != 80) {
            this.f5795m = rect2.centerY() - (height / 2.0f);
        } else {
            this.f5795m = (rect2.bottom - height) + (this.f5793k0 ? textPaint.descent() : 0.0f);
        }
        int i4 = absoluteGravity2 & 8388615;
        if (i4 == 1) {
            this.f5797o = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i4 != 5) {
            this.f5797o = rect2.left;
        } else {
            this.f5797o = rect2.right - fMeasureText;
        }
        m4205d(this.f5774b, false);
        textInputLayout.postInvalidateOnAnimation();
        m4203b();
    }

    /* JADX INFO: renamed from: k */
    public final void m4211k(ColorStateList colorStateList) {
        if (this.f5792k == colorStateList && this.f5790j == colorStateList) {
            return;
        }
        this.f5792k = colorStateList;
        this.f5790j = colorStateList;
        m4210j(false);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4212l(Typeface typeface) {
        C0354fm c0354fm = this.f5808z;
        if (c0354fm != null) {
            c0354fm.f4034u = true;
        }
        if (this.f5803u == typeface) {
            return false;
        }
        this.f5803u = typeface;
        Typeface typefaceM6903n = r43.m6903n(this.f5772a.getContext().getResources().getConfiguration(), typeface);
        this.f5802t = typefaceM6903n;
        if (typefaceM6903n == null) {
            typefaceM6903n = this.f5803u;
        }
        this.f5801s = typefaceM6903n;
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m4213m(float f) {
        float fM2535b = e20.m2535b(f, 0.0f, 1.0f);
        if (fM2535b != this.f5774b) {
            this.f5774b = fM2535b;
            m4203b();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4214n(Typeface typeface) {
        boolean z;
        boolean zM4212l = m4212l(typeface);
        if (this.f5806x != typeface) {
            this.f5806x = typeface;
            Typeface typefaceM6903n = r43.m6903n(this.f5772a.getContext().getResources().getConfiguration(), typeface);
            this.f5805w = typefaceM6903n;
            if (typefaceM6903n == null) {
                typefaceM6903n = this.f5806x;
            }
            this.f5804v = typefaceM6903n;
            z = true;
        } else {
            z = false;
        }
        if (zM4212l || z) {
            m4210j(false);
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m4215o() {
        return this.f5783f0 == 1;
    }
}
