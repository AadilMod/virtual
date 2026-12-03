package p000;

/* JADX INFO: renamed from: gt */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0398gt {
    /* JADX INFO: renamed from: a */
    public final C0775qt m3514a(InterfaceC1008x2 interfaceC1008x2) {
        return new C0775qt(this, xx0.f14612n, interfaceC1008x2);
    }

    /* JADX INFO: renamed from: b */
    public final void m3515b() {
        m3516c(new df0(0));
    }

    /* JADX INFO: renamed from: c */
    public final void m3516c(InterfaceC0700ot interfaceC0700ot) {
        try {
            mo3517d(interfaceC0700ot);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lt2.m5156N(th);
            AbstractC0694on.m6246n(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo3517d(InterfaceC0700ot interfaceC0700ot);

    /* JADX INFO: renamed from: e */
    public final xj1 m3518e() {
        return new ak1(this, 1);
    }
}
