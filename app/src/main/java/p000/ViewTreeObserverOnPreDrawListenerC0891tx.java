package p000;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: tx */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0891tx implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12559a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f12560b;

    public ViewTreeObserverOnPreDrawListenerC0891tx(i03 i03Var) {
        this.f12560b = new WeakReference(i03Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws Throwable {
        int i = this.f12559a;
        Object obj = this.f12560b;
        int i2 = 0;
        switch (i) {
            case 0:
                ((CoordinatorLayout) obj).m379p(0);
                break;
            default:
                Log.isLoggable("ViewTarget", 2);
                i03 i03Var = (i03) ((WeakReference) obj).get();
                if (i03Var != null) {
                    ArrayList arrayList = i03Var.f5324b;
                    View view = i03Var.f5323a;
                    if (!arrayList.isEmpty()) {
                        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        int iM3933a = i03Var.m3933a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        int iM3933a2 = i03Var.m3933a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if ((iM3933a > 0 || iM3933a == Integer.MIN_VALUE) && (iM3933a2 > 0 || iM3933a2 == Integer.MIN_VALUE)) {
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            int size = arrayList2.size();
                            while (i2 < size) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ((lh2) obj2).m5054k(iM3933a, iM3933a2);
                            }
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(i03Var.f5325c);
                            }
                            i03Var.f5325c = null;
                            arrayList.clear();
                        }
                    }
                }
                break;
        }
        return true;
    }

    public ViewTreeObserverOnPreDrawListenerC0891tx(CoordinatorLayout coordinatorLayout) {
        this.f12560b = coordinatorLayout;
    }
}
