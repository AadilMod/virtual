package p000;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final class n73 {

    /* JADX INFO: renamed from: a */
    public ye1 f8268a;

    /* JADX INFO: renamed from: b */
    public boolean f8269b = false;

    /* JADX INFO: renamed from: c */
    public boolean f8270c = false;

    /* JADX INFO: renamed from: d */
    public boolean f8271d = true;

    /* JADX INFO: renamed from: e */
    public boolean f8272e = false;

    /* JADX INFO: renamed from: f */
    public Executor f8273f;

    /* JADX INFO: renamed from: g */
    public volatile RunnableC0065bc f8274g;

    /* JADX INFO: renamed from: h */
    public volatile RunnableC0065bc f8275h;

    /* JADX INFO: renamed from: i */
    public final Semaphore f8276i;

    /* JADX INFO: renamed from: j */
    public final Set f8277j;

    public n73(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f8276i = new Semaphore(0);
        this.f8277j = set;
    }

    /* JADX INFO: renamed from: a */
    public final void m5567a() {
        if (this.f8274g != null) {
            boolean z = this.f8269b;
            if (!z) {
                if (z) {
                    m5569c();
                } else {
                    this.f8272e = true;
                }
            }
            RunnableC0065bc runnableC0065bc = this.f8275h;
            RunnableC0065bc runnableC0065bc2 = this.f8274g;
            if (runnableC0065bc != null) {
                runnableC0065bc2.getClass();
                this.f8274g = null;
                return;
            }
            runnableC0065bc2.getClass();
            RunnableC0065bc runnableC0065bc3 = this.f8274g;
            runnableC0065bc3.f1236c.set(true);
            if (runnableC0065bc3.f1234a.cancel(false)) {
                this.f8275h = this.f8274g;
            }
            this.f8274g = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5568b() {
        if (this.f8275h != null || this.f8274g == null) {
            return;
        }
        this.f8274g.getClass();
        if (this.f8273f == null) {
            this.f8273f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        RunnableC0065bc runnableC0065bc = this.f8274g;
        Executor executor = this.f8273f;
        if (runnableC0065bc.f1235b == 1) {
            runnableC0065bc.f1235b = 2;
            executor.execute(runnableC0065bc.f1234a);
            return;
        }
        int iM5079t = li2.m5079t(runnableC0065bc.f1235b);
        if (iM5079t == 1) {
            C0933v1.m7860g("Cannot execute task: the task is already running.");
        } else if (iM5079t != 2) {
            C0933v1.m7860g("We should never reach this state");
        } else {
            C0933v1.m7860g("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5569c() {
        m5567a();
        this.f8274g = new RunnableC0065bc(this);
        m5568b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
