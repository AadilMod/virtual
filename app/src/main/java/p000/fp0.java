package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class fp0 implements r12 {

    /* JADX INFO: renamed from: a */
    public static final int f4086a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @Override // p000.r12
    /* JADX INFO: renamed from: a */
    public final void mo3117a(xq0 xq0Var) {
        if (xq0Var != null) {
            m3120d(xq0Var);
        } else {
            xk1.m8604v(xq0Var, "s is null");
            m3120d(new sk2(xq0Var));
        }
    }

    /* JADX INFO: renamed from: b */
    public final fq0 m3118b(ku0 ku0Var) {
        xk1.m8604v(ku0Var, "mapper is null");
        xk1.m8572G(Integer.MAX_VALUE, "maxConcurrency");
        return new fq0(this, ku0Var);
    }

    /* JADX INFO: renamed from: c */
    public final vq0 m3119c() {
        int i = f4086a;
        xk1.m8572G(i, "bufferSize");
        AtomicReference atomicReference = new AtomicReference();
        return new vq0(new sq0(atomicReference, i), this, atomicReference, i);
    }

    /* JADX INFO: renamed from: d */
    public final void m3120d(xq0 xq0Var) {
        xk1.m8604v(xq0Var, "s is null");
        try {
            mo1150e(xq0Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lt2.m5156N(th);
            AbstractC0694on.m6246n(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo1150e(xq0 xq0Var);
}
