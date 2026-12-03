package p000;

/* JADX INFO: loaded from: classes.dex */
public final class e30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f3312a;

    /* JADX INFO: renamed from: b */
    public int f3313b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f30 f3314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e30(f30 f30Var, InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.f3314c = f30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f3312a = obj;
        this.f3313b |= Integer.MIN_VALUE;
        return this.f3314c.mo592b(null, this);
    }
}
