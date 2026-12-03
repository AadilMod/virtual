package p000;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v60 implements b70, OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13183a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13184b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f13185c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13186d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f13187e;

    public /* synthetic */ v60(fx1 fx1Var, long j, Task task, Task task2) {
        this.f13183a = 2;
        this.f13184b = fx1Var;
        this.f13185c = j;
        this.f13187e = task;
        this.f13186d = task2;
    }

    @Override // p000.b70
    /* JADX INFO: renamed from: a */
    public ScheduledFuture mo978a(final w73 w73Var) {
        int i = this.f13183a;
        Object obj = this.f13186d;
        long j = this.f13185c;
        Object obj2 = this.f13187e;
        final a70 a70Var = (a70) this.f13184b;
        switch (i) {
            case 0:
                return a70Var.f91b.schedule(new y60(a70Var, (Runnable) obj2, w73Var, 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return a70Var.f91b.schedule(new Callable() { // from class: z60
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return a70Var.f90a.submit(new RunnableC0553l1(25, callable, w73Var));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        fx1 fx1Var = (fx1) this.f13184b;
        Task task = (Task) this.f13187e;
        Task task2 = (Task) this.f13186d;
        s31 s31Var = fx1Var.f4282y;
        int i = 0;
        if (this.f13185c != fx1Var.f4253B) {
            s31Var.m7205p("Ignoring getToken result, because this was not the latest attempt.", null, new Object[0]);
            return;
        }
        ax1 ax1Var = fx1Var.f4265h;
        ax1 ax1Var2 = ax1.f1032b;
        if (ax1Var != ax1Var2) {
            if (ax1Var == ax1.f1031a) {
                s31Var.m7205p("Not opening connection after token refresh, because connection was set to disconnected", null, new Object[0]);
                return;
            }
            return;
        }
        s31Var.m7205p("Successfully fetched token, opening connection", null, new Object[0]);
        String str = (String) task.getResult();
        String str2 = (String) task2.getResult();
        ax1 ax1Var3 = fx1Var.f4265h;
        xx0.m8679h(ax1Var3 == ax1Var2, "Trying to open network connection while in the wrong state: %s", ax1Var3);
        if (str == null) {
            l72 l72Var = fx1Var.f4258a;
            l72Var.getClass();
            l72Var.m4998n(AbstractC0364fw.f4237c, Boolean.FALSE);
        }
        fx1Var.f4274q = str;
        fx1Var.f4276s = str2;
        fx1Var.f4265h = ax1.f1033c;
        C0851sv c0851sv = new C0851sv(fx1Var.f4278u, fx1Var.f4259b, fx1Var.f4260c, fx1Var, fx1Var.f4252A, str2);
        fx1Var.f4264g = c0851sv;
        s31 s31Var2 = (s31) c0851sv.f12123e;
        if (s31Var2.m7184K()) {
            s31Var2.m7205p("Opening a connection", null, new Object[0]);
        }
        p13 p13Var = (p13) c0851sv.f12121c;
        sy2 sy2Var = p13Var.f10074a;
        j13 j13Var = (j13) sy2Var.f12164b;
        s31 s31Var3 = ((p13) sy2Var.f12165c).f10083j;
        try {
            j13Var.m4335c();
        } catch (k13 e) {
            if (s31Var3.m7184K()) {
                s31Var3.m7205p("Error connecting", e, new Object[0]);
            }
            j13Var.m4333a();
            try {
                m13 m13Var = j13Var.f5945g;
                if (m13Var.f7590g.getState() != Thread.State.NEW) {
                    m13Var.f7590g.join();
                }
                j13Var.f5949k.join();
            } catch (InterruptedException e2) {
                s31Var3.m7208s("Interrupted while shutting down websocket threads", e2);
            }
        }
        p13Var.f10081h = p13Var.f10082i.schedule(new n13(p13Var, i), 30000L, TimeUnit.MILLISECONDS);
    }

    public /* synthetic */ v60(a70 a70Var, Object obj, long j, TimeUnit timeUnit, int i) {
        this.f13183a = i;
        this.f13184b = a70Var;
        this.f13187e = obj;
        this.f13185c = j;
        this.f13186d = timeUnit;
    }
}
