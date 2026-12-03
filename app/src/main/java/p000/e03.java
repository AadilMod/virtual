package p000;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class e03 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f3268a;

    public e03(View view) {
        this.f3268a = new WeakReference(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m2488a(float f) {
        View view = (View) this.f3268a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2489b() {
        View view = (View) this.f3268a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2490c(long j) {
        View view = (View) this.f3268a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2491d(f03 f03Var) {
        View view = (View) this.f3268a.get();
        if (view != null) {
            if (f03Var != null) {
                view.animate().setListener(new C0056b3(f03Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2492e(float f) {
        View view = (View) this.f3268a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
