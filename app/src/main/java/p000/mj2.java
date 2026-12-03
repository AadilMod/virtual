package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class mj2 extends ml1 implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b */
    public final Context f7864b;

    /* JADX INFO: renamed from: c */
    public final el1 f7865c;

    /* JADX INFO: renamed from: d */
    public final bl1 f7866d;

    /* JADX INFO: renamed from: e */
    public final boolean f7867e;

    /* JADX INFO: renamed from: f */
    public final int f7868f;

    /* JADX INFO: renamed from: m */
    public final int f7869m;

    /* JADX INFO: renamed from: n */
    public final ql1 f7870n;

    /* JADX INFO: renamed from: o */
    public final ViewTreeObserverOnGlobalLayoutListenerC0451i8 f7871o;

    /* JADX INFO: renamed from: p */
    public final ViewOnAttachStateChangeListenerC0880tm f7872p;

    /* JADX INFO: renamed from: q */
    public PopupWindow.OnDismissListener f7873q;

    /* JADX INFO: renamed from: r */
    public View f7874r;

    /* JADX INFO: renamed from: s */
    public View f7875s;

    /* JADX INFO: renamed from: t */
    public rl1 f7876t;

    /* JADX INFO: renamed from: u */
    public ViewTreeObserver f7877u;

    /* JADX INFO: renamed from: v */
    public boolean f7878v;

    /* JADX INFO: renamed from: w */
    public boolean f7879w;

    /* JADX INFO: renamed from: x */
    public int f7880x;

    /* JADX INFO: renamed from: y */
    public int f7881y = 0;

    /* JADX INFO: renamed from: z */
    public boolean f7882z;

    public mj2(Context context, el1 el1Var, View view, int i, boolean z) {
        int i2 = 5;
        this.f7871o = new ViewTreeObserverOnGlobalLayoutListenerC0451i8(this, i2);
        this.f7872p = new ViewOnAttachStateChangeListenerC0880tm(this, i2);
        this.f7864b = context;
        this.f7865c = el1Var;
        this.f7867e = z;
        this.f7866d = new bl1(el1Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.f7869m = i;
        Resources resources = context.getResources();
        this.f7868f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f7874r = view;
        this.f7870n = new ql1(context, null, i, 0);
        el1Var.m2757b(this, context);
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: a */
    public final boolean mo5359a() {
        return !this.f7878v && this.f7870n.f14892F.isShowing();
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: c */
    public final void mo5360c() {
        View view;
        if (mo5359a()) {
            return;
        }
        if (this.f7878v || (view = this.f7874r) == null) {
            C0933v1.m7860g("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.f7875s = view;
        ql1 ql1Var = this.f7870n;
        C0061b8 c0061b8 = ql1Var.f14892F;
        C0061b8 c0061b9 = ql1Var.f14892F;
        c0061b8.setOnDismissListener(this);
        ql1Var.f14908v = this;
        ql1Var.f14891E = true;
        c0061b9.setFocusable(true);
        View view2 = this.f7875s;
        boolean z = this.f7877u == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f7877u = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f7871o);
        }
        view2.addOnAttachStateChangeListener(this.f7872p);
        ql1Var.f14907u = view2;
        ql1Var.f14904r = this.f7881y;
        boolean z2 = this.f7879w;
        Context context = this.f7864b;
        bl1 bl1Var = this.f7866d;
        if (!z2) {
            this.f7880x = ml1.m5381o(bl1Var, context, this.f7868f);
            this.f7879w = true;
        }
        ql1Var.m8817r(this.f7880x);
        c0061b9.setInputMethodMode(2);
        Rect rect = this.f7902a;
        ql1Var.f14890D = rect != null ? new Rect(rect) : null;
        ql1Var.mo5360c();
        yc0 yc0Var = ql1Var.f14895c;
        yc0Var.setOnKeyListener(this);
        if (this.f7882z) {
            el1 el1Var = this.f7865c;
            if (el1Var.f3561s != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) yc0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(el1Var.f3561s);
                }
                frameLayout.setEnabled(false);
                yc0Var.addHeaderView(frameLayout, null, false);
            }
        }
        ql1Var.mo4410p(bl1Var);
        ql1Var.mo5360c();
    }

    @Override // p000.qg2
    public final void dismiss() {
        if (mo5359a()) {
            this.f7870n.dismiss();
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: e */
    public final void mo5361e(rl1 rl1Var) {
        this.f7876t = rl1Var;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: f */
    public final void mo5128f(el1 el1Var, boolean z) {
        if (el1Var != this.f7865c) {
            return;
        }
        dismiss();
        rl1 rl1Var = this.f7876t;
        if (rl1Var != null) {
            rl1Var.mo3093f(el1Var, z);
        }
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: h */
    public final yc0 mo5362h() {
        return this.f7870n.f14895c;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: j */
    public final void mo5131j(boolean z) {
        this.f7879w = false;
        bl1 bl1Var = this.f7866d;
        if (bl1Var != null) {
            bl1Var.notifyDataSetChanged();
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: k */
    public final boolean mo5132k(im2 im2Var) {
        boolean z;
        if (im2Var.hasVisibleItems()) {
            ol1 ol1Var = new ol1(this.f7864b, im2Var, this.f7875s, this.f7867e, this.f7869m, 0);
            rl1 rl1Var = this.f7876t;
            ol1Var.f9843h = rl1Var;
            ml1 ml1Var = ol1Var.f9844i;
            if (ml1Var != null) {
                ml1Var.mo5361e(rl1Var);
            }
            int size = im2Var.f3554f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = im2Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            ol1Var.f9842g = z;
            ml1 ml1Var2 = ol1Var.f9844i;
            if (ml1Var2 != null) {
                ml1Var2.mo5365q(z);
            }
            ol1Var.f9845j = this.f7873q;
            this.f7873q = null;
            this.f7865c.m2758c(false);
            ql1 ql1Var = this.f7870n;
            int width = ql1Var.f14898f;
            int iM8816n = ql1Var.m8816n();
            if ((Gravity.getAbsoluteGravity(this.f7881y, this.f7874r.getLayoutDirection()) & 7) == 5) {
                width += this.f7874r.getWidth();
            }
            if (!ol1Var.m6215b()) {
                if (ol1Var.f9840e != null) {
                    ol1Var.m6216d(width, iM8816n, true, true);
                }
            }
            rl1 rl1Var2 = this.f7876t;
            if (rl1Var2 != null) {
                rl1Var2.mo3094v(im2Var);
            }
            return true;
        }
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: l */
    public final boolean mo5133l() {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: m */
    public final Parcelable mo5134m() {
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f7878v = true;
        this.f7865c.m2758c(true);
        ViewTreeObserver viewTreeObserver = this.f7877u;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f7877u = this.f7875s.getViewTreeObserver();
            }
            this.f7877u.removeGlobalOnLayoutListener(this.f7871o);
            this.f7877u = null;
        }
        this.f7875s.removeOnAttachStateChangeListener(this.f7872p);
        PopupWindow.OnDismissListener onDismissListener = this.f7873q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: p */
    public final void mo5364p(View view) {
        this.f7874r = view;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: q */
    public final void mo5365q(boolean z) {
        this.f7866d.f1335c = z;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: r */
    public final void mo5366r(int i) {
        this.f7881y = i;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: s */
    public final void mo5367s(int i) {
        this.f7870n.f14898f = i;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: t */
    public final void mo5368t(PopupWindow.OnDismissListener onDismissListener) {
        this.f7873q = onDismissListener;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: u */
    public final void mo5369u(boolean z) {
        this.f7882z = z;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: v */
    public final void mo5370v(int i) {
        this.f7870n.m8814j(i);
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: d */
    public final void mo5127d(Parcelable parcelable) {
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: n */
    public final void mo5363n(el1 el1Var) {
    }
}
