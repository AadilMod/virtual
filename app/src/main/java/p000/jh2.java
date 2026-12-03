package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jh2 extends cn2 implements ju0 {
    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        return new jh2(2, interfaceC0659nx);
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        jh2 jh2Var = (jh2) create((to0) obj, (InterfaceC0659nx) obj2);
        fu2 fu2Var = fu2.f4218a;
        jh2Var.invokeSuspend(fu2Var);
        return fu2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        iw2.m4236H(obj);
        return fu2.f4218a;
    }
}
