package p000;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: d5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0264d5 implements OnSuccessListener, OnFailureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0097c8 f2854a;

    public /* synthetic */ C0264d5(C0097c8 c0097c8) {
        this.f2854a = c0097c8;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        boolean z = exc instanceof cm0;
        C0097c8 c0097c8 = this.f2854a;
        if (z || (exc instanceof un0)) {
            c0097c8.m1341r(null);
        } else {
            ((ScheduledExecutorService) c0097c8.f1599b).execute(new RunnableC0439hx((InterfaceC1074yv) c0097c8.f1600c, exc.getMessage(), 1));
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        this.f2854a.m1341r(((ix0) obj).f5861a);
    }
}
