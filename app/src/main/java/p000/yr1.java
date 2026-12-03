package p000;

import android.util.Log;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class yr1 {

    /* JADX INFO: renamed from: a */
    public boolean f15100a = false;

    /* JADX INFO: renamed from: a */
    public final Object m8922a(Callable callable) {
        mb1.m5310r("runInTransaction called when an existing transaction is already in progress.", !this.f15100a);
        this.f15100a = true;
        try {
            Object objCall = callable.call();
            this.f15100a = false;
            return objCall;
        } catch (Throwable th) {
            try {
                Log.e("NoopPersistenceManager", "Caught Throwable.", th);
                throw new RuntimeException(th);
            } catch (Throwable th2) {
                this.f15100a = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0316el m8923b(t22 t22Var) {
        return new C0316el(new i51(jf0.f6169e, t22Var.f12213b.f10097e), false, false);
    }

    /* JADX INFO: renamed from: c */
    public final void m8924c(t22 t22Var) {
        m8928g();
    }

    /* JADX INFO: renamed from: d */
    public final void m8925d(t22 t22Var) {
        m8928g();
    }

    /* JADX INFO: renamed from: e */
    public final void m8926e(iw1 iw1Var, C0363fv c0363fv) {
        m8928g();
    }

    /* JADX INFO: renamed from: f */
    public final void m8927f(t22 t22Var, rr1 rr1Var) {
        m8928g();
    }

    /* JADX INFO: renamed from: g */
    public final void m8928g() {
        mb1.m5310r("Transaction expected to already be in progress.", this.f15100a);
    }
}
