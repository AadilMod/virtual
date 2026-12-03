package p000;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: xf */
/* JADX INFO: loaded from: classes.dex */
public final class C1021xf {

    /* JADX INFO: renamed from: b */
    public static final Executor f14369b;

    /* JADX INFO: renamed from: a */
    public InterfaceC0984wf f14370a = new C0947vf();

    static {
        Executor ia0Var;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors < 2) {
            iAvailableProcessors = 2;
        }
        q50 q50Var = ja0.f6084a;
        c50.f1570c.getClass();
        AbstractC0256cy abstractC0256cyMo2059y = nu2.f8697c.mo2059y(iAvailableProcessors, "firestore.BackgroundQueue");
        ph0 ph0Var = abstractC0256cyMo2059y instanceof ph0 ? (ph0) abstractC0256cyMo2059y : null;
        if (ph0Var == null || (ia0Var = ph0Var.mo1307z()) == null) {
            ia0Var = new ia0(abstractC0256cyMo2059y);
        }
        f14369b = ia0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8540a() {
        InterfaceC0984wf interfaceC0984wf = this.f14370a;
        if (!(interfaceC0984wf instanceof C0947vf)) {
            C0933v1.m7860g("drain() may not be called more than once");
            return;
        }
        this.f14370a = w11.f13678b;
        C0947vf c0947vf = (C0947vf) interfaceC0984wf;
        c0947vf.f13351a.acquire(c0947vf.f13352b);
    }

    /* JADX INFO: renamed from: b */
    public final void m8541b(Runnable runnable) {
        InterfaceC0984wf interfaceC0984wf = this.f14370a;
        if (!(interfaceC0984wf instanceof C0947vf)) {
            C0933v1.m7860g("submit() may not be called after drain()");
            return;
        }
        ((C0947vf) interfaceC0984wf).f13352b++;
        f14369b.execute(new RunnableC0553l1(7, runnable, interfaceC0984wf));
    }
}
