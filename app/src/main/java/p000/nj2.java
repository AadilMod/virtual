package p000;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.aadil.virtual.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class nj2 extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f8498a;

    /* JADX INFO: renamed from: b */
    public final C0098c9 f8499b;

    /* JADX INFO: renamed from: c */
    public CharSequence f8500c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f8501d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f8502e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f8503f;

    /* JADX INFO: renamed from: m */
    public int f8504m;

    /* JADX INFO: renamed from: n */
    public ImageView.ScaleType f8505n;

    /* JADX INFO: renamed from: o */
    public View.OnLongClickListener f8506o;

    /* JADX INFO: renamed from: p */
    public boolean f8507p;

    public nj2(TextInputLayout textInputLayout, s31 s31Var) {
        super(textInputLayout.getContext());
        this.f8498a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f8501d = checkableImageButton;
        C0098c9 c0098c9 = new C0098c9(getContext(), null);
        this.f8499b = c0098c9;
        if (ho3.m3807k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f8506o;
        checkableImageButton.setOnClickListener(null);
        iw2.m4234F(checkableImageButton, onLongClickListener);
        this.f8506o = null;
        checkableImageButton.setOnLongClickListener(null);
        iw2.m4234F(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) s31Var.f11802c;
        if (typedArray.hasValue(70)) {
            this.f8502e = ho3.m3802f(getContext(), s31Var, 70);
        }
        if (typedArray.hasValue(71)) {
            this.f8503f = dy0.m2466s(typedArray.getInt(71, -1), null);
        }
        if (typedArray.hasValue(67)) {
            m5632c(s31Var.m7212w(67));
            if (typedArray.hasValue(66)) {
                m5631b(typedArray.getText(66));
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(65, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(68, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            pt1.m6581o("startIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.f8504m) {
            this.f8504m = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(69)) {
            ImageView.ScaleType scaleTypeM4258h = iw2.m4258h(typedArray.getInt(69, -1));
            this.f8505n = scaleTypeM4258h;
            checkableImageButton.setScaleType(scaleTypeM4258h);
        }
        c0098c9.setVisibility(8);
        c0098c9.setId(R.id.textinput_prefix_text);
        c0098c9.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        c0098c9.setAccessibilityLiveRegion(1);
        c0098c9.setTextAppearance(typedArray.getResourceId(61, 0));
        if (typedArray.hasValue(62)) {
            c0098c9.setTextColor(s31Var.m7211v(62));
        }
        CharSequence text = typedArray.getText(60);
        this.f8500c = TextUtils.isEmpty(text) ? null : text;
        c0098c9.setText(text);
        m5635f();
        addView(checkableImageButton);
        addView(c0098c9);
        checkableImageButton.setOnFocusableChangedListener(new ij1(this, 11));
    }

    /* JADX INFO: renamed from: a */
    public final int m5630a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f8501d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        return this.f8499b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    /* JADX INFO: renamed from: b */
    public final void m5631b(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f8501d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            iw2.m4238J(checkableImageButton, this.f8506o, charSequence);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5632c(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f8501d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f8502e;
            PorterDuff.Mode mode = this.f8503f;
            TextInputLayout textInputLayout = this.f8498a;
            iw2.m4253b(textInputLayout, checkableImageButton, colorStateList, mode);
            m5633d(true);
            iw2.m4232D(textInputLayout, checkableImageButton, this.f8502e);
            return;
        }
        m5633d(false);
        View.OnLongClickListener onLongClickListener = this.f8506o;
        checkableImageButton.setOnClickListener(null);
        iw2.m4234F(checkableImageButton, onLongClickListener);
        this.f8506o = null;
        checkableImageButton.setOnLongClickListener(null);
        iw2.m4234F(checkableImageButton, null);
        m5631b(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m5633d(boolean z) {
        EditText editText;
        CheckableImageButton checkableImageButton = this.f8501d;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            if (!z && checkableImageButton.hasFocus() && (editText = this.f8498a.getEditText()) != null) {
                editText.requestFocus();
            }
            checkableImageButton.setVisibility(z ? 0 : 8);
            m5634e();
            m5635f();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5634e() {
        EditText editText = this.f8498a.f2218e;
        if (editText == null) {
            return;
        }
        this.f8499b.setPaddingRelative(this.f8501d.getVisibility() == 0 ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: f */
    public final void m5635f() {
        int i = (this.f8500c == null || this.f8507p) ? 8 : 0;
        setVisibility((this.f8501d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.f8499b.setVisibility(i);
        this.f8498a.m1634s();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m5634e();
    }
}
