package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fj0 implements InterfaceC0653nr {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4002a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f4003b;

    /* JADX INFO: renamed from: c */
    public final Object f4004c;

    public fj0(ak2 ak2Var, EnumC0505jr enumC0505jr) {
        wx0.m8383g("error must not be OK", !ak2Var.m240f());
        this.f4003b = ak2Var;
        this.f4004c = enumC0505jr;
    }

    @Override // p000.h71
    /* JADX INFO: renamed from: c */
    public final j71 mo3090c() {
        switch (this.f4002a) {
            case 0:
                throw new UnsupportedOperationException("Not a real transport");
            default:
                return ((bi1) this.f4004c).mo3090c();
        }
    }

    @Override // p000.InterfaceC0653nr
    /* JADX INFO: renamed from: e */
    public final InterfaceC0469ir mo3091e(pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, ay0[] ay0VarArr) {
        int i = this.f4002a;
        Object obj = this.f4004c;
        Object obj2 = this.f4003b;
        switch (i) {
            case 0:
                return new ej0((ak2) obj2, (EnumC0505jr) obj, ay0VarArr);
            default:
                C0499jl c0499jl2 = C0499jl.f6240i;
                wx0.m8388l(c0499jl, "callOptions cannot be null");
                ay0 ay0VarMo5140a = ((AbstractC0579lr) obj2).mo5140a(new C0616mr(c0499jl, 0, false, false), fn1Var);
                wx0.m8393q("lb tracer already assigned", ay0VarArr[ay0VarArr.length - 1] == x01.f14183o);
                ay0VarArr[ay0VarArr.length - 1] = ay0VarMo5140a;
                return ((bi1) obj).mo3091e(pn1Var, fn1Var, c0499jl, ay0VarArr);
        }
    }

    public fj0(AbstractC0579lr abstractC0579lr, bi1 bi1Var) {
        this.f4003b = abstractC0579lr;
        this.f4004c = bi1Var;
    }
}
