package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q50 extends ph0 {

    /* JADX INFO: renamed from: d */
    public static final q50 f10695d;

    /* JADX INFO: renamed from: c */
    public ExecutorC0403gy f10696c;

    static {
        int i = qp2.f11095c;
        int i2 = qp2.f11096d;
        long j = qp2.f11097e;
        String str = qp2.f11093a;
        q50 q50Var = new q50();
        q50Var.f10696c = new ExecutorC0403gy(i, i2, j, str);
        f10695d = q50Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        this.f10696c.m3568g(runnable, false);
    }

    @Override // p000.ph0
    /* JADX INFO: renamed from: z */
    public final Executor mo1307z() {
        return this.f10696c;
    }
}
