package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: hh */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0423hh extends FrameLayout {

    /* JADX INFO: renamed from: r */
    public static final ViewOnTouchListenerC0386gh f4967r = new ViewOnTouchListenerC0386gh(0);

    /* JADX INFO: renamed from: a */
    public AbstractC0459ih f4968a;

    /* JADX INFO: renamed from: b */
    public final sf2 f4969b;

    /* JADX INFO: renamed from: c */
    public int f4970c;

    /* JADX INFO: renamed from: d */
    public final float f4971d;

    /* JADX INFO: renamed from: e */
    public final float f4972e;

    /* JADX INFO: renamed from: f */
    public final int f4973f;

    /* JADX INFO: renamed from: m */
    public final int f4974m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f4975n;

    /* JADX INFO: renamed from: o */
    public PorterDuff.Mode f4976o;

    /* JADX INFO: renamed from: p */
    public Rect f4977p;

    /* JADX INFO: renamed from: q */
    public boolean f4978q;

    public AbstractC0423hh(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(gf2.m3343J(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, j32.f5986z);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        }
        this.f4970c = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f4969b = sf2.m7272e(context2, attributeSet, 0, 0).m8534d();
        }
        this.f4971d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(ho3.m3803g(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(dy0.m2466s(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f4972e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f4973f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f4974m = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        getPaddingEnd();
        setOnTouchListener(f4967r);
        setFocusable(true);
        if (getBackground() == null) {
            int iM8848q = ye3.m8848q(ye3.m8843k(this, R.attr.colorSurface), getBackgroundOverlayColorAlpha(), ye3.m8843k(this, R.attr.colorOnSurface));
            sf2 sf2Var = this.f4969b;
            if (sf2Var != null) {
                jj0 jj0Var = AbstractC0459ih.f5530u;
                sj1 sj1Var = new sj1(sf2Var);
                sj1Var.m7307n(ColorStateList.valueOf(iM8848q));
                drawable = sj1Var;
            } else {
                Resources resources = getResources();
                jj0 jj0Var2 = AbstractC0459ih.f5530u;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iM8848q);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f4975n;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
            setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(AbstractC0459ih abstractC0459ih) {
        this.f4968a = abstractC0459ih;
    }

    public float getActionTextColorAlpha() {
        return this.f4972e;
    }

    public int getAnimationMode() {
        return this.f4970c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f4971d;
    }

    public int getMaxInlineActionWidth() {
        return this.f4974m;
    }

    public int getMaxWidth() {
        return this.f4973f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        WindowInsets rootWindowInsets;
        super.onAttachedToWindow();
        AbstractC0459ih abstractC0459ih = this.f4968a;
        if (abstractC0459ih != null && Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = abstractC0459ih.f5544i.getRootWindowInsets()) != null) {
            abstractC0459ih.f5551p = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            abstractC0459ih.m4103e();
        }
        requestApplyInsets();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        boolean z;
        super.onDetachedFromWindow();
        AbstractC0459ih abstractC0459ih = this.f4968a;
        if (abstractC0459ih != null) {
            if2 if2VarM4024P = if2.m4024P();
            C0349fh c0349fh = abstractC0459ih.f5555t;
            synchronized (if2VarM4024P.f5506b) {
                i = 1;
                if (!if2VarM4024P.m4046V(c0349fh)) {
                    di2 di2Var = (di2) if2VarM4024P.f5509e;
                    z = di2Var != null && di2Var.f3012a.get() == c0349fh;
                }
            }
            if (z) {
                AbstractC0459ih.f5533x.post(new RunnableC0276dh(abstractC0459ih, i));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AbstractC0459ih abstractC0459ih = this.f4968a;
        if (abstractC0459ih == null || !abstractC0459ih.f5553r) {
            return;
        }
        abstractC0459ih.m4102d();
        abstractC0459ih.f5553r = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f4973f;
        if (i3 <= 0 || getMeasuredWidth() <= i3) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }

    public void setAnimationMode(int i) {
        this.f4970c = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f4975n != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f4975n);
            drawable.setTintMode(this.f4976o);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f4975n = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintList(colorStateList);
            drawableMutate.setTintMode(this.f4976o);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f4976o = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintMode(mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.f4978q || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.f4977p = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        AbstractC0459ih abstractC0459ih = this.f4968a;
        if (abstractC0459ih != null) {
            jj0 jj0Var = AbstractC0459ih.f5530u;
            abstractC0459ih.m4103e();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f4967r);
        super.setOnClickListener(onClickListener);
    }
}
