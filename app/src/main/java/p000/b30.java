package p000;

/* JADX INFO: loaded from: classes.dex */
public final class b30 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f1127a;

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        b30 b30Var = new b30(2, interfaceC0659nx);
        b30Var.f1127a = obj;
        return b30Var;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        return ((b30) create((oj2) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2.f4218a);
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        iw2.m4236H(obj);
        return Boolean.valueOf(!(((oj2) this.f1127a) instanceof am0));
    }
}
