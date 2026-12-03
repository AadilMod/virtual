package p000;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nm2 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8535a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qm2 f8536b;

    public /* synthetic */ nm2(qm2 qm2Var, int i) {
        this.f8535a = i;
        this.f8536b = qm2Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f8535a;
        fu2 fu2Var = fu2.f4218a;
        qm2 qm2Var = this.f8536b;
        switch (i) {
            case 0:
                qm2Var.m6819Y();
                break;
            default:
                ks0 ks0VarM3840Q = qm2Var.m3840Q();
                o51 o51VarM746P = ay0.m746P(ks0VarM3840Q, "swap_horiz", "Sending request", "VIP device reset", "Please wait a moment");
                x03 x03Var = x03.INSTANCE;
                Context applicationContext = ks0VarM3840Q.getApplicationContext();
                applicationContext.getClass();
                C0613mo c0613mo = new C0613mo(o51VarM746P, qm2Var, ks0VarM3840Q, 4);
                x03Var.getClass();
                x03.m8441i(applicationContext, c0613mo);
                break;
        }
        return fu2Var;
    }
}
