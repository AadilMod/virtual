package p000;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.aadil.virtual.R;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class ed0 extends ag0 {

    /* JADX INFO: renamed from: e */
    public final int f3428e;

    /* JADX INFO: renamed from: f */
    public final int f3429f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f3430g;

    /* JADX INFO: renamed from: h */
    public AutoCompleteTextView f3431h;

    /* JADX INFO: renamed from: i */
    public final ViewOnClickListenerC1061yi f3432i;

    /* JADX INFO: renamed from: j */
    public final ViewOnFocusChangeListenerC0468iq f3433j;

    /* JADX INFO: renamed from: k */
    public final dd0 f3434k;

    /* JADX INFO: renamed from: l */
    public boolean f3435l;

    /* JADX INFO: renamed from: m */
    public boolean f3436m;

    /* JADX INFO: renamed from: n */
    public boolean f3437n;

    /* JADX INFO: renamed from: o */
    public long f3438o;

    /* JADX INFO: renamed from: p */
    public AccessibilityManager f3439p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f3440q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f3441r;

    /* JADX WARN: Type inference failed for: r0v2, types: [dd0] */
    public ed0(zf0 zf0Var) {
        super(zf0Var);
        this.f3432i = new ViewOnClickListenerC1061yi(this, 2);
        this.f3433j = new ViewOnFocusChangeListenerC0468iq(this, 1);
        this.f3434k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: dd0
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                ed0 ed0Var = this.f2931a;
                AutoCompleteTextView autoCompleteTextView = ed0Var.f3431h;
                if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
                    return;
                }
                ed0Var.f267d.setImportantForAccessibility(z ? 2 : 1);
            }
        };
        this.f3438o = Long.MAX_VALUE;
        this.f3429f = zx0.m9303v(zf0Var.getContext(), R.attr.motionDurationShort3, 67);
        this.f3428e = zx0.m9303v(zf0Var.getContext(), R.attr.motionDurationShort3, 50);
        this.f3430g = zx0.m9304w(zf0Var.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0301e6.f3342a);
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: a */
    public final void mo183a() {
        if (this.f3439p.isTouchExplorationEnabled() && cy0.m2094y(this.f3431h) && !this.f267d.hasFocus()) {
            this.f3431h.dismissDropDown();
        }
        this.f3431h.post(new RunnableC0590m1(this, 15));
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: c */
    public final int mo185c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: d */
    public final int mo186d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: e */
    public final View.OnFocusChangeListener mo187e() {
        return this.f3433j;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo188f() {
        return this.f3432i;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: h */
    public final AccessibilityManager.TouchExplorationStateChangeListener mo190h() {
        return this.f3434k;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: i */
    public final boolean mo191i(int i) {
        return i != 0;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: k */
    public final boolean mo193k() {
        return this.f3437n;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: l */
    public final void mo194l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            pt1.m6575i("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            return;
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f3431h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: bd0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ed0 ed0Var = this.f1250a;
                    long j = jUptimeMillis - ed0Var.f3438o;
                    if (j < 0 || j > 300) {
                        ed0Var.f3436m = false;
                    }
                    ed0Var.m2651t();
                    ed0Var.f3436m = true;
                    ed0Var.f3438o = SystemClock.uptimeMillis();
                }
                return false;
            }
        });
        this.f3431h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: cd0
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                ed0 ed0Var = this.f1651a;
                ed0Var.f3436m = true;
                ed0Var.f3438o = SystemClock.uptimeMillis();
                ed0Var.m2650s(false);
            }
        });
        this.f3431h.setThreshold(0);
        TextInputLayout textInputLayout = this.f264a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f3439p.isTouchExplorationEnabled()) {
            this.f267d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: m */
    public final void mo195m(C0517k2 c0517k2) {
        AccessibilityNodeInfo accessibilityNodeInfo = c0517k2.f6481a;
        if (!cy0.m2094y(this.f3431h)) {
            accessibilityNodeInfo.setClassName("android.widget.Spinner");
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 ? accessibilityNodeInfo.isShowingHintText() : c0517k2.m4621c(4)) {
            if (i >= 26) {
                accessibilityNodeInfo.setHintText(null);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", null);
            }
        }
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: n */
    public final void mo196n(AccessibilityEvent accessibilityEvent) {
        if (!this.f3439p.isEnabled() || cy0.m2094y(this.f3431h)) {
            return;
        }
        boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f3437n && !this.f3431h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            m2651t();
            this.f3436m = true;
            this.f3438o = SystemClock.uptimeMillis();
        }
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: q */
    public final void mo199q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f3430g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f3429f);
        int i = 1;
        valueAnimatorOfFloat.addUpdateListener(new m70(this, i));
        this.f3441r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f3428e);
        valueAnimatorOfFloat2.addUpdateListener(new m70(this, i));
        this.f3440q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new C0056b3(this, 3));
        this.f3439p = (AccessibilityManager) this.f266c.getSystemService("accessibility");
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: r */
    public final void mo200r() {
        AutoCompleteTextView autoCompleteTextView = this.f3431h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f3431h.setOnDismissListener(null);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m2650s(boolean z) {
        if (this.f3437n != z) {
            this.f3437n = z;
            this.f3441r.cancel();
            this.f3440q.start();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2651t() {
        if (this.f3431h == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f3438o;
        if (jUptimeMillis < 0 || jUptimeMillis > 300) {
            this.f3436m = false;
        }
        if (this.f3436m) {
            this.f3436m = false;
            return;
        }
        m2650s(!this.f3437n);
        boolean z = this.f3437n;
        AutoCompleteTextView autoCompleteTextView = this.f3431h;
        if (!z) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            this.f3431h.showDropDown();
        }
    }
}
