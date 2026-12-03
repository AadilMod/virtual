package p000;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class uz2 extends AbstractC0741px {

    /* JADX INFO: renamed from: a */
    public C0609mk f13063a;

    @Override // p000.AbstractC0741px
    /* JADX INFO: renamed from: k */
    public boolean mo1521k(CoordinatorLayout coordinatorLayout, View view, int i) {
        mo1534v(coordinatorLayout, view, i);
        if (this.f13063a == null) {
            C0609mk c0609mk = new C0609mk();
            c0609mk.f7887c = view;
            this.f13063a = c0609mk;
        }
        C0609mk c0609mk2 = this.f13063a;
        View view2 = (View) c0609mk2.f7887c;
        c0609mk2.f7885a = view2.getTop();
        c0609mk2.f7886b = view2.getLeft();
        C0609mk c0609mk3 = this.f13063a;
        View view3 = (View) c0609mk3.f7887c;
        int top = 0 - (view3.getTop() - c0609mk3.f7885a);
        WeakHashMap weakHashMap = fz2.f4305a;
        view3.offsetTopAndBottom(top);
        view3.offsetLeftAndRight(0 - (view3.getLeft() - c0609mk3.f7886b));
        return true;
    }

    /* JADX INFO: renamed from: v */
    public void mo1534v(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.m380q(view, i);
    }
}
