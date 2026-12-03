package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class l53 extends j53 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ TaskCompletionSource f7087m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ j53 f7088n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y43 f7089o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l53(y43 y43Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, j53 j53Var) {
        super(taskCompletionSource);
        this.f7089o = y43Var;
        this.f7087m = taskCompletionSource2;
        this.f7088n = j53Var;
    }

    @Override // p000.j53
    /* JADX INFO: renamed from: b */
    public final void mo1656b() {
        synchronized (this.f7089o.f14721f) {
            try {
                y43 y43Var = this.f7089o;
                TaskCompletionSource taskCompletionSource = this.f7087m;
                y43Var.f14720e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new sy2(7, y43Var, taskCompletionSource));
                if (this.f7089o.f14727l.getAndIncrement() > 0) {
                    this.f7089o.f14717b.m3976b("Already connected to the service.", new Object[0]);
                }
                y43.m8734b(this.f7089o, this.f7088n);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
