package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f91 extends yu0 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3847a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f91(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.f3847a = i3;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        switch (this.f3847a) {
            case 0:
                ((g91) this.receiver).mo2240r((Throwable) obj);
                return fu2.f4218a;
            default:
                v82 v82Var = (v82) obj;
                v82Var.getClass();
                rx2 rx2Var = rx2.f11715a;
                fx2 fx2VarM3539b0 = gx2.m3539b0();
                fx2VarM3539b0.m3196n("/".concat(v82Var.mo5642q()));
                return (gx2) fx2VarM3539b0.m3525b();
        }
    }
}
