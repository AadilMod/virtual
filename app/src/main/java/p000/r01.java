package p000;

import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r01 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11310a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0865t7 f11311b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0374g5 f11312c;

    public /* synthetic */ r01(C0865t7 c0865t7, C0374g5 c0374g5, int i) {
        this.f11310a = i;
        this.f11311b = c0865t7;
        this.f11312c = c0374g5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11310a;
        int i2 = 0;
        C0374g5 c0374g5 = this.f11312c;
        C0865t7 c0865t7 = this.f11311b;
        switch (i) {
            case 0:
                c0865t7.m7434p(c0374g5);
                break;
            case 1:
                c0374g5.mo207k();
                c0865t7.f12272a = Tasks.call(rh0.f11519c, new CallableC0757qb(c0865t7, 3));
                break;
            case 2:
                c0865t7.m7434p(c0374g5);
                break;
            case 3:
                int i3 = 1;
                xx0.m8677e(1, "GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
                if (((o51) c0865t7.f12275d) != null) {
                    xx0.m8677e(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
                    ((o51) c0865t7.f12275d).m5795q();
                    c0865t7.f12275d = null;
                }
                ((C0980wb) c0865t7.f12273b).m8222c(new r01(c0865t7, c0374g5, i3));
                break;
            default:
                ((C0980wb) c0865t7.f12273b).m8222c(new r01(c0865t7, c0374g5, i2));
                break;
        }
    }
}
