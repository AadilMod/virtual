package p000;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.aadil.virtual.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class zf0 extends LinearLayout {

    /* JADX INFO: renamed from: A */
    public AccessibilityManager.TouchExplorationStateChangeListener f15440A;

    /* JADX INFO: renamed from: B */
    public final xf0 f15441B;

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f15442a;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f15443b;

    /* JADX INFO: renamed from: c */
    public final CheckableImageButton f15444c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f15445d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f15446e;

    /* JADX INFO: renamed from: f */
    public View.OnLongClickListener f15447f;

    /* JADX INFO: renamed from: m */
    public final CheckableImageButton f15448m;

    /* JADX INFO: renamed from: n */
    public final C0876ti f15449n;

    /* JADX INFO: renamed from: o */
    public int f15450o;

    /* JADX INFO: renamed from: p */
    public final LinkedHashSet f15451p;

    /* JADX INFO: renamed from: q */
    public ColorStateList f15452q;

    /* JADX INFO: renamed from: r */
    public PorterDuff.Mode f15453r;

    /* JADX INFO: renamed from: s */
    public int f15454s;

    /* JADX INFO: renamed from: t */
    public ImageView.ScaleType f15455t;

    /* JADX INFO: renamed from: u */
    public View.OnLongClickListener f15456u;

    /* JADX INFO: renamed from: v */
    public CharSequence f15457v;

    /* JADX INFO: renamed from: w */
    public final C0098c9 f15458w;

    /* JADX INFO: renamed from: x */
    public boolean f15459x;

    /* JADX INFO: renamed from: y */
    public EditText f15460y;

    /* JADX INFO: renamed from: z */
    public final AccessibilityManager f15461z;

    public zf0(TextInputLayout textInputLayout, s31 s31Var) {
        super(textInputLayout.getContext());
        final int i = 0;
        this.f15450o = 0;
        this.f15451p = new LinkedHashSet();
        this.f15441B = new xf0(this, i);
        yf0 yf0Var = new yf0(this);
        this.f15461z = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f15442a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f15443b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) this, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (ho3.m3807k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        this.f15444c = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout, false);
        checkableImageButton2.setId(R.id.text_input_end_icon);
        if (ho3.m3807k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        this.f15448m = checkableImageButton2;
        this.f15449n = new C0876ti(this, s31Var);
        C0098c9 c0098c9 = new C0098c9(getContext(), null);
        this.f15458w = c0098c9;
        TypedArray typedArray = (TypedArray) s31Var.f11802c;
        if (typedArray.hasValue(38)) {
            this.f15445d = ho3.m3802f(getContext(), s31Var, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f15446e = dy0.m2466s(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            m9156i(s31Var.m7212w(37));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setCheckable(false);
        checkableImageButton.setFocusable(false);
        if (!typedArray.hasValue(54)) {
            if (typedArray.hasValue(32)) {
                this.f15452q = ho3.m3802f(getContext(), s31Var, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f15453r = dy0.m2466s(typedArray.getInt(33, -1), null);
            }
        }
        final int i2 = 1;
        if (typedArray.hasValue(30)) {
            m9154g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27)) {
                m9153f(typedArray.getText(27));
            }
            checkableImageButton2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(54)) {
            if (typedArray.hasValue(55)) {
                this.f15452q = ho3.m3802f(getContext(), s31Var, 55);
            }
            if (typedArray.hasValue(56)) {
                this.f15453r = dy0.m2466s(typedArray.getInt(56, -1), null);
            }
            m9154g(typedArray.getBoolean(54, false) ? 1 : 0);
            m9153f(typedArray.getText(52));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            pt1.m6581o("endIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.f15454s) {
            this.f15454s = dimensionPixelSize;
            checkableImageButton2.setMinimumWidth(dimensionPixelSize);
            checkableImageButton2.setMinimumHeight(dimensionPixelSize);
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeM4258h = iw2.m4258h(typedArray.getInt(31, -1));
            this.f15455t = scaleTypeM4258h;
            checkableImageButton2.setScaleType(scaleTypeM4258h);
            checkableImageButton.setScaleType(scaleTypeM4258h);
        }
        c0098c9.setVisibility(8);
        c0098c9.setId(R.id.textinput_suffix_text);
        c0098c9.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c0098c9.setAccessibilityLiveRegion(1);
        c0098c9.setTextAppearance(typedArray.getResourceId(73, 0));
        if (typedArray.hasValue(74)) {
            c0098c9.setTextColor(s31Var.m7211v(74));
        }
        CharSequence text = typedArray.getText(72);
        this.f15457v = TextUtils.isEmpty(text) ? null : text;
        c0098c9.setText(text);
        m9161n();
        frameLayout.addView(checkableImageButton2);
        addView(c0098c9);
        addView(frameLayout);
        addView(checkableImageButton);
        checkableImageButton.setOnFocusableChangedListener(new InterfaceC0770qo(this) { // from class: wf0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ zf0 f13864b;

            {
                this.f13864b = this;
            }

            @Override // p000.InterfaceC0770qo
            /* JADX INFO: renamed from: d */
            public final void mo4113d() {
                int i3 = i;
                zf0 zf0Var = this.f13864b;
                switch (i3) {
                    case 0:
                        CheckableImageButton checkableImageButton3 = zf0Var.f15444c;
                        iw2.m4238J(checkableImageButton3, zf0Var.f15447f, checkableImageButton3.getContentDescription());
                        break;
                    default:
                        CheckableImageButton checkableImageButton4 = zf0Var.f15448m;
                        iw2.m4238J(checkableImageButton4, zf0Var.f15456u, checkableImageButton4.getContentDescription());
                        break;
                }
            }
        });
        checkableImageButton2.setOnFocusableChangedListener(new InterfaceC0770qo(this) { // from class: wf0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ zf0 f13864b;

            {
                this.f13864b = this;
            }

            @Override // p000.InterfaceC0770qo
            /* JADX INFO: renamed from: d */
            public final void mo4113d() {
                int i3 = i2;
                zf0 zf0Var = this.f13864b;
                switch (i3) {
                    case 0:
                        CheckableImageButton checkableImageButton3 = zf0Var.f15444c;
                        iw2.m4238J(checkableImageButton3, zf0Var.f15447f, checkableImageButton3.getContentDescription());
                        break;
                    default:
                        CheckableImageButton checkableImageButton4 = zf0Var.f15448m;
                        iw2.m4238J(checkableImageButton4, zf0Var.f15456u, checkableImageButton4.getContentDescription());
                        break;
                }
            }
        });
        textInputLayout.f2227l0.add(yf0Var);
        if (textInputLayout.f2218e != null) {
            yf0Var.m8851a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0880tm(this, i2));
    }

    /* JADX INFO: renamed from: a */
    public final ag0 m9148a() {
        ag0 h10Var;
        int i = this.f15450o;
        C0876ti c0876ti = this.f15449n;
        SparseArray sparseArray = (SparseArray) c0876ti.f12396d;
        ag0 ag0Var = (ag0) sparseArray.get(i);
        if (ag0Var != null) {
            return ag0Var;
        }
        zf0 zf0Var = (zf0) c0876ti.f12397e;
        if (i != -1) {
            int i2 = 1;
            if (i == 0) {
                h10Var = new h10(zf0Var, i2);
            } else if (i == 1) {
                h10Var = new ew1(zf0Var, c0876ti.f12395c);
            } else if (i == 2) {
                h10Var = new C0578lq(zf0Var);
            } else {
                if (i != 3) {
                    pt1.m6581o(hl0.m3740e(i, "Invalid end icon mode: "));
                    return null;
                }
                h10Var = new ed0(zf0Var);
            }
        } else {
            h10Var = new h10(zf0Var, 0);
        }
        sparseArray.append(i, h10Var);
        return h10Var;
    }

    /* JADX INFO: renamed from: b */
    public final int m9149b() {
        int marginStart;
        if (m9150c() || m9151d()) {
            CheckableImageButton checkableImageButton = this.f15448m;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.f15458w.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9150c() {
        return this.f15443b.getVisibility() == 0 && this.f15448m.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9151d() {
        return this.f15444c.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m9152e(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        ag0 ag0VarM9148a = m9148a();
        boolean zMo192j = ag0VarM9148a.mo192j();
        CheckableImageButton checkableImageButton = this.f15448m;
        boolean z4 = true;
        if (!zMo192j || (z3 = checkableImageButton.f2128d) == ag0VarM9148a.mo193k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(ag0VarM9148a instanceof ed0) || (zIsActivated = checkableImageButton.isActivated()) == ((ed0) ag0VarM9148a).f3435l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            iw2.m4232D(this.f15442a, checkableImageButton, this.f15452q);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9153f(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f15448m;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            iw2.m4238J(checkableImageButton, this.f15456u, charSequence);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9154g(int i) {
        if (this.f15450o == i) {
            return;
        }
        ag0 ag0VarM9148a = m9148a();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f15440A;
        AccessibilityManager accessibilityManager = this.f15461z;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.f15440A = null;
        ag0VarM9148a.mo200r();
        this.f15450o = i;
        Iterator it = this.f15451p.iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
        m9155h(i != 0);
        ag0 ag0VarM9148a2 = m9148a();
        int iMo186d = this.f15449n.f12394b;
        if (iMo186d == 0) {
            iMo186d = ag0VarM9148a2.mo186d();
        }
        Drawable drawableM8590h = iMo186d != 0 ? xk1.m8590h(getContext(), iMo186d) : null;
        CheckableImageButton checkableImageButton = this.f15448m;
        checkableImageButton.setImageDrawable(drawableM8590h);
        TextInputLayout textInputLayout = this.f15442a;
        if (drawableM8590h != null) {
            iw2.m4253b(textInputLayout, checkableImageButton, this.f15452q, this.f15453r);
            iw2.m4232D(textInputLayout, checkableImageButton, this.f15452q);
        }
        checkableImageButton.setCheckable(ag0VarM9148a2.mo192j());
        if (!ag0VarM9148a2.mo191i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        ag0VarM9148a2.mo199q();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListenerMo190h = ag0VarM9148a2.mo190h();
        this.f15440A = touchExplorationStateChangeListenerMo190h;
        if (touchExplorationStateChangeListenerMo190h != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.f15440A);
        }
        View.OnClickListener onClickListenerMo188f = ag0VarM9148a2.mo188f();
        View.OnLongClickListener onLongClickListener = this.f15456u;
        checkableImageButton.setOnClickListener(onClickListenerMo188f);
        iw2.m4234F(checkableImageButton, onLongClickListener);
        int iMo185c = ag0VarM9148a2.mo185c();
        m9153f(iMo185c != 0 ? getResources().getText(iMo185c) : null);
        EditText editText = this.f15460y;
        if (editText != null) {
            ag0VarM9148a2.mo194l(editText);
            m9157j(ag0VarM9148a2);
        }
        iw2.m4253b(textInputLayout, checkableImageButton, this.f15452q, this.f15453r);
        m9152e(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m9155h(boolean z) {
        EditText editText;
        if (m9150c() != z) {
            CheckableImageButton checkableImageButton = this.f15448m;
            if (!z && checkableImageButton.hasFocus() && (editText = this.f15460y) != null) {
                editText.requestFocus();
            }
            checkableImageButton.setVisibility(z ? 0 : 8);
            m9158k();
            m9160m();
            this.f15442a.m1634s();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9156i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f15444c;
        checkableImageButton.setImageDrawable(drawable);
        m9159l();
        iw2.m4253b(this.f15442a, checkableImageButton, this.f15445d, this.f15446e);
    }

    /* JADX INFO: renamed from: j */
    public final void m9157j(ag0 ag0Var) {
        if (this.f15460y == null) {
            return;
        }
        if (ag0Var.mo187e() != null) {
            this.f15460y.setOnFocusChangeListener(ag0Var.mo187e());
        }
        if (ag0Var.mo189g() != null) {
            this.f15448m.setOnFocusChangeListener(ag0Var.mo189g());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m9158k() {
        this.f15443b.setVisibility((this.f15448m.getVisibility() != 0 || m9151d()) ? 8 : 0);
        setVisibility((m9150c() || m9151d() || ((this.f15457v == null || this.f15459x) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: l */
    public final void m9159l() {
        CheckableImageButton checkableImageButton = this.f15444c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f15442a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f2236q.f6590q && textInputLayout.m1630o()) ? 0 : 8);
        m9158k();
        m9160m();
        if (this.f15450o != 0) {
            return;
        }
        textInputLayout.m1634s();
    }

    /* JADX INFO: renamed from: m */
    public final void m9160m() {
        TextInputLayout textInputLayout = this.f15442a;
        if (textInputLayout.f2218e == null) {
            return;
        }
        this.f15458w.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.f2218e.getPaddingTop(), (m9150c() || m9151d()) ? 0 : textInputLayout.f2218e.getPaddingEnd(), textInputLayout.f2218e.getPaddingBottom());
    }

    /* JADX INFO: renamed from: n */
    public final void m9161n() {
        C0098c9 c0098c9 = this.f15458w;
        int visibility = c0098c9.getVisibility();
        int i = (this.f15457v == null || this.f15459x) ? 8 : 0;
        if (visibility != i) {
            m9148a().mo197o(i == 0);
        }
        m9158k();
        c0098c9.setVisibility(i);
        this.f15442a.m1634s();
    }
}
