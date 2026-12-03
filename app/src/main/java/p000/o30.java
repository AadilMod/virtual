package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class o30 extends cn2 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8822a = 1;

    /* JADX INFO: renamed from: b */
    public int f8823b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ s30 f8824c;

    /* JADX INFO: renamed from: d */
    public Object f8825d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f8826e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f8827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o30(w52 w52Var, s30 s30Var, u52 u52Var, InterfaceC0659nx interfaceC0659nx) {
        super(1, interfaceC0659nx);
        this.f8826e = w52Var;
        this.f8824c = s30Var;
        this.f8827f = u52Var;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(InterfaceC0659nx interfaceC0659nx) {
        int i = this.f8822a;
        Object obj = this.f8827f;
        Object obj2 = this.f8826e;
        s30 s30Var = this.f8824c;
        switch (i) {
            case 0:
                return new o30((w52) obj2, s30Var, (u52) obj, interfaceC0659nx);
            default:
                return new o30(s30Var, (InterfaceC1113zx) obj2, (ju0) obj, interfaceC0659nx);
        }
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f8822a;
        fu2 fu2Var = fu2.f4218a;
        InterfaceC0659nx interfaceC0659nx = (InterfaceC0659nx) obj;
        switch (i) {
            case 0:
                break;
        }
        return ((o30) create(interfaceC0659nx)).invokeSuspend(fu2Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) throws Throwable {
        w52 w52Var;
        u52 u52Var;
        a20 a20Var;
        Object obj2;
        int iHashCode;
        int i = this.f8822a;
        Object obj3 = this.f8827f;
        Object obj4 = this.f8826e;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        s30 s30Var = this.f8824c;
        int i2 = 1;
        InterfaceC0659nx interfaceC0659nx = null;
        switch (i) {
            case 0:
                u52 u52Var2 = (u52) obj3;
                w52 w52Var2 = (w52) obj4;
                int i3 = this.f8823b;
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            w52Var = (w52) ((Serializable) this.f8825d);
                            iw2.m4236H(obj);
                        } else {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                u52Var2 = (u52) ((Serializable) this.f8825d);
                                iw2.m4236H(obj);
                                u52Var2.f12653a = ((Number) obj).intValue();
                                return fu2.f4218a;
                            }
                            u52Var = (u52) ((Serializable) this.f8825d);
                            iw2.m4236H(obj);
                        }
                        u52Var.f12653a = ((Number) obj).intValue();
                        return fu2.f4218a;
                    }
                    iw2.m4236H(obj);
                    this.f8825d = w52Var2;
                    this.f8823b = 1;
                    obj = s30Var.m7168h(this);
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                    w52Var = w52Var2;
                    w52Var.f13714a = obj;
                    kh2 kh2VarM7166f = s30Var.m7166f();
                    this.f8825d = u52Var2;
                    this.f8823b = 2;
                    obj = kh2VarM7166f.m4783a();
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                    u52Var = u52Var2;
                    u52Var.f12653a = ((Number) obj).intValue();
                    return fu2.f4218a;
                } catch (C0623my unused) {
                    Object obj5 = w52Var2.f13714a;
                    this.f8825d = u52Var2;
                    this.f8823b = 3;
                    obj = s30Var.m7169i(obj5, true, this);
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                }
            default:
                int i4 = this.f8823b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        iw2.m4236H(obj);
                    } else if (i4 == 2) {
                        a20Var = (a20) this.f8825d;
                        iw2.m4236H(obj);
                        obj2 = a20Var.f21b;
                        if (obj2 != null) {
                            iHashCode = obj2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        if (iHashCode != a20Var.f22c) {
                            if (!mb1.m5298b(a20Var.f21b, obj)) {
                                this.f8825d = obj;
                                this.f8823b = 3;
                                if (s30Var.m7169i(obj, true, this) == enumC0475iy) {
                                    return enumC0475iy;
                                }
                            }
                            return obj;
                        }
                        C0933v1.m7860g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    } else {
                        if (i4 == 3) {
                            Object obj6 = this.f8825d;
                            iw2.m4236H(obj);
                            return obj6;
                        }
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                iw2.m4236H(obj);
                this.f8823b = 1;
                obj = s30.m7165e(s30Var, true, this);
                if (obj == enumC0475iy) {
                    return enumC0475iy;
                }
                a20Var = (a20) obj;
                k20 k20Var = new k20((ju0) obj3, a20Var, interfaceC0659nx, i2);
                this.f8825d = a20Var;
                this.f8823b = 2;
                obj = xx0.m8690t((InterfaceC1113zx) obj4, k20Var, this);
                if (obj == enumC0475iy) {
                    return enumC0475iy;
                }
                obj2 = a20Var.f21b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode != a20Var.f22c) {
                    C0933v1.m7860g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    return null;
                }
                if (!mb1.m5298b(a20Var.f21b, obj)) {
                    this.f8825d = obj;
                    this.f8823b = 3;
                    if (s30Var.m7169i(obj, true, this) == enumC0475iy) {
                        return enumC0475iy;
                    }
                }
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o30(s30 s30Var, InterfaceC1113zx interfaceC1113zx, ju0 ju0Var, InterfaceC0659nx interfaceC0659nx) {
        super(1, interfaceC0659nx);
        this.f8824c = s30Var;
        this.f8826e = interfaceC1113zx;
        this.f8827f = ju0Var;
    }
}
