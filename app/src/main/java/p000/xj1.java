package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class xj1 {
    /* JADX INFO: renamed from: a */
    public static nk1 m8563a(Object obj) {
        xk1.m8604v(obj, "item is null");
        return new nk1(obj);
    }

    /* JADX INFO: renamed from: b */
    public final void m8564b(pk1 pk1Var) {
        xk1.m8604v(pk1Var, "observer is null");
        try {
            mo234c(pk1Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lt2.m5156N(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo234c(pk1 pk1Var);
}
