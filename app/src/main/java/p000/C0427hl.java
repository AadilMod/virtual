package p000;

import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: hl */
/* JADX INFO: loaded from: classes.dex */
public final class C0427hl implements InterfaceC0735pr {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0735pr f5030a;

    public C0427hl(InterfaceC0735pr interfaceC0735pr, hh1 hh1Var) {
        wx0.m8388l(interfaceC0735pr, "delegate");
        this.f5030a = interfaceC0735pr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5030a.close();
    }

    @Override // p000.InterfaceC0735pr
    /* JADX INFO: renamed from: o */
    public final ScheduledExecutorService mo3734o() {
        return this.f5030a.mo3734o();
    }

    @Override // p000.InterfaceC0735pr
    /* JADX INFO: renamed from: s */
    public final InterfaceC0889tv mo3735s(SocketAddress socketAddress, C0698or c0698or, v71 v71Var) {
        return new C0390gl(this, this.f5030a.mo3735s(socketAddress, c0698or, v71Var), c0698or.f9914a);
    }
}
