package p000;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ln */
/* JADX INFO: loaded from: classes.dex */
public final class C0575ln extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7345a;

    /* JADX INFO: renamed from: b */
    public int f7346b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f7347c;

    /* JADX INFO: renamed from: d */
    public Object f7348d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f7349e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0575ln(y81 y81Var, zy1 zy1Var, Long l, InterfaceC0659nx interfaceC0659nx) {
        super(2, interfaceC0659nx);
        this.f7345a = 4;
        this.f7347c = y81Var;
        this.f7348d = zy1Var;
        this.f7349e = l;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f7345a;
        Object obj2 = this.f7349e;
        switch (i) {
            case 0:
                C0575ln c0575ln = new C0575ln((to0) this.f7348d, (C0649nn) obj2, interfaceC0659nx, 0);
                c0575ln.f7347c = obj;
                return c0575ln;
            case 1:
                C0575ln c0575ln2 = new C0575ln((s30) obj2, interfaceC0659nx);
                c0575ln2.f7347c = obj;
                return c0575ln2;
            case 2:
                C0575ln c0575ln3 = new C0575ln((s30) this.f7348d, (ju0) obj2, interfaceC0659nx, 2);
                c0575ln3.f7347c = obj;
                return c0575ln3;
            case 3:
                return new C0575ln((y81) this.f7348d, (zy1) obj2, this.f7347c, interfaceC0659nx);
            default:
                return new C0575ln((y81) this.f7347c, (zy1) this.f7348d, (Long) obj2, interfaceC0659nx);
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f7345a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                return ((C0575ln) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 1:
                return ((C0575ln) create((to0) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 2:
                return ((C0575ln) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 3:
                return ((C0575ln) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            default:
                return ((C0575ln) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c6  */
    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) throws Throwable {
        to0 to0Var;
        Object obj2;
        xo0 xo0Var;
        Object objMo822t;
        int i = this.f7345a;
        fu2 fu2Var = fu2.f4218a;
        int i2 = 0;
        int i3 = 4;
        Object obj3 = this.f7349e;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        int i4 = 1;
        InterfaceC0659nx interfaceC0659nx = null;
        switch (i) {
            case 0:
                int i5 = this.f7346b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        iw2.m4236H(obj);
                        return fu2Var;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
                InterfaceC0440hy interfaceC0440hy = (InterfaceC0440hy) this.f7347c;
                to0 to0Var2 = (to0) this.f7348d;
                C0649nn c0649nn = (C0649nn) obj3;
                InterfaceC1113zx interfaceC1113zx = c0649nn.f8544a;
                int i6 = c0649nn.f8545b;
                if (i6 == -3) {
                    i6 = -2;
                }
                EnumC0839sj enumC0839sj = c0649nn.f8546c;
                ju0 c0612mn = new C0612mn(c0649nn, interfaceC0659nx, i2);
                uz1 uz1Var = new uz1(by0.m1254s(interfaceC0440hy, interfaceC1113zx), xk1.m8583a(i6, enumC0839sj, 4));
                uz1Var.m7402W(EnumC0549ky.f6996b, uz1Var, c0612mn);
                this.f7346b = 1;
                Object objM2313p = do0.m2313p(to0Var2, uz1Var, true, this);
                if (objM2313p != enumC0475iy) {
                    objM2313p = fu2Var;
                }
                return objM2313p == enumC0475iy ? enumC0475iy : fu2Var;
            case 1:
                s30 s30Var = (s30) obj3;
                int i7 = this.f7346b;
                int i8 = 2;
                int i9 = 3;
                if (i7 == 0) {
                    iw2.m4236H(obj);
                    to0 to0Var3 = (to0) this.f7347c;
                    this.f7347c = to0Var3;
                    this.f7346b = 1;
                    Object objM8690t = xx0.m8690t(s30Var.f11789c.mo3907b(), new a30(s30Var, interfaceC0659nx, i8), this);
                    if (objM8690t != enumC0475iy) {
                        to0Var = to0Var3;
                        obj = objM8690t;
                    }
                    return enumC0475iy;
                }
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 == 3) {
                            iw2.m4236H(obj);
                            return fu2Var;
                        }
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (a20) this.f7348d;
                    to0Var = (to0) this.f7347c;
                    iw2.m4236H(obj);
                    xo0Var = new xo0(new my0(new te0(i3, new te0(5, new te0(i9, new a30(s30Var, interfaceC0659nx, i2), (rj2) s30Var.f11794n.f13766a), new b30(2, null)), new c30(obj2, interfaceC0659nx, i2)), 12), new d30(s30Var, (InterfaceC0659nx) null));
                    this.f7347c = null;
                    this.f7348d = null;
                    this.f7346b = 3;
                    if (!(to0Var instanceof sq2)) {
                        throw ((sq2) to0Var).f12097a;
                    }
                    objMo822t = xo0Var.mo822t(to0Var, this);
                    if (objMo822t != enumC0475iy) {
                        objMo822t = fu2Var;
                    }
                    if (objMo822t != enumC0475iy) {
                        return fu2Var;
                    }
                    return enumC0475iy;
                }
                to0 to0Var4 = (to0) this.f7347c;
                iw2.m4236H(obj);
                to0Var = to0Var4;
                obj2 = (oj2) obj;
                if (obj2 instanceof a20) {
                    a20 a20Var = (a20) obj2;
                    Object obj4 = a20Var.f21b;
                    this.f7347c = to0Var;
                    this.f7348d = a20Var;
                    this.f7346b = 2;
                    if (to0Var.mo592b(obj4, this) != enumC0475iy) {
                    }
                    return enumC0475iy;
                }
                if (obj2 instanceof yt2) {
                    C0933v1.m7860g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return null;
                }
                if (obj2 instanceof g42) {
                    throw ((g42) obj2).f4359b;
                }
                if (obj2 instanceof am0) {
                    return fu2Var;
                }
                xo0Var = new xo0(new my0(new te0(i3, new te0(5, new te0(i9, new a30(s30Var, interfaceC0659nx, i2), (rj2) s30Var.f11794n.f13766a), new b30(2, null)), new c30(obj2, interfaceC0659nx, i2)), 12), new d30(s30Var, (InterfaceC0659nx) null));
                this.f7347c = null;
                this.f7348d = null;
                this.f7346b = 3;
                if (!(to0Var instanceof sq2)) {
                    throw ((sq2) to0Var).f12097a;
                }
                objMo822t = xo0Var.mo822t(to0Var, this);
                if (objMo822t != enumC0475iy) {
                    objMo822t = fu2Var;
                }
                if (objMo822t != enumC0475iy) {
                    return fu2Var;
                }
                return enumC0475iy;
            case 2:
                s30 s30Var2 = (s30) this.f7348d;
                int i10 = this.f7346b;
                if (i10 == 0) {
                    iw2.m4236H(obj);
                    InterfaceC0440hy interfaceC0440hy2 = (InterfaceC0440hy) this.f7347c;
                    C0581lt c0581ltM2919a = f40.m2919a();
                    xl1 xl1Var = new xl1((ju0) obj3, c0581ltM2919a, s30Var2.f11794n.m8165t(), interfaceC0440hy2.mo3907b());
                    if2 if2Var = s30Var2.f11798r;
                    Object objMo5857d = ((C0914uj) if2Var.f5508d).mo5857d(xl1Var);
                    if (objMo5857d instanceof C0769qn) {
                        Throwable th = ((C0769qn) objMo5857d).f11054a;
                        if (th == null) {
                            throw new C0885tr("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(objMo5857d instanceof C0806rn)) {
                        if (((AtomicInteger) ((C0777qv) if2Var.f5509e).f11180b).getAndIncrement() == 0) {
                            xx0.m8682k((InterfaceC0440hy) if2Var.f5506b, new k20(if2Var, interfaceC0659nx, i3));
                        }
                        this.f7346b = 1;
                        Object objM6703h = c0581ltM2919a.m6703h(this);
                        return objM6703h == enumC0475iy ? enumC0475iy : objM6703h;
                    }
                    C0933v1.m7860g("Check failed.");
                } else {
                    if (i10 == 1) {
                        iw2.m4236H(obj);
                        return obj;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 3:
                int i11 = this.f7346b;
                if (i11 == 0) {
                    iw2.m4236H(obj);
                    so0 so0VarMo5501q = ((u20) ((y81) this.f7348d).f14789c.f8105b).mo5501q();
                    this.f7346b = 1;
                    obj = f40.m2934j(so0VarMo5501q, this);
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                } else {
                    if (i11 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iw2.m4236H(obj);
                }
                mp1 mp1Var = (mp1) obj;
                if (mp1Var != null) {
                    zy1 zy1Var = (zy1) obj3;
                    zy1Var.getClass();
                    Object objCopyOf = mp1Var.f7965a.get(zy1Var);
                    if (objCopyOf instanceof byte[]) {
                        byte[] bArr = (byte[]) objCopyOf;
                        objCopyOf = Arrays.copyOf(bArr, bArr.length);
                    }
                    Object obj5 = objCopyOf;
                    if (obj5 != null) {
                        return obj5;
                    }
                }
                return this.f7347c;
            default:
                int i12 = this.f7346b;
                if (i12 != 0) {
                    if (i12 == 1) {
                        iw2.m4236H(obj);
                        return obj;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
                my0 my0Var = ((y81) this.f7347c).f14789c;
                x81 x81Var = new x81((zy1) this.f7348d, (Long) obj3, null);
                this.f7346b = 1;
                Object objMo5497k = my0Var.mo5497k(new xy1(x81Var, interfaceC0659nx, i4), this);
                return objMo5497k == enumC0475iy ? enumC0475iy : objMo5497k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0575ln(s30 s30Var, InterfaceC0659nx interfaceC0659nx) {
        super(2, interfaceC0659nx);
        this.f7345a = 1;
        this.f7349e = s30Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0575ln(y81 y81Var, zy1 zy1Var, Object obj, InterfaceC0659nx interfaceC0659nx) {
        super(2, interfaceC0659nx);
        this.f7345a = 3;
        this.f7348d = y81Var;
        this.f7349e = zy1Var;
        this.f7347c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0575ln(Object obj, Object obj2, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f7345a = i;
        this.f7348d = obj;
        this.f7349e = obj2;
    }
}
