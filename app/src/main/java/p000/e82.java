package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class e82 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3378a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ f82 f3379b;

    public /* synthetic */ e82(f82 f82Var, int i) {
        this.f3378a = i;
        this.f3379b = f82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3378a;
        int i2 = 0;
        f82 f82Var = this.f3379b;
        switch (i) {
            case 0:
                if (!f82Var.f3829f) {
                    f82Var.f3830g = null;
                } else {
                    long jM3732a = f82Var.f3828e - f82Var.f3827d.m3732a();
                    if (jM3732a <= 0) {
                        f82Var.f3829f = false;
                        f82Var.f3830g = null;
                        f82Var.f3826c.run();
                    } else {
                        f82Var.f3830g = f82Var.f3824a.schedule(new e82(f82Var, 1), jM3732a, TimeUnit.NANOSECONDS);
                    }
                }
                break;
            default:
                f82Var.f3825b.execute(new e82(f82Var, i2));
                break;
        }
    }
}
