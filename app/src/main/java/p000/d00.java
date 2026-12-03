package p000;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface d00 {
    boolean isAvailableOnDevice();

    void onClearCredential(C0079bq c0079bq, CancellationSignal cancellationSignal, Executor executor, b00 b00Var);

    void onGetCredential(Context context, vw0 vw0Var, CancellationSignal cancellationSignal, Executor executor, b00 b00Var);
}
