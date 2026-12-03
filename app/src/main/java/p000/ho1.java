package p000;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ho1 extends FutureTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC0065bc f5101a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho1(RunnableC0065bc runnableC0065bc, w90 w90Var) {
        super(w90Var);
        this.f5101a = runnableC0065bc;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        RunnableC0065bc runnableC0065bc = this.f5101a;
        AtomicBoolean atomicBoolean = runnableC0065bc.f1237d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            runnableC0065bc.m1012a(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            runnableC0065bc.m1012a(null);
        } catch (ExecutionException e2) {
            C0933v1.m7863j("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            C0933v1.m7863j("An error occurred while executing doInBackground()", th);
        }
    }
}
