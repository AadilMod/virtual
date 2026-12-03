package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ea0 extends Exception {

    /* JADX INFO: renamed from: a */
    public final Throwable f3397a;

    public ea0(Throwable th, AbstractC0256cy abstractC0256cy, InterfaceC1113zx interfaceC1113zx) {
        super("Coroutine dispatcher " + abstractC0256cy + " threw an exception, context = " + interfaceC1113zx, th);
        this.f3397a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f3397a;
    }
}
