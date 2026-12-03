package p000;

import java.util.logging.Logger;

/* JADX INFO: renamed from: o1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0664o1 implements nk2 {

    /* JADX INFO: renamed from: a */
    public static final Logger f8807a = Logger.getLogger(AbstractC0664o1.class.getName());

    @Override // p000.nk2
    /* JADX INFO: renamed from: a */
    public final void mo3064a(InterfaceC0959vr interfaceC0959vr) {
        ((AbstractC0744q) this).f10609c.mo3097a(interfaceC0959vr);
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: e */
    public final void mo3068e(int i) {
        qt1 qt1Var = ((rt1) this).f11674m;
        qt1Var.getClass();
        pw1.m6597b();
        RunnableC0627n1 runnableC0627n1 = new RunnableC0627n1(i, qt1Var, 0);
        synchronized (qt1Var.f11164w) {
            runnableC0627n1.run();
        }
    }

    @Override // p000.nk2
    public final void flush() {
        ot0 ot0Var = ((AbstractC0744q) this).f10609c;
        if (ot0Var.isClosed()) {
            return;
        }
        ot0Var.flush();
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: k */
    public final void mo3072k(n02 n02Var) {
        try {
            if (!((AbstractC0744q) this).f10609c.isClosed()) {
                ((AbstractC0744q) this).f10609c.mo3098b(n02Var);
            }
        } finally {
            x01.m8423b(n02Var);
        }
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: l */
    public final void mo3073l() {
        qt1 qt1Var = ((rt1) this).f11674m;
        cm1 cm1Var = qt1Var.f11145d;
        cm1Var.f1738a = qt1Var;
        qt1Var.f11142a = cm1Var;
    }
}
