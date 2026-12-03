package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c73 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1592a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasePendingResult f1593b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1594c;

    public c73(p53 p53Var, u73 u73Var) {
        this.f1593b = u73Var;
        Objects.requireNonNull(p53Var);
        this.f1594c = p53Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m1318a(Status status) {
        g92 g92Var;
        switch (this.f1592a) {
            case 0:
                if (!status.m1513c()) {
                    ((TaskCompletionSource) this.f1594c).setException(v41.m7891k(status));
                    return;
                }
                BasePendingResult basePendingResult = this.f1593b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                do0.m2309l("Result has already been consumed.", !basePendingResult.f1905g);
                try {
                    if (!basePendingResult.f1900b.await(0L, timeUnit)) {
                        basePendingResult.m1515c(Status.f1892n);
                    }
                } catch (InterruptedException unused) {
                    basePendingResult.m1515c(Status.f1890f);
                }
                do0.m2309l("Result is not ready.", basePendingResult.m1516d());
                synchronized (basePendingResult.f1899a) {
                    do0.m2309l("Result has already been consumed.", !basePendingResult.f1905g);
                    do0.m2309l("Result is not ready.", basePendingResult.m1516d());
                    g92Var = basePendingResult.f1903e;
                    basePendingResult.f1903e = null;
                    basePendingResult.f1905g = true;
                    break;
                }
                if (basePendingResult.f1902d.getAndSet(null) != null) {
                    qm0.m6792b();
                    return;
                } else {
                    do0.m2306i(g92Var);
                    ((TaskCompletionSource) this.f1594c).setResult(null);
                    return;
                }
            default:
                ((p53) this.f1594c).f10162a.remove(this.f1593b);
                return;
        }
    }

    public c73(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, vh1 vh1Var) {
        this.f1593b = basePendingResult;
        this.f1594c = taskCompletionSource;
    }
}
