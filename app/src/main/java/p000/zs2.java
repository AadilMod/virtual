package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zs2 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final C0751q6 f15724a;

    /* JADX INFO: renamed from: b */
    public final C0789r6 f15725b;

    /* JADX INFO: renamed from: c */
    public final t10 f15726c;

    /* JADX INFO: renamed from: d */
    public final C0751q6 f15727d;

    /* JADX INFO: renamed from: e */
    public final t10 f15728e;

    /* JADX INFO: renamed from: f */
    public final t10 f15729f;

    public zs2(C0751q6 c0751q6, C0789r6 c0789r6, t10 t10Var, C0751q6 c0751q7, u10 u10Var, t10 t10Var2, t10 t10Var3) {
        this.f15724a = c0751q6;
        this.f15725b = c0789r6;
        this.f15726c = t10Var;
        this.f15727d = c0751q7;
        this.f15728e = t10Var2;
        this.f15729f = t10Var3;
    }

    @Override // p000.e12
    public final Object get() {
        hm0 hm0Var = (hm0) this.f15724a.f10721b.f8859b;
        at2 at2Var = (at2) this.f15725b.f11376b;
        return new vn1(new ij1(((bt2) at2Var).m1197a("FIREBASE_INAPPMESSAGING", new uf0("proto"), new pt1(23)), 14), (j12) this.f15726c.get(), hm0Var, (mn0) this.f15727d.get(), new no2(), (t80) this.f15728e.get(), (Executor) this.f15729f.get());
    }
}
