package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ap0 implements to0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f905a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f906b;

    /* JADX INFO: renamed from: c */
    public final Object f907c;

    /* JADX INFO: renamed from: d */
    public final cn2 f908d;

    public ap0(to0 to0Var, InterfaceC1113zx interfaceC1113zx) {
        this.f906b = interfaceC1113zx;
        this.f907c = v41.m7898w(interfaceC1113zx);
        this.f908d = new k20(to0Var, null, 5);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    @Override // p000.to0
    /* JADX INFO: renamed from: b */
    public final Object mo592b(Object obj, InterfaceC0659nx interfaceC0659nx) {
        zo0 zo0Var;
        int i = this.f905a;
        fu2 fu2Var = fu2.f4218a;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        cn2 cn2Var = this.f908d;
        Object obj2 = this.f907c;
        Object obj3 = this.f906b;
        switch (i) {
            case 0:
                if (interfaceC0659nx instanceof zo0) {
                    zo0Var = (zo0) interfaceC0659nx;
                    int i2 = zo0Var.f15677e;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        zo0Var.f15677e = i2 - Integer.MIN_VALUE;
                    } else {
                        zo0Var = new zo0(this, interfaceC0659nx);
                    }
                } else {
                    zo0Var = new zo0(this, interfaceC0659nx);
                }
                Object objInvoke = zo0Var.f15675c;
                int i3 = zo0Var.f15677e;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            obj = zo0Var.f15674b;
                            this = zo0Var.f15673a;
                            iw2.m4236H(objInvoke);
                        } else if (i3 != 3) {
                            C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    iw2.m4236H(objInvoke);
                    return fu2Var;
                }
                iw2.m4236H(objInvoke);
                if (((t52) obj3).f12256a) {
                    zo0Var.f15677e = 1;
                    if (((to0) obj2).mo592b(obj, zo0Var) != enumC0475iy) {
                        return fu2Var;
                    }
                } else {
                    zo0Var.f15673a = this;
                    zo0Var.f15674b = obj;
                    zo0Var.f15677e = 2;
                    objInvoke = ((c30) cn2Var).invoke(obj, zo0Var);
                    if (objInvoke != enumC0475iy) {
                    }
                }
                return enumC0475iy;
                if (((Boolean) objInvoke).booleanValue()) {
                    return fu2Var;
                }
                ((t52) this.f906b).f12256a = true;
                to0 to0Var = (to0) this.f907c;
                zo0Var.f15673a = null;
                zo0Var.f15674b = null;
                zo0Var.f15677e = 3;
                if (to0Var.mo592b(obj, zo0Var) != enumC0475iy) {
                    return fu2Var;
                }
                return enumC0475iy;
            default:
                Object objM5286D = mb1.m5286D((InterfaceC1113zx) obj3, obj, obj2, (k20) cn2Var, interfaceC0659nx);
                return objM5286D == enumC0475iy ? objM5286D : fu2Var;
        }
    }

    public ap0(t52 t52Var, to0 to0Var, c30 c30Var) {
        this.f906b = t52Var;
        this.f907c = to0Var;
        this.f908d = c30Var;
    }
}
