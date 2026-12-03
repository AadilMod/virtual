package p000;

/* JADX INFO: renamed from: mn */
/* JADX INFO: loaded from: classes.dex */
public final class C0612mn extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7927a;

    /* JADX INFO: renamed from: b */
    public int f7928b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f7929c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0649nn f7930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0612mn(C0649nn c0649nn, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f7927a = i;
        this.f7930d = c0649nn;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f7927a;
        C0649nn c0649nn = this.f7930d;
        switch (i) {
            case 0:
                C0612mn c0612mn = new C0612mn(c0649nn, interfaceC0659nx, 0);
                c0612mn.f7929c = obj;
                return c0612mn;
            default:
                C0612mn c0612mn2 = new C0612mn(c0649nn, interfaceC0659nx, 1);
                c0612mn2.f7929c = obj;
                return c0612mn2;
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f7927a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                return ((C0612mn) create((uz1) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            default:
                return ((C0612mn) create((to0) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
        }
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i = this.f7927a;
        C0649nn c0649nn = this.f7930d;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                int i2 = this.f7928b;
                if (i2 == 0) {
                    iw2.m4236H(obj);
                    uz1 uz1Var = (uz1) this.f7929c;
                    this.f7928b = 1;
                    Object objMo822t = c0649nn.f8547d.mo822t(new pe2(uz1Var), this);
                    if (objMo822t != enumC0475iy) {
                        objMo822t = fu2Var;
                    }
                    if (objMo822t != enumC0475iy) {
                        objMo822t = fu2Var;
                    }
                    if (objMo822t == enumC0475iy) {
                        return enumC0475iy;
                    }
                } else {
                    if (i2 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iw2.m4236H(obj);
                }
                return fu2Var;
            default:
                int i3 = this.f7928b;
                if (i3 == 0) {
                    iw2.m4236H(obj);
                    to0 to0Var = (to0) this.f7929c;
                    this.f7928b = 1;
                    Object objMo822t2 = c0649nn.f8547d.mo822t(to0Var, this);
                    if (objMo822t2 != enumC0475iy) {
                        objMo822t2 = fu2Var;
                    }
                    if (objMo822t2 == enumC0475iy) {
                        return enumC0475iy;
                    }
                } else {
                    if (i3 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iw2.m4236H(obj);
                }
                return fu2Var;
        }
    }
}
