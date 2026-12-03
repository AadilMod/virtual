package p000;

/* JADX INFO: loaded from: classes.dex */
public final class x81 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zy1 f14280b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f14281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(zy1 zy1Var, Long l, InterfaceC0659nx interfaceC0659nx) {
        super(2, interfaceC0659nx);
        this.f14280b = zy1Var;
        this.f14281c = l;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        x81 x81Var = new x81(this.f14280b, this.f14281c, interfaceC0659nx);
        x81Var.f14279a = obj;
        return x81Var;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        x81 x81Var = (x81) create((mp1) obj, (InterfaceC0659nx) obj2);
        fu2 fu2Var = fu2.f4218a;
        x81Var.invokeSuspend(fu2Var);
        return fu2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        iw2.m4236H(obj);
        ((mp1) this.f14279a).m5407c(this.f14280b, this.f14281c);
        return fu2.f4218a;
    }
}
