package p000;

/* JADX INFO: loaded from: classes.dex */
public final class l30 extends cn2 implements vt0 {

    /* JADX INFO: renamed from: a */
    public Throwable f7043a;

    /* JADX INFO: renamed from: b */
    public int f7044b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ s30 f7045c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l30(s30 s30Var, InterfaceC0659nx interfaceC0659nx) {
        super(1, interfaceC0659nx);
        this.f7045c = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(InterfaceC0659nx interfaceC0659nx) {
        return new l30(this.f7045c, interfaceC0659nx);
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        return ((l30) create((InterfaceC0659nx) obj)).invokeSuspend(fu2.f4218a);
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        oj2 g42Var;
        int i = this.f7044b;
        s30 s30Var = this.f7045c;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            if (i == 0) {
                iw2.m4236H(obj);
                this.f7044b = 1;
                obj = s30.m7165e(s30Var, true, this);
                if (obj == enumC0475iy) {
                    return enumC0475iy;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = this.f7043a;
                    iw2.m4236H(obj);
                    g42Var = new g42(((Number) obj).intValue(), th);
                    return new wv1(g42Var, Boolean.TRUE);
                }
                iw2.m4236H(obj);
            }
            g42Var = (oj2) obj;
        } catch (Throwable th2) {
            kh2 kh2VarM7166f = s30Var.m7166f();
            this.f7043a = th2;
            this.f7044b = 2;
            Integer numM4783a = kh2VarM7166f.m4783a();
            if (numM4783a != enumC0475iy) {
                obj = numM4783a;
                th = th2;
            }
            return enumC0475iy;
        }
        return new wv1(g42Var, Boolean.TRUE);
    }
}
