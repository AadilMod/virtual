package p000;

/* JADX INFO: loaded from: classes.dex */
public final class a30 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45a;

    /* JADX INFO: renamed from: b */
    public int f46b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f47c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a30(Object obj, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f45a = i;
        this.f47c = obj;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f45a;
        Object obj2 = this.f47c;
        switch (i) {
            case 0:
                return new a30((s30) obj2, interfaceC0659nx, 0);
            case 1:
                return new a30((s30) obj2, interfaceC0659nx, 1);
            case 2:
                return new a30((s30) obj2, interfaceC0659nx, 2);
            default:
                return new a30((y81) obj2, interfaceC0659nx, 3);
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f45a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                return ((a30) create((to0) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 1:
                return ((a30) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 2:
                return ((a30) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            default:
                return ((a30) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        if (r10 == r7) goto L33;
     */
    @Override // p000.AbstractC0422hg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.f45a;
        fu2 fu2Var = fu2.f4218a;
        Object obj2 = this.f47c;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        switch (i) {
            case 0:
                int i2 = this.f46b;
                if (i2 == 0) {
                    iw2.m4236H(obj);
                    this.f46b = 1;
                    return s30.m7163c((s30) obj2, this) == enumC0475iy ? enumC0475iy : fu2Var;
                }
                if (i2 == 1) {
                    iw2.m4236H(obj);
                    return fu2Var;
                }
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                s30 s30Var = (s30) obj2;
                int i3 = this.f46b;
                if (i3 == 0) {
                    iw2.m4236H(obj);
                    if2 if2Var = s30Var.f11795o;
                    this.f46b = 1;
                    Object objM6703h = ((C0581lt) if2Var.f5507c).m6703h(this);
                    if (objM6703h != enumC0475iy) {
                        objM6703h = fu2Var;
                    }
                    if (objM6703h != enumC0475iy) {
                    }
                    return enumC0475iy;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        iw2.m4236H(obj);
                        return fu2Var;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
                so0 so0Var = s30Var.m7166f().f6790c;
                boolean z = so0Var instanceof av0;
                ef0 ef0Var = ef0.f3479a;
                EnumC0839sj enumC0839sj = EnumC0839sj.f11981b;
                so0 so0VarMo740g = z ? ((av0) so0Var).mo740g(ef0Var, 0, enumC0839sj) : new C0649nn(so0Var, ef0Var, 0, enumC0839sj);
                f30 f30Var = new f30(s30Var, 1);
                this.f46b = 2;
                if (so0VarMo740g.mo822t(f30Var, this) != enumC0475iy) {
                    return fu2Var;
                }
                return enumC0475iy;
            case 2:
                s30 s30Var2 = (s30) obj2;
                w73 w73Var = s30Var2.f11794n;
                int i4 = this.f46b;
                try {
                    if (i4 == 0) {
                        iw2.m4236H(obj);
                        if (w73Var.m8165t() instanceof am0) {
                            return w73Var.m8165t();
                        }
                        this.f46b = 1;
                        if (s30Var2.m7167g(this) != enumC0475iy) {
                        }
                        return enumC0475iy;
                    }
                    if (i4 == 1) {
                        iw2.m4236H(obj);
                    } else {
                        if (i4 != 2) {
                            C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        iw2.m4236H(obj);
                    }
                    return (oj2) obj;
                    this.f46b = 2;
                    obj = s30.m7164d(s30Var2, false, this);
                } catch (Throwable th) {
                    return new g42(-1, th);
                }
                break;
            default:
                int i5 = this.f46b;
                if (i5 == 0) {
                    iw2.m4236H(obj);
                    so0 so0VarMo5501q = ((u20) ((y81) obj2).f14789c.f8105b).mo5501q();
                    this.f46b = 1;
                    obj = f40.m2934j(so0VarMo5501q, this);
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                } else {
                    if (i5 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iw2.m4236H(obj);
                }
                mp1 mp1Var = (mp1) obj;
                return mp1Var != null ? mp1Var.m5405a() : if0.f5496a;
        }
    }
}
