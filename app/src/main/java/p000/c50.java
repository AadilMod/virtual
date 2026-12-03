package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class c50 extends ph0 implements Executor {

    /* JADX INFO: renamed from: c */
    public static final c50 f1570c = new c50();

    /* JADX INFO: renamed from: d */
    public static final AbstractC0256cy f1571d;

    static {
        nu2 nu2Var = nu2.f8697c;
        int i = oo2.f9889a;
        if (64 >= i) {
            i = 64;
        }
        f1571d = nu2Var.mo2059y(ye3.m8826E(i, 12, "kotlinx.coroutines.io.parallelism"), null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo1306w(ef0.f3479a, runnable);
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        f1571d.mo1306w(interfaceC1113zx, runnable);
    }

    @Override // p000.ph0
    /* JADX INFO: renamed from: z */
    public final Executor mo1307z() {
        return this;
    }
}
