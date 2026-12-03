package p000;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: tm */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0880tm implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12444a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12445b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0880tm(Object obj, int i) {
        this.f12444a = i;
        this.f12445b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.f12444a;
        Object obj = this.f12445b;
        switch (i) {
            case 1:
                zf0 zf0Var = (zf0) obj;
                AccessibilityManager accessibilityManager = zf0Var.f15461z;
                if (zf0Var.f15440A != null && accessibilityManager != null && zf0Var.isAttachedToWindow()) {
                    accessibilityManager.addTouchExplorationStateChangeListener(zf0Var.f15440A);
                    break;
                }
                break;
            case 2:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = fz2.f4305a;
                view2.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        int i = this.f12444a;
        Object obj = this.f12445b;
        switch (i) {
            case 0:
                ViewOnKeyListenerC0954vm viewOnKeyListenerC0954vm = (ViewOnKeyListenerC0954vm) obj;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC0954vm.f13422D;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC0954vm.f13422D = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC0954vm.f13422D.removeGlobalOnLayoutListener(viewOnKeyListenerC0954vm.f13432o);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                zf0 zf0Var = (zf0) obj;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = zf0Var.f15440A;
                if (touchExplorationStateChangeListener != null && (accessibilityManager = zf0Var.f15461z) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                    break;
                }
                break;
            case 2:
                break;
            case 3:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) obj;
                l21 l21Var = hideBottomViewOnScrollBehavior.f1973h;
                if (l21Var != null && (accessibilityManager2 = hideBottomViewOnScrollBehavior.f1972g) != null) {
                    accessibilityManager2.removeTouchExplorationStateChangeListener(l21Var);
                    hideBottomViewOnScrollBehavior.f1973h = null;
                    break;
                }
                break;
            case 4:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) obj;
                l21 l21Var2 = hideViewOnScrollBehavior.f1981c;
                if (l21Var2 != null && (accessibilityManager3 = hideViewOnScrollBehavior.f1980b) != null) {
                    accessibilityManager3.removeTouchExplorationStateChangeListener(l21Var2);
                    hideViewOnScrollBehavior.f1981c = null;
                    break;
                }
                break;
            default:
                mj2 mj2Var = (mj2) obj;
                ViewTreeObserver viewTreeObserver2 = mj2Var.f7877u;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        mj2Var.f7877u = view.getViewTreeObserver();
                    }
                    mj2Var.f7877u.removeGlobalOnLayoutListener(mj2Var.f7871o);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m7553a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m7554b(View view) {
    }

    /* JADX INFO: renamed from: c */
    private final void m7555c(View view) {
    }

    /* JADX INFO: renamed from: d */
    private final void m7556d(View view) {
    }

    /* JADX INFO: renamed from: e */
    private final void m7557e(View view) {
    }
}
