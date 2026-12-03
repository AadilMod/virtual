package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class xm0 {

    /* JADX INFO: renamed from: a */
    public final ur2 f14503a;

    /* JADX INFO: renamed from: b */
    public final t80 f14504b;

    /* JADX INFO: renamed from: c */
    public C0058b5 f14505c;

    /* JADX INFO: renamed from: d */
    public final Executor f14506d;

    /* JADX WARN: Multi-variable type inference failed */
    public xm0(s41 s41Var, mn0 mn0Var, ur2 ur2Var, t80 t80Var, Executor executor) throws Exception {
        fp0 lp0Var;
        fp0 lp0Var2;
        this.f14503a = ur2Var;
        this.f14504b = t80Var;
        this.f14506d = executor;
        ((ln0) mn0Var).m5106c().addOnSuccessListener(executor, new qm0(4));
        ld2 ld2Var = s41Var.f11816f;
        vq0 vq0Var = s41Var.f11811a;
        vq0 vq0Var2 = s41Var.f11820j.f12641b;
        vq0 vq0Var3 = s41Var.f11812b;
        int i = fp0.f4086a;
        xk1.m8604v(vq0Var, "source1 is null");
        xk1.m8604v(vq0Var2, "source2 is null");
        xk1.m8604v(vq0Var3, "source3 is null");
        int i2 = 1;
        qp0 qp0Var = new qp0(new r12[]{vq0Var, vq0Var2, vq0Var3}, 1);
        po2 po2Var = xx0.f14609e;
        int i3 = fp0.f4086a;
        xk1.m8572G(3, "maxConcurrency");
        xk1.m8572G(i3, "bufferSize");
        if (qp0Var instanceof vc2) {
            Object objCall = ((vc2) qp0Var).call();
            lp0Var = objCall == null ? yp0.f15072b : new wq0(objCall, po2Var);
        } else {
            lp0Var = new lp0(qp0Var, i3);
        }
        tp0 tp0Var = new tp0(lp0Var, new qm0(24));
        bd2 bd2Var = ld2Var.f7194a;
        xk1.m8604v(bd2Var, "scheduler is null");
        xk1.m8572G(i3, "bufferSize");
        fq0 fq0Var = new fq0(tp0Var, bd2Var, i3);
        o41 o41Var = new o41(s41Var, i2);
        xk1.m8572G(2, "prefetch");
        if (fq0Var instanceof vc2) {
            Object objCall2 = ((vc2) fq0Var).call();
            lp0Var2 = objCall2 == null ? yp0.f15072b : new wq0(objCall2, o41Var);
        } else {
            lp0Var2 = new lp0(fq0Var, o41Var);
        }
        bd2 bd2Var2 = ld2Var.f7195b;
        xk1.m8604v(bd2Var2, "scheduler is null");
        xk1.m8572G(i3, "bufferSize");
        new fq0(lp0Var2, bd2Var2, i3).m3120d(new za1(new C1084z4(this, 14)));
    }
}
