package p000;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class mx1 extends se1 {

    /* JADX INFO: renamed from: a */
    public final px1 f8097a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f8098b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ px1 f8099c;

    public mx1(px1 px1Var, px1 px1Var2) {
        this.f8099c = px1Var;
        this.f8097a = px1Var2;
    }

    @Override // p000.se1
    /* JADX INFO: renamed from: a */
    public final qe1 mo5478a(ux1 ux1Var) {
        if (this.f8098b.compareAndSet(false, true)) {
            fo2 fo2VarMo2969n = this.f8099c.f10569w.mo2969n();
            px1 px1Var = this.f8097a;
            Objects.requireNonNull(px1Var);
            fo2VarMo2969n.execute(new RunnableC0590m1(px1Var, 26));
        }
        return qe1.m6743b("pick_first: requesting connection");
    }
}
