package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class p40 implements InterfaceC0085bw {

    /* JADX INFO: renamed from: a */
    public final Context f10136a;

    /* JADX INFO: renamed from: b */
    public final y72 f10137b;

    public p40(Context context, y72 y72Var) {
        this.f10136a = context.getApplicationContext();
        this.f10137b = y72Var;
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        ph2 ph2VarM6483g = ph2.m6483g(this.f10136a);
        y72 y72Var = this.f10137b;
        synchronized (ph2VarM6483g) {
            ((HashSet) ph2VarM6483g.f10337d).remove(y72Var);
            if (ph2VarM6483g.f10335b && ((HashSet) ph2VarM6483g.f10337d).isEmpty()) {
                y90 y90Var = (y90) ph2VarM6483g.f10336c;
                ((ConnectivityManager) ((i12) y90Var.f14797d).get()).unregisterNetworkCallback((C0300e5) y90Var.f14798e);
                ph2VarM6483g.f10335b = false;
            }
        }
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: j */
    public final void mo3036j() {
        ph2 ph2VarM6483g = ph2.m6483g(this.f10136a);
        y72 y72Var = this.f10137b;
        synchronized (ph2VarM6483g) {
            ((HashSet) ph2VarM6483g.f10337d).add(y72Var);
            ph2VarM6483g.m6489i();
        }
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: k */
    public final void mo3037k() {
    }
}
