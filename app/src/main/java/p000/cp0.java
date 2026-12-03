package p000;

/* JADX INFO: loaded from: classes.dex */
public final class cp0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public dp0 f2521a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f2522b;

    /* JADX INFO: renamed from: c */
    public int f2523c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ dp0 f2524d;

    /* JADX INFO: renamed from: e */
    public Object f2525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp0(dp0 dp0Var, InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.f2524d = dp0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f2522b = obj;
        this.f2523c |= Integer.MIN_VALUE;
        return this.f2524d.mo592b(null, this);
    }
}
