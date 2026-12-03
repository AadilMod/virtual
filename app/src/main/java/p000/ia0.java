package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ia0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final AbstractC0256cy f5443a;

    public ia0(AbstractC0256cy abstractC0256cy) {
        this.f5443a = abstractC0256cy;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws ea0 {
        AbstractC0256cy abstractC0256cy = this.f5443a;
        ef0 ef0Var = ef0.f3479a;
        if (gf2.m3368z(abstractC0256cy, ef0Var)) {
            gf2.m3367y(abstractC0256cy, ef0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f5443a.toString();
    }
}
