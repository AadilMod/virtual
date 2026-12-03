package p000;

/* JADX INFO: loaded from: classes.dex */
public final class x80 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final transient InterfaceC1113zx f14278a;

    public x80(InterfaceC1113zx interfaceC1113zx) {
        this.f14278a = interfaceC1113zx;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.f14278a);
    }
}
