package p000;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class nn2 extends CompoundButton {

    /* JADX INFO: renamed from: a0 */
    public static final C0282dn f8549a0 = new C0282dn(12, Float.class, "thumbPos");

    /* JADX INFO: renamed from: b0 */
    public static final int[] f8550b0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public final int f8551A;

    /* JADX INFO: renamed from: B */
    public float f8552B;

    /* JADX INFO: renamed from: C */
    public float f8553C;

    /* JADX INFO: renamed from: D */
    public final VelocityTracker f8554D;

    /* JADX INFO: renamed from: E */
    public final int f8555E;

    /* JADX INFO: renamed from: F */
    public float f8556F;

    /* JADX INFO: renamed from: G */
    public int f8557G;

    /* JADX INFO: renamed from: H */
    public int f8558H;

    /* JADX INFO: renamed from: I */
    public int f8559I;

    /* JADX INFO: renamed from: J */
    public int f8560J;

    /* JADX INFO: renamed from: K */
    public int f8561K;

    /* JADX INFO: renamed from: L */
    public int f8562L;

    /* JADX INFO: renamed from: M */
    public int f8563M;

    /* JADX INFO: renamed from: N */
    public boolean f8564N;

    /* JADX INFO: renamed from: O */
    public final TextPaint f8565O;

    /* JADX INFO: renamed from: P */
    public final ColorStateList f8566P;

    /* JADX INFO: renamed from: Q */
    public StaticLayout f8567Q;

    /* JADX INFO: renamed from: R */
    public StaticLayout f8568R;

    /* JADX INFO: renamed from: S */
    public final C0824s4 f8569S;

    /* JADX INFO: renamed from: T */
    public ObjectAnimator f8570T;

    /* JADX INFO: renamed from: U */
    public C1013x7 f8571U;

    /* JADX INFO: renamed from: V */
    public ye0 f8572V;

    /* JADX INFO: renamed from: W */
    public final Rect f8573W;

    /* JADX INFO: renamed from: a */
    public Drawable f8574a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f8575b;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f8576c;

    /* JADX INFO: renamed from: d */
    public boolean f8577d;

    /* JADX INFO: renamed from: e */
    public boolean f8578e;

    /* JADX INFO: renamed from: f */
    public Drawable f8579f;

    /* JADX INFO: renamed from: m */
    public ColorStateList f8580m;

    /* JADX INFO: renamed from: n */
    public PorterDuff.Mode f8581n;

    /* JADX INFO: renamed from: o */
    public boolean f8582o;

    /* JADX INFO: renamed from: p */
    public boolean f8583p;

    /* JADX INFO: renamed from: q */
    public int f8584q;

    /* JADX INFO: renamed from: r */
    public int f8585r;

    /* JADX INFO: renamed from: s */
    public int f8586s;

    /* JADX INFO: renamed from: t */
    public boolean f8587t;

    /* JADX INFO: renamed from: u */
    public CharSequence f8588u;

    /* JADX INFO: renamed from: v */
    public CharSequence f8589v;

    /* JADX INFO: renamed from: w */
    public CharSequence f8590w;

    /* JADX INFO: renamed from: x */
    public CharSequence f8591x;

    /* JADX INFO: renamed from: y */
    public boolean f8592y;

    /* JADX INFO: renamed from: z */
    public int f8593z;

    public nn2(Context context, AttributeSet attributeSet, int i) {
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, i);
        this.f8575b = null;
        this.f8576c = null;
        this.f8577d = false;
        this.f8578e = false;
        this.f8580m = null;
        this.f8581n = null;
        this.f8582o = false;
        this.f8583p = false;
        this.f8554D = VelocityTracker.obtain();
        this.f8564N = true;
        this.f8573W = new Rect();
        iq2.m4192a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f8565O = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = k32.f6526v;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        fz2.m3212l(this, context, iArr, attributeSet, typedArray, i);
        Drawable drawableM7212w = s31VarM7171L.m7212w(2);
        this.f8574a = drawableM7212w;
        if (drawableM7212w != null) {
            drawableM7212w.setCallback(this);
        }
        Drawable drawableM7212w2 = s31VarM7171L.m7212w(11);
        this.f8579f = drawableM7212w2;
        if (drawableM7212w2 != null) {
            drawableM7212w2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f8592y = typedArray.getBoolean(3, true);
        this.f8584q = typedArray.getDimensionPixelSize(8, 0);
        this.f8585r = typedArray.getDimensionPixelSize(5, 0);
        this.f8586s = typedArray.getDimensionPixelSize(6, 0);
        this.f8587t = typedArray.getBoolean(4, false);
        ColorStateList colorStateListM7211v = s31VarM7171L.m7211v(9);
        if (colorStateListM7211v != null) {
            this.f8575b = colorStateListM7211v;
            this.f8577d = true;
        }
        PorterDuff.Mode modeM6445c = pc0.m6445c(typedArray.getInt(10, -1), null);
        if (this.f8576c != modeM6445c) {
            this.f8576c = modeM6445c;
            this.f8578e = true;
        }
        if (this.f8577d || this.f8578e) {
            m5651a();
        }
        ColorStateList colorStateListM7211v2 = s31VarM7171L.m7211v(12);
        if (colorStateListM7211v2 != null) {
            this.f8580m = colorStateListM7211v2;
            this.f8582o = true;
        }
        PorterDuff.Mode modeM6445c2 = pc0.m6445c(typedArray.getInt(13, -1), null);
        if (this.f8581n != modeM6445c2) {
            this.f8581n = modeM6445c2;
            this.f8583p = true;
        }
        if (this.f8582o || this.f8583p) {
            m5652b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, k32.f6527w);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = by0.m1248m(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f8566P = colorStateList;
            } else {
                this.f8566P = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i2 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i2 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i2 != 2) {
                typeface = i2 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i3 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i3) : Typeface.create(typeface, i3);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i4 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i3;
                textPaint.setFakeBoldText((i4 & 1) != 0);
                textPaint.setTextSkewX((2 & i4) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                C0824s4 c0824s4 = new C0824s4();
                c0824s4.f11808a = context2.getResources().getConfiguration().locale;
                this.f8569S = c0824s4;
            } else {
                this.f8569S = null;
            }
            setTextOnInternal(this.f8588u);
            setTextOffInternal(this.f8590w);
            typedArrayObtainStyledAttributes.recycle();
        }
        new C1051y8(this).m8749h(attributeSet, i);
        s31VarM7171L.m7189Q();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8551A = viewConfiguration.getScaledTouchSlop();
        this.f8555E = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m8479b(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C1013x7 getEmojiTextViewHelper() {
        if (this.f8571U == null) {
            this.f8571U = new C1013x7(this);
        }
        return this.f8571U;
    }

    private boolean getTargetCheckedState() {
        return this.f8556F > 0.5f;
    }

    private int getThumbOffset() {
        boolean z = m03.f7574a;
        int layoutDirection = getLayoutDirection();
        float f = this.f8556F;
        if (layoutDirection == 1) {
            f = 1.0f - f;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f8579f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f8573W;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f8574a;
        Rect rectM6444b = drawable2 != null ? pc0.m6444b(drawable2) : pc0.f10269c;
        return ((((this.f8557G - this.f8559I) - rect.left) - rect.right) - rectM6444b.left) - rectM6444b.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f8590w = charSequence;
        TransformationMethod transformationMethodMo4692w = ((k61) getEmojiTextViewHelper().f14268b.f13766a).mo4692w(this.f8569S);
        if (transformationMethodMo4692w != null) {
            charSequence = transformationMethodMo4692w.getTransformation(charSequence, this);
        }
        this.f8591x = charSequence;
        this.f8568R = null;
        if (this.f8592y) {
            m5654d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f8588u = charSequence;
        TransformationMethod transformationMethodMo4692w = ((k61) getEmojiTextViewHelper().f14268b.f13766a).mo4692w(this.f8569S);
        if (transformationMethodMo4692w != null) {
            charSequence = transformationMethodMo4692w.getTransformation(charSequence, this);
        }
        this.f8589v = charSequence;
        this.f8567Q = null;
        if (this.f8592y) {
            m5654d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5651a() {
        Drawable drawable = this.f8574a;
        if (drawable != null) {
            if (this.f8577d || this.f8578e) {
                Drawable drawableMutate = drawable.mutate();
                this.f8574a = drawableMutate;
                if (this.f8577d) {
                    drawableMutate.setTintList(this.f8575b);
                }
                if (this.f8578e) {
                    this.f8574a.setTintMode(this.f8576c);
                }
                if (this.f8574a.isStateful()) {
                    this.f8574a.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5652b() {
        Drawable drawable = this.f8579f;
        if (drawable != null) {
            if (this.f8582o || this.f8583p) {
                Drawable drawableMutate = drawable.mutate();
                this.f8579f = drawableMutate;
                if (this.f8582o) {
                    drawableMutate.setTintList(this.f8580m);
                }
                if (this.f8583p) {
                    this.f8579f.setTintMode(this.f8581n);
                }
                if (this.f8579f.isStateful()) {
                    this.f8579f.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5653c() {
        setTextOnInternal(this.f8588u);
        setTextOffInternal(this.f8590w);
        requestLayout();
    }

    /* JADX INFO: renamed from: d */
    public final void m5654d() {
        if (this.f8572V == null && ((k61) this.f8571U.f14268b.f13766a).mo4689k() && je0.f6153k != null) {
            je0 je0VarM4466a = je0.m4466a();
            int iM4467b = je0VarM4466a.m4467b();
            if (iM4467b == 3 || iM4467b == 0) {
                ye0 ye0Var = new ye0(this);
                this.f8572V = ye0Var;
                je0VarM4466a.m4471f(ye0Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.f8560J;
        int i4 = this.f8561K;
        int i5 = this.f8562L;
        int i6 = this.f8563M;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f8574a;
        Rect rectM6444b = drawable != null ? pc0.m6444b(drawable) : pc0.f10269c;
        Drawable drawable2 = this.f8579f;
        Rect rect = this.f8573W;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectM6444b != null) {
                int i8 = rectM6444b.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectM6444b.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectM6444b.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectM6444b.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.f8579f.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.f8579f.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f8574a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.f8559I + rect.right;
            this.f8574a.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f8574a;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.f8579f;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8574a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f8579f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z = m03.f7574a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f8557G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f8586s : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z = m03.f7574a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f8557G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f8586s : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zx0.m9281C(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f8592y;
    }

    public boolean getSplitTrack() {
        return this.f8587t;
    }

    public int getSwitchMinWidth() {
        return this.f8585r;
    }

    public int getSwitchPadding() {
        return this.f8586s;
    }

    public CharSequence getTextOff() {
        return this.f8590w;
    }

    public CharSequence getTextOn() {
        return this.f8588u;
    }

    public Drawable getThumbDrawable() {
        return this.f8574a;
    }

    public final float getThumbPosition() {
        return this.f8556F;
    }

    public int getThumbTextPadding() {
        return this.f8584q;
    }

    public ColorStateList getThumbTintList() {
        return this.f8575b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f8576c;
    }

    public Drawable getTrackDrawable() {
        return this.f8579f;
    }

    public ColorStateList getTrackTintList() {
        return this.f8580m;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f8581n;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f8574a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f8579f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f8570T;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f8570T.end();
        this.f8570T = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f8550b0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f8579f;
        Rect rect = this.f8573W;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.f8561K;
        int i2 = this.f8563M;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.f8574a;
        if (drawable != null) {
            if (!this.f8587t || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM6444b = pc0.m6444b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM6444b.left;
                rect.right -= rectM6444b.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f8567Q : this.f8568R;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.f8565O;
            ColorStateList colorStateList = this.f8566P;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i3 + i4) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f8588u : this.f8590w;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.f8574a != null) {
            Drawable drawable = this.f8579f;
            Rect rect = this.f8573W;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM6444b = pc0.m6444b(this.f8574a);
            iMax = Math.max(0, rectM6444b.left - rect.left);
            iMax2 = Math.max(0, rectM6444b.right - rect.right);
        } else {
            iMax = 0;
        }
        boolean z2 = m03.f7574a;
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f8557G + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f8557G) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i5 = this.f8558H;
            int i6 = height2 - (i5 / 2);
            height = i5 + i6;
            paddingTop = i6;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f8558H + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f8558H;
        }
        this.f8560J = paddingLeft;
        this.f8561K = paddingTop;
        this.f8563M = height;
        this.f8562L = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f8592y) {
            StaticLayout staticLayout = this.f8567Q;
            TextPaint textPaint = this.f8565O;
            if (staticLayout == null) {
                CharSequence charSequence = this.f8589v;
                this.f8567Q = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f8568R == null) {
                CharSequence charSequence2 = this.f8591x;
                this.f8568R = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f8574a;
        Rect rect = this.f8573W;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f8574a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f8574a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f8592y) {
            iMax = (this.f8584q * 2) + Math.max(this.f8567Q.getWidth(), this.f8568R.getWidth());
        } else {
            iMax = 0;
        }
        this.f8559I = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f8579f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f8579f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f8574a;
        if (drawable3 != null) {
            Rect rectM6444b = pc0.m6444b(drawable3);
            iMax2 = Math.max(iMax2, rectM6444b.left);
            iMax3 = Math.max(iMax3, rectM6444b.right);
        }
        boolean z = this.f8564N;
        int iMax4 = this.f8585r;
        if (z) {
            iMax4 = Math.max(iMax4, (this.f8559I * 2) + iMax2 + iMax3);
        }
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f8557G = iMax4;
        this.f8558H = iMax5;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f8588u : this.f8590w;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f;
        VelocityTracker velocityTracker = this.f8554D;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i = this.f8551A;
        if (actionMasked != 0) {
            float f2 = 0.0f;
            if (actionMasked == 1) {
                if (this.f8593z == 2) {
                    this.f8593z = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.f8555E) {
                            boolean z2 = m03.f7574a;
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f8593z = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i2 = this.f8593z;
                if (i2 == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f3 = i;
                    if (Math.abs(x - this.f8552B) > f3 || Math.abs(y - this.f8553C) > f3) {
                        this.f8593z = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f8552B = x;
                        this.f8553C = y;
                        return true;
                    }
                } else if (i2 == 2) {
                    float x2 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f4 = x2 - this.f8552B;
                    if (thumbScrollRange != 0) {
                        f = f4 / thumbScrollRange;
                    } else {
                        f = f4 > 0.0f ? 1.0f : -1.0f;
                    }
                    boolean z3 = m03.f7574a;
                    if (getLayoutDirection() == 1) {
                        f = -f;
                    }
                    float f5 = this.f8556F;
                    float f6 = f + f5;
                    if (f6 >= 0.0f) {
                        f2 = f6 > 1.0f ? 1.0f : f6;
                    }
                    if (f2 != f5) {
                        this.f8552B = x2;
                        setThumbPosition(f2);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f8593z == 2) {
                    this.f8593z = 0;
                    if (motionEvent.getAction() == 1) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.f8555E) {
                            boolean z4 = m03.f7574a;
                            if (getLayoutDirection() == 1) {
                            }
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f8593z = 0;
                velocityTracker.clear();
            }
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled() && this.f8574a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f8574a;
                Rect rect = this.f8573W;
                drawable.getPadding(rect);
                int i3 = this.f8561K - i;
                int i4 = (this.f8560J + thumbOffset) - i;
                int i5 = this.f8559I + i4 + rect.left + rect.right + i;
                int i6 = this.f8563M + i;
                if (x3 > i4 && x3 < i5 && y2 > i3 && y2 < i6) {
                    this.f8593z = 1;
                    this.f8552B = x3;
                    this.f8553C = y2;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m8480c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.f8588u;
                if (string == null) {
                    string = getResources().getString(com.aadil.virtual.R.string.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = fz2.f4305a;
                new ty2(com.aadil.virtual.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m623H(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.f8590w;
            if (string2 == null) {
                string2 = getResources().getString(com.aadil.virtual.R.string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = fz2.f4305a;
            new ty2(com.aadil.virtual.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m623H(this, obj2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f8570T;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8549a0, zIsChecked ? 1.0f : 0.0f);
        this.f8570T = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f8570T.setAutoCancel(true);
        this.f8570T.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zx0.m9282D(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m8481d(z);
        setTextOnInternal(this.f8588u);
        setTextOffInternal(this.f8590w);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.f8564N = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m8478a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.f8592y != z) {
            this.f8592y = z;
            requestLayout();
            if (z) {
                m5654d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.f8587t = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f8585r = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f8586s = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f8565O;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f8590w;
        if (string == null) {
            string = getResources().getString(com.aadil.virtual.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = fz2.f4305a;
        new ty2(com.aadil.virtual.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m623H(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f8588u;
        if (string == null) {
            string = getResources().getString(com.aadil.virtual.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = fz2.f4305a;
        new ty2(com.aadil.virtual.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m623H(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8574a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8574a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f8556F = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(xk1.m8590h(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.f8584q = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f8575b = colorStateList;
        this.f8577d = true;
        m5651a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f8576c = mode;
        this.f8578e = true;
        m5651a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8579f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8579f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(xk1.m8590h(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f8580m = colorStateList;
        this.f8582o = true;
        m5652b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f8581n = mode;
        this.f8583p = true;
        m5652b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8574a || drawable == this.f8579f;
    }
}
