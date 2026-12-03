package p000;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: renamed from: l4 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0556l4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7053a;

    public /* synthetic */ RunnableC0556l4(int i) {
        this.f7053a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7053a) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.f1842a;
                break;
            case 1:
                b40.m893a();
                break;
            case 2:
                b40.INSTANCE.getClass();
                b40.m905m();
                try {
                    b40.m900h().m7050b("ping").m8724c().getClass();
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 3:
                e80.m2606a();
                break;
            default:
                h61.m3627a();
                break;
        }
    }
}
