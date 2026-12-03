package p000;

/* JADX INFO: loaded from: classes.dex */
public final class d30 extends cn2 implements lu0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2836a = 1;

    /* JADX INFO: renamed from: b */
    public int f2837b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f2838c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(s30 s30Var, InterfaceC0659nx interfaceC0659nx) {
        super(3, interfaceC0659nx);
        this.f2838c = s30Var;
    }

    @Override // p000.lu0
    /* JADX INFO: renamed from: a */
    public final Object mo2179a(Object obj, Object obj2, Object obj3) {
        int i = this.f2836a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                return new d30((s30) this.f2838c, (InterfaceC0659nx) obj3).invokeSuspend(fu2Var);
            default:
                ((Boolean) obj2).getClass();
                d30 d30Var = new d30(3, (InterfaceC0659nx) obj3);
                d30Var.f2838c = (gl0) obj;
                return d30Var.invokeSuspend(fu2Var);
        }
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i = this.f2836a;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        switch (i) {
            case 0:
                int i2 = this.f2837b;
                if (i2 == 0) {
                    iw2.m4236H(obj);
                    s30 s30Var = (s30) this.f2838c;
                    this.f2837b = 1;
                    if (s30.m7161a(s30Var, this) == enumC0475iy) {
                        return enumC0475iy;
                    }
                } else {
                    if (i2 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iw2.m4236H(obj);
                }
                return fu2.f4218a;
            default:
                int i3 = this.f2837b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        iw2.m4236H(obj);
                        return obj;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
                gl0 gl0Var = (gl0) this.f2838c;
                this.f2837b = 1;
                gl0Var.getClass();
                Object objM3417a = gl0.m3417a(gl0Var, this);
                return objM3417a == enumC0475iy ? enumC0475iy : objM3417a;
        }
    }

    public /* synthetic */ d30(int i, InterfaceC0659nx interfaceC0659nx) {
        super(i, interfaceC0659nx);
    }
}
