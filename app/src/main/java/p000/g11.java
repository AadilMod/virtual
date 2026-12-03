package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class g11 extends AbstractC0256cy implements i60 {

    /* JADX INFO: renamed from: c */
    public final Handler f4327c;

    /* JADX INFO: renamed from: d */
    public final boolean f4328d;

    /* JADX INFO: renamed from: e */
    public final g11 f4329e;

    public g11(Handler handler, boolean z) {
        this.f4327c = handler;
        this.f4328d = z;
        this.f4329e = z ? this : new g11(handler, true);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g11)) {
            return false;
        }
        g11 g11Var = (g11) obj;
        return g11Var.f4327c == this.f4327c && g11Var.f4328d == this.f4328d;
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: f */
    public final ta0 mo2718f(long j, final ar2 ar2Var, InterfaceC1113zx interfaceC1113zx) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f4327c.postDelayed(ar2Var, j)) {
            return new ta0() { // from class: e11
                @Override // p000.ta0
                /* JADX INFO: renamed from: c */
                public final void mo1391c() {
                    this.f3277a.f4327c.removeCallbacks(ar2Var);
                }
            };
        }
        m3250z(interfaceC1113zx, ar2Var);
        return wr1.f14028a;
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: g */
    public final void mo2719g(long j, C0464im c0464im) {
        bo0 bo0Var = new bo0(3, c0464im, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f4327c.postDelayed(bo0Var, j)) {
            c0464im.m4173v(new C0281dm(new f11(0, this, bo0Var), 1));
        } else {
            m3250z(c0464im.f5664e, bo0Var);
        }
    }

    public final int hashCode() {
        return (this.f4328d ? 1231 : 1237) ^ System.identityHashCode(this.f4327c);
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        g11 g11Var;
        String str;
        q50 q50Var = ja0.f6084a;
        g11 g11Var2 = zg1.f15489a;
        if (this == g11Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                g11Var = g11Var2.f4329e;
            } catch (UnsupportedOperationException unused) {
                g11Var = null;
            }
            str = this == g11Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f4327c.toString();
        if (!this.f4328d) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        if (this.f4327c.post(runnable)) {
            return;
        }
        m3250z(interfaceC1113zx, runnable);
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: x */
    public final boolean mo2058x(InterfaceC1113zx interfaceC1113zx) {
        return (this.f4328d && mb1.m5298b(Looper.myLooper(), this.f4327c.getLooper())) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public final void m3250z(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        c91 c91Var = (c91) interfaceC1113zx.get(w11.f13681e);
        if (c91Var != null) {
            c91Var.cancel(cancellationException);
        }
        q50 q50Var = ja0.f6084a;
        c50.f1570c.mo1306w(interfaceC1113zx, runnable);
    }
}
