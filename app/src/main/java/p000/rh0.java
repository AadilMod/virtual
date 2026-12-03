package p000;

import android.os.AsyncTask;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class rh0 {

    /* JADX INFO: renamed from: a */
    public static final Executor f11517a = TaskExecutors.MAIN_THREAD;

    /* JADX INFO: renamed from: b */
    public static final vz1 f11518b = new vz1();

    /* JADX INFO: renamed from: c */
    public static final hh1 f11519c;

    static {
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        f11519c = new hh1();
    }
}
