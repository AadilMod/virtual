package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class l90 implements Executor {

    /* JADX INFO: renamed from: a */
    public static final l90 f7146a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ l90[] f7147b;

    static {
        l90 l90Var = new l90("INSTANCE", 0);
        f7146a = l90Var;
        f7147b = new l90[]{l90Var};
    }

    public static l90 valueOf(String name) {
        return (l90) Enum.valueOf(l90.class, name);
    }

    public static l90[] values() {
        return (l90[]) f7147b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
