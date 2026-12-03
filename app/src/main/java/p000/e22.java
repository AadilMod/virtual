package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e22 implements yg0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TaskCompletionSource f3303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TaskCompletionSource f3304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f3305c;

    public /* synthetic */ e22(TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, int i) {
        this.f3303a = taskCompletionSource;
        this.f3304b = taskCompletionSource2;
        this.f3305c = i;
    }

    @Override // p000.yg0
    /* JADX INFO: renamed from: a */
    public final void mo2572a(Object obj, vm0 vm0Var) {
        TaskCompletionSource taskCompletionSource = this.f3304b;
        s22 s22Var = (s22) obj;
        TaskCompletionSource taskCompletionSource2 = this.f3303a;
        if (vm0Var != null) {
            taskCompletionSource2.setException(vm0Var);
            return;
        }
        try {
            ((g22) Tasks.await(taskCompletionSource.getTask())).m3262a();
            if (s22Var.f11786d.f3993b && this.f3305c == 2) {
                taskCompletionSource2.setException(new vm0("Failed to get documents from server. (However, these documents may exist in the local cache. Run again without setting source to SERVER to retrieve the cached documents.)", um0.UNAVAILABLE));
            } else {
                taskCompletionSource2.setResult(s22Var);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            AssertionError assertionError = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
            assertionError.initCause(e);
            throw assertionError;
        } catch (ExecutionException e2) {
            AssertionError assertionError2 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
            assertionError2.initCause(e2);
            throw assertionError2;
        }
    }
}
