package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: i */
/* JADX INFO: loaded from: classes.dex */
public final class C0442i extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient Object f5299a;

    public C0442i(to0 to0Var) {
        super("Flow was aborted, no more elements needed");
        this.f5299a = to0Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
