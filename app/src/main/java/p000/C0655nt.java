package p000;

/* JADX INFO: renamed from: nt */
/* JADX INFO: loaded from: classes.dex */
public final class C0655nt extends AbstractC0398gt {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8674a;

    /* JADX INFO: renamed from: b */
    public final Object f8675b;

    public /* synthetic */ C0655nt(Object obj, int i) {
        this.f8674a = i;
        this.f8675b = obj;
    }

    @Override // p000.AbstractC0398gt
    /* JADX INFO: renamed from: d */
    public final void mo3517d(InterfaceC0700ot interfaceC0700ot) {
        int i = this.f8674a;
        Object obj = this.f8675b;
        switch (i) {
            case 0:
                df0 df0Var = new df0(xx0.f14610f);
                interfaceC0700ot.mo1328b(df0Var);
                try {
                    ((InterfaceC1008x2) obj).run();
                    if (!df0Var.m2243d()) {
                        interfaceC0700ot.mo1327a();
                    }
                    break;
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    if (df0Var.m2243d()) {
                        AbstractC0694on.m6246n(th);
                        return;
                    } else {
                        interfaceC0700ot.onError(th);
                        return;
                    }
                }
                break;
            case 1:
                df0 df0Var2 = new df0(xx0.f14610f);
                interfaceC0700ot.mo1328b(df0Var2);
                try {
                    ((pj0) obj).call();
                    if (!df0Var2.m2243d()) {
                        interfaceC0700ot.mo1327a();
                    }
                    break;
                } catch (Throwable th2) {
                    lt2.m5156N(th2);
                    if (df0Var2.m2243d()) {
                        AbstractC0694on.m6246n(th2);
                        return;
                    } else {
                        interfaceC0700ot.onError(th2);
                        return;
                    }
                }
                break;
            default:
                ((C0775qt) obj).m3516c(new ja2(this, interfaceC0700ot));
                break;
        }
    }
}
