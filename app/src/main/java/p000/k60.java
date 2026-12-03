package p000;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k60 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mh1 f6604b;

    public /* synthetic */ k60(mh1 mh1Var, int i) {
        this.f6603a = i;
        this.f6604b = mh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6603a;
        mh1 mh1Var = this.f6604b;
        switch (i) {
            case 0:
                mh1Var.f7800h.mo4979b();
                break;
            default:
                nh1 nh1Var = mh1Var.f7808p;
                nh1 nh1Var2 = mh1Var.f7808p;
                LinkedHashSet linkedHashSet = nh1Var.f8480d.f10931C;
                if (linkedHashSet != null) {
                    linkedHashSet.remove(mh1Var);
                    if (nh1Var2.f8480d.f10931C.isEmpty()) {
                        qh1 qh1Var = nh1Var2.f8480d;
                        qh1Var.f10954Z.m5866r(qh1Var.f10932D, false);
                        qh1 qh1Var2 = nh1Var2.f8480d;
                        qh1Var2.f10931C = null;
                        if (qh1Var2.f10935G.get()) {
                            nh1Var2.f8480d.f10934F.m4053b0(qh1.f10923g0);
                        }
                    }
                }
                break;
        }
    }
}
