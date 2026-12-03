package p000;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class qu1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f11170a;

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver f11171b;

    /* JADX INFO: renamed from: c */
    public final Runnable f11172c;

    public qu1(View view, Runnable runnable) {
        this.f11170a = view;
        this.f11171b = view.getViewTreeObserver();
        this.f11172c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static void m6855a(View view, Runnable runnable) {
        if (view == null) {
            C0933v1.m7865l("view == null");
            return;
        }
        qu1 qu1Var = new qu1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(qu1Var);
        view.addOnAttachStateChangeListener(qu1Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f11171b.isAlive();
        View view = this.f11170a;
        if (zIsAlive) {
            this.f11171b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f11172c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f11171b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f11171b.isAlive();
        View view2 = this.f11170a;
        if (zIsAlive) {
            this.f11171b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
