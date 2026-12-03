package p000;

/* JADX INFO: loaded from: classes.dex */
public final class m30 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7603a;

    /* JADX INFO: renamed from: b */
    public int f7604b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean f7605c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s30 f7606d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f7607e;

    /* JADX INFO: renamed from: f */
    public Object f7608f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m30(s30 s30Var, int i, InterfaceC0659nx interfaceC0659nx, int i2) {
        super(2, interfaceC0659nx);
        this.f7603a = i2;
        this.f7606d = s30Var;
        this.f7607e = i;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f7603a;
        int i2 = this.f7607e;
        s30 s30Var = this.f7606d;
        switch (i) {
            case 0:
                m30 m30Var = new m30(s30Var, i2, interfaceC0659nx, 0);
                m30Var.f7605c = ((Boolean) obj).booleanValue();
                return m30Var;
            default:
                m30 m30Var2 = new m30(s30Var, i2, interfaceC0659nx, 1);
                m30Var2.f7605c = ((Boolean) obj).booleanValue();
                return m30Var2;
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f7603a;
        fu2 fu2Var = fu2.f4218a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        InterfaceC0659nx interfaceC0659nx = (InterfaceC0659nx) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((m30) create(bool, interfaceC0659nx)).invokeSuspend(fu2Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        oj2 g42Var;
        boolean z;
        boolean z2;
        Object obj2;
        int iHashCode;
        int i = this.f7603a;
        int iIntValue = this.f7607e;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        s30 s30Var = this.f7606d;
        switch (i) {
            case 0:
                boolean z3 = this.f7604b;
                try {
                    if (z3 == 0) {
                        iw2.m4236H(obj);
                        boolean z4 = this.f7605c;
                        this.f7605c = z4;
                        this.f7604b = 1;
                        obj = s30.m7165e(s30Var, z4, this);
                        z3 = z4;
                        if (obj == enumC0475iy) {
                            return enumC0475iy;
                        }
                    } else {
                        if (z3 != 1) {
                            if (z3 != 2) {
                                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            boolean z5 = this.f7605c;
                            th = (Throwable) this.f7608f;
                            iw2.m4236H(obj);
                            z3 = z5;
                            iIntValue = ((Number) obj).intValue();
                            th = th;
                            g42Var = new g42(iIntValue, th);
                            z = z3;
                            return new wv1(g42Var, Boolean.valueOf(z));
                        }
                        boolean z6 = this.f7605c;
                        iw2.m4236H(obj);
                        z3 = z6;
                    }
                    g42Var = (oj2) obj;
                    z = z3;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        kh2 kh2VarM7166f = s30Var.m7166f();
                        this.f7608f = th;
                        this.f7605c = z3;
                        this.f7604b = 2;
                        Integer numM4783a = kh2VarM7166f.m4783a();
                        if (numM4783a != enumC0475iy) {
                            obj = numM4783a;
                            th = th;
                            z3 = z3;
                        }
                        return enumC0475iy;
                    }
                }
                return new wv1(g42Var, Boolean.valueOf(z));
            default:
                int i2 = this.f7604b;
                if (i2 == 0) {
                    iw2.m4236H(obj);
                    z2 = this.f7605c;
                    this.f7605c = z2;
                    this.f7604b = 1;
                    obj = s30Var.m7168h(this);
                    if (obj != enumC0475iy) {
                    }
                    return enumC0475iy;
                }
                if (i2 == 1) {
                    z2 = this.f7605c;
                    iw2.m4236H(obj);
                } else {
                    if (i2 != 2) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.f7608f;
                    iw2.m4236H(obj);
                }
                iIntValue = ((Number) obj).intValue();
                obj = obj2;
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new a20(iHashCode, obj, iIntValue);
                if (z2) {
                    kh2 kh2VarM7166f2 = s30Var.m7166f();
                    this.f7608f = obj;
                    this.f7604b = 2;
                    Integer numM4783a2 = kh2VarM7166f2.m4783a();
                    if (numM4783a2 != enumC0475iy) {
                        Object obj3 = obj;
                        obj = numM4783a2;
                        obj2 = obj3;
                        iIntValue = ((Number) obj).intValue();
                        obj = obj2;
                    }
                    return enumC0475iy;
                }
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new a20(iHashCode, obj, iIntValue);
        }
    }
}
