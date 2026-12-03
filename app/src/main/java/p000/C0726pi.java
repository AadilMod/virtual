package p000;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: pi */
/* JADX INFO: loaded from: classes.dex */
public final class C0726pi extends AbstractC0857t {

    /* JADX INFO: renamed from: f */
    public final Thread f10339f;

    /* JADX INFO: renamed from: m */
    public final zg0 f10340m;

    public C0726pi(InterfaceC1113zx interfaceC1113zx, Thread thread, zg0 zg0Var) {
        super(interfaceC1113zx, true);
        this.f10339f = thread;
        this.f10340m = zg0Var;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: f */
    public final void mo3302f(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f10339f;
        if (mb1.m5298b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
