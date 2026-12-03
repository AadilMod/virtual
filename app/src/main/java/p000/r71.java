package p000;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class r71 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11391a;

    /* JADX INFO: renamed from: b */
    public final boolean f11392b;

    /* JADX INFO: renamed from: c */
    public final Object f11393c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f11394d;

    public /* synthetic */ r71(int i, Object obj, Object obj2, boolean z) {
        this.f11391a = i;
        this.f11394d = obj;
        this.f11393c = obj2;
        this.f11392b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w73 w73Var;
        int i = this.f11391a;
        boolean z = this.f11392b;
        Object obj = this.f11394d;
        Object obj2 = this.f11393c;
        switch (i) {
            case 0:
                ((w71) obj).f13755v.m5866r((t71) obj2, z);
                break;
            default:
                View view = (View) obj2;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) obj;
                iz2 iz2Var = swipeDismissBehavior.f1992a;
                if (iz2Var != null && iz2Var.m4305f()) {
                    view.postOnAnimation(this);
                    break;
                } else if (z && (w73Var = swipeDismissBehavior.f1993b) != null) {
                    w73Var.m8166u(view);
                    break;
                }
                break;
        }
    }
}
