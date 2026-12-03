package p000;

import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class x52 implements InterfaceC0735pr {

    /* JADX INFO: renamed from: a */
    public final mt1 f14253a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f14254b = new AtomicInteger(1);

    public x52(mt1 mt1Var) {
        this.f14253a = mt1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int iDecrementAndGet = this.f14254b.decrementAndGet();
        wx0.m8391o(iDecrementAndGet, "Reference count has gone negative: %s", iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            this.f14253a.close();
        }
    }

    @Override // p000.InterfaceC0735pr
    /* JADX INFO: renamed from: o */
    public final ScheduledExecutorService mo3734o() {
        return this.f14253a.f8022d;
    }

    @Override // p000.InterfaceC0735pr
    /* JADX INFO: renamed from: s */
    public final InterfaceC0889tv mo3735s(SocketAddress socketAddress, C0698or c0698or, v71 v71Var) {
        return this.f14253a.mo3735s(socketAddress, c0698or, v71Var);
    }
}
