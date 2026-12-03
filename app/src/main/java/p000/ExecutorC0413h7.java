package p000;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: h7 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0413h7 implements Executor {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ ExecutorC0413h7 f4856b = new ExecutorC0413h7(3);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ ExecutorC0413h7 f4857c = new ExecutorC0413h7(4);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4858a;

    public /* synthetic */ ExecutorC0413h7(int i) {
        this.f4858a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f4858a) {
            case 0:
                new Thread(runnable).start();
                break;
            case 1:
                iw2.m4270u().post(runnable);
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
