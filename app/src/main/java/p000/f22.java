package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f22 implements yg0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ j22 f3747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ e22 f3748b;

    public /* synthetic */ f22(j22 j22Var, e22 e22Var) {
        this.f3747a = j22Var;
        this.f3748b = e22Var;
    }

    @Override // p000.yg0
    /* JADX INFO: renamed from: a */
    public final void mo2572a(Object obj, vm0 vm0Var) {
        g03 g03Var = (g03) obj;
        e22 e22Var = this.f3748b;
        if (vm0Var != null) {
            e22Var.mo2572a(null, vm0Var);
            return;
        }
        iw2.m4271v(g03Var != null, "Got event without value or error set", new Object[0]);
        j22 j22Var = this.f3747a;
        e22Var.mo2572a(new s22(j22Var, g03Var, j22Var.f5951b), null);
    }
}
