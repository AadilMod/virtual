package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class j53 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final TaskCompletionSource f6024a;

    public j53() {
        this.f6024a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo1655a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f6024a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1656b();

    /* JADX INFO: renamed from: c */
    public final TaskCompletionSource m4386c() {
        return this.f6024a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo1656b();
        } catch (Exception e) {
            mo1655a(e);
        }
    }

    public j53(TaskCompletionSource taskCompletionSource) {
        this.f6024a = taskCompletionSource;
    }
}
