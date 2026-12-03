package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wt2 implements Executor {

    /* JADX INFO: renamed from: a */
    public static final wt2 f14088a;

    /* JADX INFO: renamed from: b */
    public static final Handler f14089b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ wt2[] f14090c;

    static {
        wt2 wt2Var = new wt2("INSTANCE", 0);
        f14088a = wt2Var;
        f14090c = new wt2[]{wt2Var};
        f14089b = new Handler(Looper.getMainLooper());
    }

    public static wt2 valueOf(String str) {
        return (wt2) Enum.valueOf(wt2.class, str);
    }

    public static wt2[] values() {
        return (wt2[]) f14090c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f14089b.post(runnable);
    }
}
