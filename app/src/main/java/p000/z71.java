package p000;

/* JADX INFO: loaded from: classes.dex */
public final class z71 extends c92 {

    /* JADX INFO: renamed from: a */
    public int f15283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ju0 f15284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0659nx f15285c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z71(InterfaceC0659nx interfaceC0659nx, InterfaceC0659nx interfaceC0659nx2, ju0 ju0Var) {
        super(interfaceC0659nx);
        this.f15284b = ju0Var;
        this.f15285c = interfaceC0659nx2;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i = this.f15283a;
        if (i != 0) {
            if (i != 1) {
                C0933v1.m7860g("This coroutine had already completed");
                return null;
            }
            this.f15283a = 2;
            iw2.m4236H(obj);
            return obj;
        }
        this.f15283a = 1;
        iw2.m4236H(obj);
        ju0 ju0Var = this.f15284b;
        ju0Var.getClass();
        lt2.m5162g(2, ju0Var);
        return ju0Var.invoke(this.f15285c, this);
    }
}
