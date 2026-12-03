package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fx1 f11254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f11255b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f11256c;

    public /* synthetic */ qw1(fx1 fx1Var, boolean z, boolean z2) {
        this.f11254a = fx1Var;
        this.f11255b = z;
        this.f11256c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fx1 fx1Var = this.f11254a;
        ScheduledExecutorService scheduledExecutorService = fx1Var.f4281x;
        s31 s31Var = fx1Var.f4282y;
        ax1 ax1Var = fx1Var.f4265h;
        xx0.m8679h(ax1Var == ax1.f1031a, "Not in disconnected state: %s", ax1Var);
        fx1Var.f4265h = ax1.f1032b;
        long j = fx1Var.f4253B + 1;
        fx1Var.f4253B = j;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        s31Var.m7205p("Trying to fetch auth token", null, new Object[0]);
        C0058b5 c0058b5 = fx1Var.f4279v;
        int i = 29;
        int i2 = 22;
        ((C0006a5) c0058b5.f1143b).m87b(this.f11255b, new C0097c8(i2, (ScheduledExecutorService) c0058b5.f1144c, new ja2(taskCompletionSource, i)));
        Task task = taskCompletionSource.getTask();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        s31Var.m7205p("Trying to fetch app check token", null, new Object[0]);
        C0058b5 c0058b6 = fx1Var.f4280w;
        ((C0006a5) c0058b6.f1143b).m87b(this.f11256c, new C0097c8(i2, (ScheduledExecutorService) c0058b6.f1144c, new C0777qv(taskCompletionSource2, i)));
        Task task2 = taskCompletionSource2.getTask();
        Tasks.whenAll((Task<?>[]) new Task[]{task, task2}).addOnSuccessListener(scheduledExecutorService, new v60(fx1Var, j, task, task2)).addOnFailureListener(scheduledExecutorService, new sw1(fx1Var, j));
    }
}
