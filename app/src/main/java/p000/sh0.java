package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class sh0 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11965a;

    /* JADX INFO: renamed from: b */
    public final o51 f11966b;

    public /* synthetic */ sh0(o51 o51Var, int i) {
        this.f11965a = i;
        this.f11966b = o51Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f11965a;
        o51 o51Var = this.f11966b;
        switch (i) {
            case 0:
                Executor executor = (Executor) o51Var.f8859b;
                zx0.m9290f(executor);
                return executor;
            case 1:
                Executor executor2 = (Executor) o51Var.f8860c;
                zx0.m9290f(executor2);
                return executor2;
            default:
                Executor executor3 = (Executor) o51Var.f8861d;
                zx0.m9290f(executor3);
                return executor3;
        }
    }
}
