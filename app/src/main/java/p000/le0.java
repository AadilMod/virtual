package p000;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class le0 extends dy0 {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ dy0 f7203r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ThreadPoolExecutor f7204s;

    public le0(dy0 dy0Var, ThreadPoolExecutor threadPoolExecutor) {
        this.f7203r = dy0Var;
        this.f7204s = threadPoolExecutor;
    }

    @Override // p000.dy0
    /* JADX INFO: renamed from: q */
    public final void mo2474q(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f7204s;
        try {
            this.f7203r.mo2474q(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p000.dy0
    /* JADX INFO: renamed from: r */
    public final void mo2475r(if2 if2Var) {
        ThreadPoolExecutor threadPoolExecutor = this.f7204s;
        try {
            this.f7203r.mo2475r(if2Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
