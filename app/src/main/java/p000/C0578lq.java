package p000;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.aadil.virtual.R;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: renamed from: lq */
/* JADX INFO: loaded from: classes.dex */
public final class C0578lq extends ag0 {

    /* JADX INFO: renamed from: e */
    public final int f7408e;

    /* JADX INFO: renamed from: f */
    public final int f7409f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f7410g;

    /* JADX INFO: renamed from: h */
    public final TimeInterpolator f7411h;

    /* JADX INFO: renamed from: i */
    public EditText f7412i;

    /* JADX INFO: renamed from: j */
    public final ViewOnClickListenerC1061yi f7413j;

    /* JADX INFO: renamed from: k */
    public final ViewOnFocusChangeListenerC0468iq f7414k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f7415l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f7416m;

    public C0578lq(zf0 zf0Var) {
        super(zf0Var);
        this.f7413j = new ViewOnClickListenerC1061yi(this, 1);
        this.f7414k = new ViewOnFocusChangeListenerC0468iq(this, 0);
        this.f7408e = zx0.m9303v(zf0Var.getContext(), R.attr.motionDurationShort3, 100);
        this.f7409f = zx0.m9303v(zf0Var.getContext(), R.attr.motionDurationShort3, 150);
        this.f7410g = zx0.m9304w(zf0Var.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0301e6.f3342a);
        this.f7411h = zx0.m9304w(zf0Var.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0301e6.f3345d);
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: a */
    public final void mo183a() {
        if (this.f265b.f15457v != null) {
            return;
        }
        m5124s(m5125t());
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: c */
    public final int mo185c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: d */
    public final int mo186d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: e */
    public final View.OnFocusChangeListener mo187e() {
        return this.f7414k;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo188f() {
        return this.f7413j;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: g */
    public final View.OnFocusChangeListener mo189g() {
        return this.f7414k;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: l */
    public final void mo194l(EditText editText) {
        this.f7412i = editText;
        this.f264a.setEndIconVisible(m5125t());
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: o */
    public final void mo197o(boolean z) {
        if (this.f265b.f15457v == null) {
            return;
        }
        m5124s(z);
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: q */
    public final void mo199q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f7411h);
        valueAnimatorOfFloat.setDuration(this.f7409f);
        final int i = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jq

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0578lq f6315b;

            {
                this.f6315b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                C0578lq c0578lq = this.f6315b;
                switch (i2) {
                    case 0:
                        c0578lq.f267d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0578lq.f267d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f7410g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i2 = this.f7408e;
        valueAnimatorOfFloat2.setDuration(i2);
        final int i3 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jq

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0578lq f6315b;

            {
                this.f6315b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i3;
                C0578lq c0578lq = this.f6315b;
                switch (i4) {
                    case 0:
                        c0578lq.f267d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0578lq.f267d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f7415l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f7415l.addListener(new C0541kq(this, i3));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i2);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jq

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0578lq f6315b;

            {
                this.f6315b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i3;
                C0578lq c0578lq = this.f6315b;
                switch (i4) {
                    case 0:
                        c0578lq.f267d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0578lq.f267d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.f7416m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new C0541kq(this, i));
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: r */
    public final void mo200r() {
        EditText editText = this.f7412i;
        if (editText != null) {
            editText.post(new RunnableC0590m1(this, 9));
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m5124s(boolean z) {
        boolean z2 = this.f265b.m9150c() == z;
        if (z && !this.f7415l.isRunning()) {
            this.f7416m.cancel();
            this.f7415l.start();
            if (z2) {
                this.f7415l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.f7415l.cancel();
        this.f7416m.start();
        if (z2) {
            this.f7416m.end();
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m5125t() {
        EditText editText = this.f7412i;
        if (editText == null) {
            return false;
        }
        return (editText.hasFocus() || this.f267d.hasFocus()) && ((this.f7412i.getText().length() > 0) || (this.f265b.f15457v != null));
    }
}
