package p000;

/* JADX INFO: loaded from: classes.dex */
public final class dp0 implements to0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ b30 f3122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ to0 f3123b;

    public dp0(b30 b30Var, to0 to0Var) {
        this.f3122a = b30Var;
        this.f3123b = to0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r8.mo592b(r7, r0) == r5) goto L23;
     */
    @Override // p000.to0
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo592b(Object obj, InterfaceC0659nx interfaceC0659nx) {
        cp0 cp0Var;
        if (interfaceC0659nx instanceof cp0) {
            cp0Var = (cp0) interfaceC0659nx;
            int i = cp0Var.f2523c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cp0Var.f2523c = i - Integer.MIN_VALUE;
            } else {
                cp0Var = new cp0(this, interfaceC0659nx);
            }
        } else {
            cp0Var = new cp0(this, interfaceC0659nx);
        }
        Object objInvoke = cp0Var.f2522b;
        int i2 = cp0Var.f2523c;
        boolean z = true;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (i2 == 0) {
            iw2.m4236H(objInvoke);
            cp0Var.f2521a = this;
            cp0Var.f2525e = obj;
            cp0Var.f2523c = 1;
            objInvoke = this.f3122a.invoke(obj, cp0Var);
            if (objInvoke != enumC0475iy) {
            }
            return enumC0475iy;
        }
        if (i2 == 1) {
            obj = cp0Var.f2525e;
            this = cp0Var.f2521a;
            iw2.m4236H(objInvoke);
        } else {
            if (i2 != 2) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = cp0Var.f2521a;
            iw2.m4236H(objInvoke);
        }
        if (z) {
            return fu2.f4218a;
        }
        throw new C0442i(this);
        if (((Boolean) objInvoke).booleanValue()) {
            to0 to0Var = this.f3123b;
            cp0Var.f2521a = this;
            cp0Var.f2525e = null;
            cp0Var.f2523c = 2;
        } else {
            z = false;
        }
        if (z) {
            return fu2.f4218a;
        }
        throw new C0442i(this);
    }
}
