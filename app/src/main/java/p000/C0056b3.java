package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0056b3 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1125a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1126b;

    public C0056b3(f03 f03Var, View view) {
        this.f1125a = 10;
        this.f1126b = f03Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.f1125a;
        Object obj = this.f1126b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f495F = null;
                actionBarOverlayLayout.f510p = false;
                break;
            case 4:
                super.onAnimationCancel(animator);
                FocusRingDrawable focusRingDrawable = (FocusRingDrawable) obj;
                focusRingDrawable.f2120q = 1.0f;
                focusRingDrawable.invalidateSelf();
                break;
            case 10:
                ((f03) obj).mo2096b();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i = this.f1125a;
        Object obj = this.f1126b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f495F = null;
                actionBarOverlayLayout.f510p = false;
                break;
            case 1:
                C0007a6 c0007a6 = (C0007a6) obj;
                ArrayList arrayList = new ArrayList(c0007a6.f70e);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((C0985wg) arrayList.get(i2)).m8258a(c0007a6);
                }
                break;
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.m1552L(5);
                WeakReference weakReference = bottomSheetBehavior.f2024Y;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.f2024Y.get()).requestLayout();
                    break;
                }
                break;
            case 3:
                ed0 ed0Var = (ed0) obj;
                ed0Var.m198p();
                ed0Var.f3441r.start();
                break;
            case 4:
            case 5:
            default:
                super.onAnimationEnd(animator);
                break;
            case 6:
                hj1 hj1Var = (hj1) obj;
                hj1Var.f1716b.setTranslationY(0.0f);
                hj1Var.m3727b(0.0f);
                break;
            case 7:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.m1608w(5);
                WeakReference weakReference2 = sideSheetBehavior.f2147p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.f2147p.get()).requestLayout();
                    break;
                }
                break;
            case 8:
                gn2 gn2Var = (gn2) obj;
                View view = gn2Var.f4599e;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int height = view.getHeight();
                ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(gn2Var.f4598d);
                duration.addListener(new fn2(gn2Var, layoutParams, height));
                duration.addUpdateListener(new C0577lp(1, gn2Var, layoutParams));
                duration.start();
                break;
            case 9:
                ((os2) obj).m6323m();
                animator.removeListener(this);
                break;
            case 10:
                ((f03) obj).mo2874a();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f1125a) {
            case 5:
                super.onAnimationRepeat(animator);
                tc1 tc1Var = (tc1) this.f1126b;
                tc1Var.f12338f = (tc1Var.f12338f + 1) % tc1Var.f12337e.f14951e.length;
                tc1Var.f12339m = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.f1125a;
        Object obj = this.f1126b;
        switch (i) {
            case 1:
                C0007a6 c0007a6 = (C0007a6) obj;
                ArrayList arrayList = new ArrayList(c0007a6.f70e);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((C0985wg) arrayList.get(i2)).m8259b(c0007a6);
                }
                break;
            case 10:
                ((f03) obj).mo2097c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ C0056b3(Object obj, int i) {
        this.f1125a = i;
        this.f1126b = obj;
    }
}
