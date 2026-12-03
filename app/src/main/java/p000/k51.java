package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k51 {

    /* JADX INFO: renamed from: A */
    public ColorStateList f6572A;

    /* JADX INFO: renamed from: B */
    public Typeface f6573B;

    /* JADX INFO: renamed from: a */
    public final int f6574a;

    /* JADX INFO: renamed from: b */
    public final int f6575b;

    /* JADX INFO: renamed from: c */
    public final int f6576c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f6577d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f6578e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f6579f;

    /* JADX INFO: renamed from: g */
    public final Context f6580g;

    /* JADX INFO: renamed from: h */
    public final TextInputLayout f6581h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f6582i;

    /* JADX INFO: renamed from: j */
    public int f6583j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f6584k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f6585l;

    /* JADX INFO: renamed from: m */
    public final float f6586m;

    /* JADX INFO: renamed from: n */
    public int f6587n;

    /* JADX INFO: renamed from: o */
    public int f6588o;

    /* JADX INFO: renamed from: p */
    public CharSequence f6589p;

    /* JADX INFO: renamed from: q */
    public boolean f6590q;

    /* JADX INFO: renamed from: r */
    public C0098c9 f6591r;

    /* JADX INFO: renamed from: s */
    public CharSequence f6592s;

    /* JADX INFO: renamed from: t */
    public int f6593t;

    /* JADX INFO: renamed from: u */
    public int f6594u;

    /* JADX INFO: renamed from: v */
    public ColorStateList f6595v;

    /* JADX INFO: renamed from: w */
    public CharSequence f6596w;

    /* JADX INFO: renamed from: x */
    public boolean f6597x;

    /* JADX INFO: renamed from: y */
    public C0098c9 f6598y;

    /* JADX INFO: renamed from: z */
    public int f6599z;

    public k51(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f6580g = context;
        this.f6581h = textInputLayout;
        this.f6586m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f6574a = zx0.m9303v(context, R.attr.motionDurationShort4, 217);
        this.f6575b = zx0.m9303v(context, R.attr.motionDurationMedium4, 167);
        this.f6576c = zx0.m9303v(context, R.attr.motionDurationShort4, 167);
        this.f6577d = zx0.m9304w(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC0301e6.f3345d);
        LinearInterpolator linearInterpolator = AbstractC0301e6.f3342a;
        this.f6578e = zx0.m9304w(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f6579f = zx0.m9304w(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    /* JADX INFO: renamed from: a */
    public final void m4644a(C0098c9 c0098c9, int i) {
        if (this.f6582i == null && this.f6584k == null) {
            Context context = this.f6580g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f6582i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f6582i;
            TextInputLayout textInputLayout = this.f6581h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f6584k = new FrameLayout(context);
            this.f6582i.addView(this.f6584k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                m4645b();
            }
        }
        if (i == 0 || i == 1) {
            this.f6584k.setVisibility(0);
            this.f6584k.addView(c0098c9);
        } else {
            this.f6582i.addView(c0098c9, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f6582i.setVisibility(0);
        this.f6583j++;
    }

    /* JADX INFO: renamed from: b */
    public final void m4645b() {
        if (this.f6582i != null) {
            TextInputLayout textInputLayout = this.f6581h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f6580g;
                boolean zM3807k = ho3.m3807k(context);
                LinearLayout linearLayout = this.f6582i;
                int paddingStart = editText.getPaddingStart();
                if (zM3807k) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zM3807k) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zM3807k) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4646c() {
        AnimatorSet animatorSet = this.f6585l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4647d(ArrayList arrayList, boolean z, C0098c9 c0098c9, int i, int i2, int i3) {
        if (c0098c9 == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            boolean z2 = i3 == i;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0098c9, (Property<C0098c9, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
            int i4 = this.f6576c;
            objectAnimatorOfFloat.setDuration(z2 ? this.f6575b : i4);
            objectAnimatorOfFloat.setInterpolator(z2 ? this.f6578e : this.f6579f);
            if (i == i3 && i2 != 0) {
                objectAnimatorOfFloat.setStartDelay(i4);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c0098c9, (Property<C0098c9, Float>) View.TRANSLATION_Y, -this.f6586m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f6574a);
            objectAnimatorOfFloat2.setInterpolator(this.f6577d);
            objectAnimatorOfFloat2.setStartDelay(i4);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final TextView m4648e(int i) {
        if (i == 1) {
            return this.f6591r;
        }
        if (i != 2) {
            return null;
        }
        return this.f6598y;
    }

    /* JADX INFO: renamed from: f */
    public final void m4649f() {
        this.f6589p = null;
        m4646c();
        if (this.f6587n == 1) {
            if (!this.f6597x || TextUtils.isEmpty(this.f6596w)) {
                this.f6588o = 0;
            } else {
                this.f6588o = 2;
            }
        }
        m4652i(this.f6587n, this.f6588o, m4651h(this.f6591r, ""));
    }

    /* JADX INFO: renamed from: g */
    public final void m4650g(C0098c9 c0098c9, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f6582i;
        if (linearLayout == null) {
            return;
        }
        if ((i == 0 || i == 1) && (frameLayout = this.f6584k) != null) {
            frameLayout.removeView(c0098c9);
        } else {
            linearLayout.removeView(c0098c9);
        }
        int i2 = this.f6583j - 1;
        this.f6583j = i2;
        LinearLayout linearLayout2 = this.f6582i;
        if (i2 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4651h(C0098c9 c0098c9, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f6581h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f6588o == this.f6587n && c0098c9 != null && TextUtils.equals(c0098c9.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m4652i(int i, int i2, boolean z) {
        TextView textViewM4648e;
        TextView textViewM4648e2;
        k51 k51Var = this;
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            k51Var.f6585l = animatorSet;
            ArrayList arrayList = new ArrayList();
            k51Var.m4647d(arrayList, k51Var.f6597x, k51Var.f6598y, 2, i, i2);
            k51Var.m4647d(arrayList, k51Var.f6590q, k51Var.f6591r, 1, i, i2);
            int size = arrayList.size();
            long jMax = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Animator animator = (Animator) arrayList.get(i3);
                jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(jMax);
            arrayList.add(0, valueAnimatorOfInt);
            animatorSet.playTogether(arrayList);
            j51 j51Var = new j51(this, i2, m4648e(i), i, k51Var.m4648e(i2));
            k51Var = this;
            animatorSet.addListener(j51Var);
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (textViewM4648e2 = k51Var.m4648e(i2)) != null) {
                textViewM4648e2.setVisibility(0);
                textViewM4648e2.setAlpha(1.0f);
            }
            if (i != 0 && (textViewM4648e = m4648e(i)) != null) {
                textViewM4648e.setVisibility(4);
                if (i == 1) {
                    textViewM4648e.setText((CharSequence) null);
                }
            }
            k51Var.f6587n = i2;
        }
        TextInputLayout textInputLayout = k51Var.f6581h;
        textInputLayout.m1635t();
        textInputLayout.m1638w(z, false);
        textInputLayout.m1641z();
    }
}
