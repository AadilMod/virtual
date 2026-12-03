package p000;

import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class a93 extends uy0 {

    /* JADX INFO: renamed from: l */
    public static final e31 f128l = new e31("Auth", new String[]{"GoogleAuthServiceClient"});

    /* JADX INFO: renamed from: c */
    public static void m116c(Status status, Parcelable parcelable, TaskCompletionSource taskCompletionSource) {
        if (e20.m2530X(status, parcelable, taskCompletionSource)) {
            return;
        }
        e31 e31Var = f128l;
        Log.w(e31Var.f3316b, e31Var.m2579c("The task is already complete.", new Object[0]));
    }
}
