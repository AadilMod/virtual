package p000;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.BaselineLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class fq1 extends FrameLayout implements iq1 {

    /* JADX INFO: renamed from: p0 */
    public static final int[] f4103p0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: q0 */
    public static final vh1 f4104q0;

    /* JADX INFO: renamed from: r0 */
    public static final eq1 f4105r0;

    /* JADX INFO: renamed from: A */
    public final BaselineLayout f4106A;

    /* JADX INFO: renamed from: B */
    public final TextView f4107B;

    /* JADX INFO: renamed from: C */
    public final TextView f4108C;

    /* JADX INFO: renamed from: D */
    public final BaselineLayout f4109D;

    /* JADX INFO: renamed from: E */
    public final TextView f4110E;

    /* JADX INFO: renamed from: F */
    public final TextView f4111F;

    /* JADX INFO: renamed from: G */
    public BaselineLayout f4112G;

    /* JADX INFO: renamed from: H */
    public int f4113H;

    /* JADX INFO: renamed from: I */
    public int f4114I;

    /* JADX INFO: renamed from: J */
    public int f4115J;

    /* JADX INFO: renamed from: K */
    public int f4116K;

    /* JADX INFO: renamed from: L */
    public int f4117L;

    /* JADX INFO: renamed from: M */
    public ColorStateList f4118M;

    /* JADX INFO: renamed from: N */
    public boolean f4119N;

    /* JADX INFO: renamed from: O */
    public hl1 f4120O;

    /* JADX INFO: renamed from: P */
    public ColorStateList f4121P;

    /* JADX INFO: renamed from: Q */
    public Drawable f4122Q;

    /* JADX INFO: renamed from: R */
    public Drawable f4123R;

    /* JADX INFO: renamed from: S */
    public ValueAnimator f4124S;

    /* JADX INFO: renamed from: T */
    public vh1 f4125T;

    /* JADX INFO: renamed from: U */
    public float f4126U;

    /* JADX INFO: renamed from: V */
    public boolean f4127V;

    /* JADX INFO: renamed from: W */
    public int f4128W;

    /* JADX INFO: renamed from: a */
    public boolean f4129a;

    /* JADX INFO: renamed from: a0 */
    public int f4130a0;

    /* JADX INFO: renamed from: b */
    public ColorStateList f4131b;

    /* JADX INFO: renamed from: b0 */
    public int f4132b0;

    /* JADX INFO: renamed from: c */
    public Drawable f4133c;

    /* JADX INFO: renamed from: c0 */
    public int f4134c0;

    /* JADX INFO: renamed from: d */
    public int f4135d;

    /* JADX INFO: renamed from: d0 */
    public boolean f4136d0;

    /* JADX INFO: renamed from: e */
    public int f4137e;

    /* JADX INFO: renamed from: e0 */
    public int f4138e0;

    /* JADX INFO: renamed from: f */
    public int f4139f;

    /* JADX INFO: renamed from: f0 */
    public int f4140f0;

    /* JADX INFO: renamed from: g0 */
    public C1095zf f4141g0;

    /* JADX INFO: renamed from: h0 */
    public int f4142h0;

    /* JADX INFO: renamed from: i0 */
    public int f4143i0;

    /* JADX INFO: renamed from: j0 */
    public int f4144j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f4145k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f4146l0;

    /* JADX INFO: renamed from: m */
    public int f4147m;

    /* JADX INFO: renamed from: m0 */
    public boolean f4148m0;

    /* JADX INFO: renamed from: n */
    public float f4149n;

    /* JADX INFO: renamed from: n0 */
    public boolean f4150n0;

    /* JADX INFO: renamed from: o */
    public float f4151o;

    /* JADX INFO: renamed from: o0 */
    public Rect f4152o0;

    /* JADX INFO: renamed from: p */
    public float f4153p;

    /* JADX INFO: renamed from: q */
    public float f4154q;

    /* JADX INFO: renamed from: r */
    public float f4155r;

    /* JADX INFO: renamed from: s */
    public float f4156s;

    /* JADX INFO: renamed from: t */
    public int f4157t;

    /* JADX INFO: renamed from: u */
    public boolean f4158u;

    /* JADX INFO: renamed from: v */
    public final LinearLayout f4159v;

    /* JADX INFO: renamed from: w */
    public final LinearLayout f4160w;

    /* JADX INFO: renamed from: x */
    public final View f4161x;

    /* JADX INFO: renamed from: y */
    public final FrameLayout f4162y;

    /* JADX INFO: renamed from: z */
    public final ImageView f4163z;

    static {
        int i = 2;
        f4104q0 = new vh1(i);
        f4105r0 = new eq1(i);
    }

    public fq1(Context context) {
        super(context);
        this.f4129a = false;
        this.f4113H = -1;
        this.f4114I = 0;
        this.f4115J = 0;
        this.f4116K = 0;
        this.f4117L = 0;
        this.f4119N = false;
        this.f4125T = f4104q0;
        this.f4126U = 0.0f;
        this.f4127V = false;
        this.f4128W = 0;
        this.f4130a0 = 0;
        this.f4132b0 = -2;
        this.f4134c0 = 0;
        this.f4136d0 = false;
        this.f4138e0 = 0;
        this.f4140f0 = 0;
        this.f4143i0 = 0;
        this.f4144j0 = 49;
        this.f4145k0 = false;
        this.f4146l0 = false;
        this.f4148m0 = false;
        this.f4150n0 = false;
        this.f4152o0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f4159v = (LinearLayout) findViewById(com.aadil.virtual.R.id.navigation_bar_item_content_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.aadil.virtual.R.id.navigation_bar_item_inner_content_container);
        this.f4160w = linearLayout;
        this.f4161x = findViewById(com.aadil.virtual.R.id.navigation_bar_item_active_indicator_view);
        this.f4162y = (FrameLayout) findViewById(com.aadil.virtual.R.id.navigation_bar_item_icon_container);
        this.f4163z = (ImageView) findViewById(com.aadil.virtual.R.id.navigation_bar_item_icon_view);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(com.aadil.virtual.R.id.navigation_bar_item_labels_group);
        this.f4106A = baselineLayout;
        TextView textView = (TextView) findViewById(com.aadil.virtual.R.id.navigation_bar_item_small_label_view);
        this.f4107B = textView;
        TextView textView2 = (TextView) findViewById(com.aadil.virtual.R.id.navigation_bar_item_large_label_view);
        this.f4108C = textView2;
        float dimension = getResources().getDimension(com.aadil.virtual.R.dimen.default_navigation_text_size);
        float dimension2 = getResources().getDimension(com.aadil.virtual.R.dimen.default_navigation_active_text_size);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext());
        this.f4109D = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.f4109D.setDuplicateParentStateEnabled(true);
        this.f4109D.setMeasurePaddingFromBaseline(this.f4148m0);
        TextView textView3 = new TextView(getContext());
        this.f4110E = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.f4110E;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.f4110E.setDuplicateParentStateEnabled(true);
        this.f4110E.setIncludeFontPadding(false);
        this.f4110E.setGravity(16);
        this.f4110E.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.f4111F = textView5;
        textView5.setMaxLines(1);
        this.f4111F.setEllipsize(truncateAt);
        this.f4111F.setDuplicateParentStateEnabled(true);
        this.f4111F.setVisibility(4);
        this.f4111F.setIncludeFontPadding(false);
        this.f4111F.setGravity(16);
        this.f4111F.setTextSize(dimension2);
        this.f4109D.addView(this.f4110E);
        this.f4109D.addView(this.f4111F);
        this.f4112G = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.f4135d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f4137e = baselineLayout.getPaddingBottom();
        this.f4139f = 0;
        this.f4147m = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.f4110E.setImportantForAccessibility(2);
        this.f4111F.setImportantForAccessibility(2);
        setFocusable(true);
        m3123b();
        this.f4134c0 = getResources().getDimensionPixelSize(com.aadil.virtual.R.dimen.m3_navigation_item_expanded_active_indicator_height_default);
        linearLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0730pm((C0020aj) this, 3));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof fq1) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconWidth() {
        C1095zf c1095zf = this.f4141g0;
        int minimumWidth = c1095zf == null ? 0 : c1095zf.getMinimumWidth() - this.f4141g0.f15431e.f1266b.f235C.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f4162y.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f4163z.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    /* JADX INFO: renamed from: i */
    public static void m3122i(View view, int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: a */
    public final void mo304a(hl1 hl1Var) {
        this.f4120O = hl1Var;
        setCheckable(hl1Var.isCheckable());
        setChecked(hl1Var.isChecked());
        setEnabled(hl1Var.isEnabled());
        setIcon(hl1Var.getIcon());
        setTitle(hl1Var.f5044e);
        setId(hl1Var.f5040a);
        if (!TextUtils.isEmpty(hl1Var.f5056w)) {
            setContentDescription(hl1Var.f5056w);
        }
        dy0.m2471x(this, !TextUtils.isEmpty(hl1Var.f5057x) ? hl1Var.f5057x : hl1Var.f5044e);
        m3133m();
        this.f4129a = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m3123b() {
        float textSize = this.f4107B.getTextSize();
        float textSize2 = this.f4108C.getTextSize();
        this.f4149n = textSize - textSize2;
        this.f4151o = (textSize2 * 1.0f) / textSize;
        this.f4153p = (textSize * 1.0f) / textSize2;
        float textSize3 = this.f4110E.getTextSize();
        float textSize4 = this.f4111F.getTextSize();
        this.f4154q = textSize3 - textSize4;
        this.f4155r = (textSize4 * 1.0f) / textSize3;
        this.f4156s = (textSize3 * 1.0f) / textSize4;
    }

    /* JADX INFO: renamed from: c */
    public final void m3124c() {
        Drawable rippleDrawable = this.f4133c;
        Drawable drawable = null;
        drawable = null;
        drawable = null;
        drawable = null;
        boolean z = true;
        if (this.f4131b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f4127V && activeIndicatorDrawable != null) {
                RippleDrawable rippleDrawable2 = new RippleDrawable(ia2.m3995b(this.f4131b), null, activeIndicatorDrawable);
                FocusRingDrawable.m1599e(getContext(), rippleDrawable2, activeIndicatorDrawable instanceof sj1 ? (sj1) activeIndicatorDrawable : null);
                drawable = rippleDrawable2;
                z = false;
            } else if (rippleDrawable == null) {
                ColorStateList colorStateList = this.f4131b;
                int[] iArr = ia2.f5447d;
                int iM3994a = ia2.m3994a(colorStateList, ia2.f5446c);
                int[] iArr2 = ia2.f5445b;
                rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{iM3994a, ia2.m3994a(colorStateList, iArr2), ia2.m3994a(colorStateList, ia2.f5444a)}), null, null);
                Context context = getContext();
                ColorDrawable colorDrawable = FocusRingDrawable.f2106v;
                if (r43.m6906q(context.getTheme(), com.aadil.virtual.R.attr.focusRingsEnabled, false)) {
                    rippleDrawable = new FocusRingDrawable(context, rippleDrawable);
                }
            }
        }
        FrameLayout frameLayout = this.f4162y;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(drawable);
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3125d(float f, float f2) {
        vh1 vh1Var = this.f4125T;
        vh1Var.getClass();
        float fM2597a = AbstractC0301e6.m2597a(0.4f, 1.0f, f);
        View view = this.f4161x;
        view.setScaleX(fM2597a);
        view.setScaleY(vh1Var.mo2792e(f));
        view.setAlpha(AbstractC0301e6.m2598b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f));
        this.f4126U = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f4127V) {
            this.f4162y.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m3126e() {
        int i = this.f4163z.getLayoutParams().width > 0 ? this.f4147m : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f4109D.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i : 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3127f(TextView textView, TextView textView2, float f, float f2) {
        m3122i(this.f4159v, this.f4142h0 == 0 ? (int) (this.f4135d + f2) : 0, 0, this.f4144j0);
        int i = this.f4142h0;
        m3122i(this.f4160w, i == 0 ? 0 : this.f4152o0.top, i == 0 ? 0 : this.f4152o0.bottom, i == 0 ? 17 : 8388627);
        int i2 = this.f4137e;
        BaselineLayout baselineLayout = this.f4106A;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i2);
        this.f4112G.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f);
        textView2.setScaleY(f);
        textView2.setVisibility(4);
    }

    /* JADX INFO: renamed from: g */
    public final void m3128g() {
        int i = this.f4135d;
        m3122i(this.f4159v, i, i, this.f4142h0 == 0 ? 17 : this.f4144j0);
        m3122i(this.f4160w, 0, 0, 17);
        BaselineLayout baselineLayout = this.f4106A;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.f4112G.setVisibility(8);
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.f4161x.getBackground();
    }

    public C1095zf getBadge() {
        return this.f4141g0;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.f4109D;
    }

    public int getItemBackgroundResId() {
        return com.aadil.virtual.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // p000.tl1
    public hl1 getItemData() {
        return this.f4120O;
    }

    public int getItemDefaultMarginResId() {
        return com.aadil.virtual.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f4113H;
    }

    public BaselineLayout getLabelGroup() {
        return this.f4106A;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.f4159v;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.f4142h0 == 1) {
            LinearLayout linearLayout = this.f4160w;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.f4106A;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX INFO: renamed from: h */
    public final void m3129h(TextView textView, int i) {
        int iRound;
        if (this.f4150n0) {
            textView.setTextAppearance(i);
            return;
        }
        textView.setTextAppearance(i);
        Context context = textView.getContext();
        if (i == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, k32.f6527w);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                int complexUnit = typedValue.getComplexUnit();
                int i2 = typedValue.data;
                iRound = complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i2) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i2, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3130j(View view) {
        if (this.f4141g0 != null) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C1095zf c1095zf = this.f4141g0;
                if (c1095zf != null) {
                    if (c1095zf.m9141c() != null) {
                        c1095zf.m9141c().setForeground(null);
                    } else {
                        view.getOverlay().remove(c1095zf);
                    }
                }
            }
            this.f4141g0 = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3131k(int i) {
        if (i > 0 || getVisibility() != 0) {
            int iMin = Math.min(this.f4128W, i - (this.f4138e0 * 2));
            int iMax = this.f4130a0;
            if (this.f4142h0 == 1) {
                int measuredWidth = i - (this.f4140f0 * 2);
                int i2 = this.f4132b0;
                if (i2 != -1) {
                    measuredWidth = i2 == -2 ? this.f4159v.getMeasuredWidth() : Math.min(i2, measuredWidth);
                }
                iMin = measuredWidth;
                iMax = Math.max(this.f4134c0, this.f4160w.getMeasuredHeight());
            }
            View view = this.f4161x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.f4136d0 && this.f4157t == 2) {
                iMax = iMin;
            }
            layoutParams.height = iMax;
            layoutParams.width = Math.max(0, iMin);
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3132l(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        m3129h(textView, i);
        m3123b();
        textView.setMinimumHeight(ho3.m3805i(textView.getContext(), i));
        ColorStateList colorStateList = this.f4118M;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.f4108C;
        textView2.setTypeface(textView2.getTypeface(), this.f4119N ? 1 : 0);
        TextView textView3 = this.f4111F;
        textView3.setTypeface(textView3.getTypeface(), this.f4119N ? 1 : 0);
    }

    /* JADX INFO: renamed from: m */
    public final void m3133m() {
        hl1 hl1Var = this.f4120O;
        if (hl1Var != null) {
            setVisibility((!hl1Var.isVisible() || (!this.f4145k0 && this.f4146l0)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        hl1 hl1Var = this.f4120O;
        if (hl1Var != null && hl1Var.isCheckable() && this.f4120O.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4103p0);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1095zf c1095zf = this.f4141g0;
        if (c1095zf != null && c1095zf.isVisible()) {
            hl1 hl1Var = this.f4120O;
            CharSequence charSequence = hl1Var.f5044e;
            if (!TextUtils.isEmpty(hl1Var.f5056w)) {
                charSequence = this.f4120O.f5056w;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            C1095zf c1095zf2 = this.f4141g0;
            C0069bg c0069bg = c1095zf2.f15431e;
            Object quantityString = null;
            if (c1095zf2.isVisible()) {
                C0017ag c0017ag = c0069bg.f1266b;
                if (c0017ag.f253p != null) {
                    quantityString = c0017ag.f258u;
                    if (quantityString == null) {
                        quantityString = c1095zf2.f15431e.f1266b.f253p;
                    }
                } else if (!c1095zf2.m9144f()) {
                    quantityString = c0017ag.f259v;
                } else if (c0017ag.f260w != 0 && (context = (Context) c1095zf2.f15427a.get()) != null) {
                    if (c1095zf2.f15434h != -2) {
                        int iM9142d = c1095zf2.m9142d();
                        int i = c1095zf2.f15434h;
                        if (iM9142d <= i) {
                            quantityString = context.getResources().getQuantityString(c0017ag.f260w, c1095zf2.m9142d(), Integer.valueOf(c1095zf2.m9142d()));
                        } else {
                            quantityString = context.getString(c0017ag.f261x, Integer.valueOf(i));
                        }
                    } else {
                        quantityString = context.getResources().getQuantityString(c0017ag.f260w, c1095zf2.m9142d(), Integer.valueOf(c1095zf2.m9142d()));
                    }
                }
            }
            sb.append(quantityString);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C0297e2.f3283e.f3290a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.aadil.virtual.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new RunnableC0627n1(i, this, 4));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.f4161x.setBackground(drawable);
        m3124c();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.f4127V = z;
        m3124c();
        this.f4161x.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i) {
        this.f4134c0 = i;
        m3131k(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f4140f0 = i;
        if (this.f4142h0 == 1) {
            setPadding(i, 0, i, 0);
        }
        m3131k(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.f4152o0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i) {
        this.f4132b0 = i;
        m3131k(getWidth());
    }

    public void setActiveIndicatorHeight(int i) {
        this.f4130a0 = i;
        m3131k(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.f4139f != i) {
            this.f4139f = i;
            ((LinearLayout.LayoutParams) this.f4106A.getLayoutParams()).topMargin = i;
            BaselineLayout baselineLayout = this.f4109D;
            if (baselineLayout.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
                if (getLayoutDirection() == 1) {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.f4138e0 = i;
        m3131k(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.f4136d0 = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.f4128W = i;
        m3131k(getWidth());
    }

    public void setBadge(C1095zf c1095zf) {
        C1095zf c1095zf2 = this.f4141g0;
        if (c1095zf2 == c1095zf) {
            return;
        }
        ImageView imageView = this.f4163z;
        if (c1095zf2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            m3130j(imageView);
        }
        this.f4141g0 = c1095zf;
        int i = this.f4143i0;
        C0069bg c0069bg = c1095zf.f15431e;
        if (c0069bg.f1276l != i) {
            c0069bg.f1276l = i;
            c1095zf.m9147i();
        }
        if (imageView == null || this.f4141g0 == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        C1095zf c1095zf3 = this.f4141g0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        c1095zf3.setBounds(rect);
        c1095zf3.m9146h(imageView, null);
        if (c1095zf3.m9141c() != null) {
            c1095zf3.m9141c().setForeground(c1095zf3);
        } else {
            imageView.getOverlay().add(c1095zf3);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.f4108C;
        setLabelPivots(textView);
        TextView textView2 = this.f4107B;
        setLabelPivots(textView2);
        TextView textView3 = this.f4111F;
        setLabelPivots(textView3);
        TextView textView4 = this.f4110E;
        setLabelPivots(textView4);
        float f = z ? 1.0f : 0.0f;
        if (this.f4127V && this.f4129a && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.f4124S;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f4124S = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f4126U, f);
            this.f4124S = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new dq1(this, f));
            this.f4124S.setInterpolator(zx0.m9304w(getContext(), com.aadil.virtual.R.attr.motionEasingEmphasizedInterpolator, AbstractC0301e6.f3343b));
            this.f4124S.setDuration(zx0.m9303v(getContext(), com.aadil.virtual.R.attr.motionDurationLong2, getResources().getInteger(com.aadil.virtual.R.integer.material_motion_duration_long_1)));
            this.f4124S.start();
        } else {
            m3125d(f, f);
        }
        float f2 = this.f4149n;
        float f3 = this.f4151o;
        float f4 = this.f4153p;
        if (this.f4142h0 == 1) {
            f2 = this.f4154q;
            f3 = this.f4155r;
            f4 = this.f4156s;
            textView = textView3;
            textView2 = textView4;
        }
        int i = this.f4157t;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        m3128g();
                    }
                } else if (z) {
                    m3127f(textView, textView2, f3, f2);
                } else {
                    m3127f(textView2, textView, f4, 0.0f);
                }
            } else if (z) {
                m3127f(textView, textView2, f3, 0.0f);
            } else {
                m3128g();
            }
        } else if (this.f4158u) {
            if (z) {
                m3127f(textView, textView2, f3, 0.0f);
            } else {
                m3128g();
            }
        } else if (z) {
            m3127f(textView, textView2, f3, f2);
        } else {
            m3127f(textView2, textView, f4, 0.0f);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f4107B.setEnabled(z);
        this.f4108C.setEnabled(z);
        this.f4110E.setEnabled(z);
        this.f4111F.setEnabled(z);
        this.f4163z.setEnabled(z);
    }

    @Override // p000.iq1
    public void setExpanded(boolean z) {
        this.f4145k0 = z;
        m3133m();
    }

    public void setHorizontalTextAppearanceActive(int i) {
        this.f4116K = i;
        if (i == 0) {
            i = this.f4114I;
        }
        m3132l(this.f4111F, i);
    }

    public void setHorizontalTextAppearanceInactive(int i) {
        this.f4117L = i;
        if (i == 0) {
            i = this.f4115J;
        }
        TextView textView = this.f4110E;
        if (textView == null) {
            return;
        }
        m3129h(textView, i);
        m3123b();
        textView.setMinimumHeight(ho3.m3805i(textView.getContext(), i));
        ColorStateList colorStateList = this.f4118M;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f4122Q) {
            return;
        }
        this.f4122Q = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f4123R = drawable;
            ColorStateList colorStateList = this.f4121P;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f4163z.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        if (this.f4147m != i) {
            this.f4147m = i;
            m3126e();
            requestLayout();
        }
    }

    public void setIconSize(int i) {
        ImageView imageView = this.f4163z;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
        m3126e();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f4121P = colorStateList;
        if (this.f4120O == null || (drawable = this.f4123R) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.f4123R.invalidateSelf();
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f4133c = drawable;
        m3124c();
    }

    public void setItemGravity(int i) {
        this.f4144j0 = i;
        requestLayout();
    }

    public void setItemIconGravity(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.f4142h0 != i) {
            this.f4142h0 = i;
            this.f4143i0 = 0;
            BaselineLayout baselineLayout = this.f4106A;
            this.f4112G = baselineLayout;
            BaselineLayout baselineLayout2 = this.f4109D;
            LinearLayout linearLayout = this.f4160w;
            int i8 = 8;
            if (i == 1) {
                if (baselineLayout2.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(baselineLayout2, layoutParams);
                    m3126e();
                }
                Rect rect = this.f4152o0;
                int i9 = rect.left;
                int i10 = rect.right;
                int i11 = rect.top;
                i2 = rect.bottom;
                this.f4143i0 = 1;
                int i12 = this.f4140f0;
                this.f4112G = baselineLayout2;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i12;
                i7 = 0;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 8;
                i8 = 0;
            }
            baselineLayout.setVisibility(i8);
            baselineLayout2.setVisibility(i7);
            ((FrameLayout.LayoutParams) this.f4159v.getLayoutParams()).gravity = this.f4144j0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            layoutParams2.topMargin = i6;
            layoutParams2.bottomMargin = i2;
            setPadding(i3, 0, i3, 0);
            m3131k(getWidth());
            m3124c();
        }
    }

    public void setItemPaddingBottom(int i) {
        if (this.f4137e != i) {
            this.f4137e = i;
            hl1 hl1Var = this.f4120O;
            if (hl1Var != null) {
                setChecked(hl1Var.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.f4135d != i) {
            this.f4135d = i;
            hl1 hl1Var = this.f4120O;
            if (hl1Var != null) {
                setChecked(hl1Var.isChecked());
            }
        }
    }

    public void setItemPosition(int i) {
        this.f4113H = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f4131b = colorStateList;
        m3124c();
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.f4150n0 = z;
        setTextAppearanceActive(this.f4114I);
        setTextAppearanceInactive(this.f4115J);
        setHorizontalTextAppearanceActive(this.f4116K);
        setHorizontalTextAppearanceInactive(this.f4117L);
    }

    public void setLabelMaxLines(int i) {
        TextView textView = this.f4107B;
        textView.setMaxLines(i);
        TextView textView2 = this.f4108C;
        textView2.setMaxLines(i);
        this.f4110E.setMaxLines(i);
        this.f4111F.setMaxLines(i);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f4157t != i) {
            this.f4157t = i;
            if (this.f4136d0 && i == 2) {
                this.f4125T = f4105r0;
            } else {
                this.f4125T = f4104q0;
            }
            m3131k(getWidth());
            hl1 hl1Var = this.f4120O;
            if (hl1Var != null) {
                setChecked(hl1Var.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.f4148m0 = z;
        this.f4106A.setMeasurePaddingFromBaseline(z);
        this.f4107B.setIncludeFontPadding(z);
        this.f4108C.setIncludeFontPadding(z);
        this.f4109D.setMeasurePaddingFromBaseline(z);
        this.f4110E.setIncludeFontPadding(z);
        this.f4111F.setIncludeFontPadding(z);
        requestLayout();
    }

    @Override // p000.iq1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.f4146l0 = z;
        m3133m();
    }

    public void setShifting(boolean z) {
        if (this.f4158u != z) {
            this.f4158u = z;
            hl1 hl1Var = this.f4120O;
            if (hl1Var != null) {
                setChecked(hl1Var.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.f4114I = i;
        m3132l(this.f4108C, i);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        this.f4119N = z;
        setTextAppearanceActive(this.f4114I);
        setHorizontalTextAppearanceActive(this.f4116K);
        TextView textView = this.f4108C;
        textView.setTypeface(textView.getTypeface(), this.f4119N ? 1 : 0);
        TextView textView2 = this.f4111F;
        textView2.setTypeface(textView2.getTypeface(), this.f4119N ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        this.f4115J = i;
        TextView textView = this.f4107B;
        if (textView == null) {
            return;
        }
        m3129h(textView, i);
        m3123b();
        textView.setMinimumHeight(ho3.m3805i(textView.getContext(), i));
        ColorStateList colorStateList = this.f4118M;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f4118M = colorStateList;
        if (colorStateList != null) {
            this.f4107B.setTextColor(colorStateList);
            this.f4108C.setTextColor(colorStateList);
            this.f4110E.setTextColor(colorStateList);
            this.f4111F.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f4107B.setText(charSequence);
        this.f4108C.setText(charSequence);
        this.f4110E.setText(charSequence);
        this.f4111F.setText(charSequence);
        hl1 hl1Var = this.f4120O;
        if (hl1Var == null || TextUtils.isEmpty(hl1Var.f5056w)) {
            setContentDescription(charSequence);
        }
        hl1 hl1Var2 = this.f4120O;
        if (hl1Var2 != null && !TextUtils.isEmpty(hl1Var2.f5057x)) {
            charSequence = this.f4120O.f5057x;
        }
        dy0.m2471x(this, charSequence);
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }
}
