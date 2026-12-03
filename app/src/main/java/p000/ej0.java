package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ej0 extends xr1 {

    /* JADX INFO: renamed from: b */
    public boolean f3521b;

    /* JADX INFO: renamed from: c */
    public final ak2 f3522c;

    /* JADX INFO: renamed from: d */
    public final EnumC0505jr f3523d;

    /* JADX INFO: renamed from: e */
    public final ay0[] f3524e;

    public ej0(ak2 ak2Var, EnumC0505jr enumC0505jr, ay0[] ay0VarArr) {
        wx0.m8383g("error must not be OK", !ak2Var.m240f());
        this.f3522c = ak2Var;
        this.f3523d = enumC0505jr;
        this.f3524e = ay0VarArr;
    }

    @Override // p000.xr1, p000.InterfaceC0469ir
    /* JADX INFO: renamed from: h */
    public final void mo2736h(InterfaceC0542kr interfaceC0542kr) {
        wx0.m8393q("already started", !this.f3521b);
        this.f3521b = true;
        ay0[] ay0VarArr = this.f3524e;
        int length = ay0VarArr.length;
        int i = 0;
        while (true) {
            ak2 ak2Var = this.f3522c;
            if (i >= length) {
                interfaceC0542kr.mo2837j(ak2Var, this.f3523d, new fn1());
                return;
            } else {
                ay0VarArr[i].mo772R(ak2Var);
                i++;
            }
        }
    }

    @Override // p000.xr1, p000.InterfaceC0469ir
    /* JADX INFO: renamed from: i */
    public final void mo2737i(c61 c61Var) {
        c61Var.m1311a(this.f3522c, "error");
        c61Var.m1311a(this.f3523d, "progress");
    }

    public ej0(ak2 ak2Var, ay0[] ay0VarArr) {
        this(ak2Var, EnumC0505jr.f6372a, ay0VarArr);
    }
}
