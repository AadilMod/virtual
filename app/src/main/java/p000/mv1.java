package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class mv1 extends ay0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ nv1 f8058m;

    public mv1(nv1 nv1Var) {
        this.f8058m = nv1Var;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: R */
    public final void mo772R(ak2 ak2Var) {
        fv1 fv1Var = this.f8058m.f8701a;
        boolean zM240f = ak2Var.m240f();
        kv1 kv1Var = fv1Var.f4227a;
        if (kv1Var.f6976e == null && kv1Var.f6977f == null) {
            return;
        }
        ev1 ev1Var = fv1Var.f4228b;
        if (zM240f) {
            ((AtomicLong) ev1Var.f3682b).getAndIncrement();
        } else {
            ((AtomicLong) ev1Var.f3683c).getAndIncrement();
        }
    }
}
