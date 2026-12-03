package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class zg2 extends ya1 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p30 f15490a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ if2 f15491b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg2(p30 p30Var, if2 if2Var) {
        super(1);
        this.f15490a = p30Var;
        this.f15491b = if2Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) throws ea0 {
        fu2 fu2Var;
        fu2 fu2Var2;
        Throwable th = (Throwable) obj;
        this.f15490a.invoke(th);
        C0914uj c0914uj = (C0914uj) this.f15491b.f5508d;
        c0914uj.m7745g(th, false);
        do {
            Object objM7737D = c0914uj.m7737D();
            fu2Var = null;
            if (objM7737D instanceof C0806rn) {
                objM7737D = null;
            }
            fu2Var2 = fu2.f4218a;
            if (objM7737D != null) {
                ((xl1) objM7737D).f14486b.m5141U(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                fu2Var = fu2Var2;
            }
        } while (fu2Var != null);
        return fu2Var2;
    }
}
