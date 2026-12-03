package p000;

/* JADX INFO: loaded from: classes.dex */
public final class f30 implements to0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3749a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3750b;

    public /* synthetic */ f30(Object obj, int i) {
        this.f3749a = i;
        this.f3750b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // p000.to0
    /* JADX INFO: renamed from: b */
    public final Object mo592b(Object obj, InterfaceC0659nx interfaceC0659nx) throws Throwable {
        e30 e30Var;
        Object objM7164d;
        int i = this.f3749a;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        fu2 fu2Var = fu2.f4218a;
        Object obj2 = this.f3750b;
        switch (i) {
            case 0:
                if (interfaceC0659nx instanceof e30) {
                    e30Var = (e30) interfaceC0659nx;
                    int i2 = e30Var.f3313b;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        e30Var.f3313b = i2 - Integer.MIN_VALUE;
                    } else {
                        e30Var = new e30(this, interfaceC0659nx);
                    }
                } else {
                    e30Var = new e30(this, interfaceC0659nx);
                }
                Object obj3 = e30Var.f3312a;
                int i3 = e30Var.f3313b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        iw2.m4236H(obj3);
                        return fu2Var;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj3);
                to0 to0Var = (to0) obj2;
                oj2 oj2Var = (oj2) obj;
                if (oj2Var instanceof g42) {
                    throw ((g42) oj2Var).f4359b;
                }
                if (!(oj2Var instanceof a20)) {
                    if (oj2Var instanceof am0 ? true : oj2Var instanceof yt2) {
                        C0933v1.m7860g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    } else {
                        p41.m6402a();
                    }
                    return null;
                }
                Object obj4 = ((a20) oj2Var).f21b;
                e30Var.f3313b = 1;
                if (to0Var.mo592b(obj4, e30Var) == enumC0475iy) {
                    return enumC0475iy;
                }
                return fu2Var;
            case 1:
                s30 s30Var = (s30) obj2;
                return ((s30Var.f11794n.m8165t() instanceof am0) || (objM7164d = s30.m7164d(s30Var, true, interfaceC0659nx)) != enumC0475iy) ? fu2Var : objM7164d;
            default:
                ((w52) obj2).f13714a = obj;
                throw new C0442i(this);
        }
    }
}
