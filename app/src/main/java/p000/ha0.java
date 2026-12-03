package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ha0 extends np2 {

    /* JADX INFO: renamed from: c */
    public int f4887c;

    public ha0(int i) {
        super(0L, false);
        this.f4887c = i;
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC0659nx mo3012d();

    /* JADX INFO: renamed from: f */
    public Throwable mo3666f(Object obj) {
        C0924ut c0924ut = obj instanceof C0924ut ? (C0924ut) obj : null;
        if (c0924ut != null) {
            return c0924ut.f12982a;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m3668h(Throwable th) {
        dy0.m2463n(mo3012d().getContext(), new C0586ly("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo3013i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC0659nx interfaceC0659nxMo3012d = mo3012d();
            interfaceC0659nxMo3012d.getClass();
            fa0 fa0Var = (fa0) interfaceC0659nxMo3012d;
            AbstractC0704ox abstractC0704ox = fa0Var.f3853e;
            Object obj = fa0Var.f3855m;
            InterfaceC1113zx context = abstractC0704ox.getContext();
            Object objM7899x = v41.m7899x(context, obj);
            c91 c91Var = null;
            au2 au2VarM1232G = objM7899x != v41.f13146i ? by0.m1232G(abstractC0704ox, context, objM7899x) : null;
            try {
                InterfaceC1113zx context2 = abstractC0704ox.getContext();
                Object objMo3013i = mo3013i();
                Throwable thMo3666f = mo3666f(objMo3013i);
                if (thMo3666f == null) {
                    int i = this.f4887c;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        c91Var = (c91) context2.get(w11.f13681e);
                    }
                }
                if (c91Var != null && !c91Var.isActive()) {
                    CancellationException cancellationException = c91Var.getCancellationException();
                    mo3665b(cancellationException);
                    abstractC0704ox.resumeWith(iw2.m4260j(cancellationException));
                } else if (thMo3666f != null) {
                    abstractC0704ox.resumeWith(new e92(thMo3666f));
                } else {
                    abstractC0704ox.resumeWith(mo3667g(objMo3013i));
                }
            } finally {
                if (au2VarM1232G == null || au2VarM1232G.m736Y()) {
                    v41.m7896s(context, objM7899x);
                }
            }
        } catch (ea0 e) {
            dy0.m2463n(mo3012d().getContext(), e.f3397a);
        } catch (Throwable th) {
            m3668h(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo3665b(CancellationException cancellationException) {
    }

    /* JADX INFO: renamed from: g */
    public Object mo3667g(Object obj) {
        return obj;
    }
}
