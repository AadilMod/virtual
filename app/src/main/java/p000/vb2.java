package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vb2 extends AbstractC0704ox implements to0 {

    /* JADX INFO: renamed from: a */
    public final to0 f13267a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1113zx f13268b;

    /* JADX INFO: renamed from: c */
    public final int f13269c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1113zx f13270d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0659nx f13271e;

    public vb2(to0 to0Var, InterfaceC1113zx interfaceC1113zx) {
        super(C0887tt.f12521c, ef0.f3479a);
        this.f13267a = to0Var;
        this.f13268b = interfaceC1113zx;
        this.f13269c = ((Number) interfaceC1113zx.fold(0, new C0453ia(7))).intValue();
    }

    @Override // p000.to0
    /* JADX INFO: renamed from: b */
    public final Object mo592b(Object obj, InterfaceC0659nx interfaceC0659nx) {
        try {
            Object objM7968d = m7968d(interfaceC0659nx, obj);
            return objM7968d == EnumC0475iy.f5865a ? objM7968d : fu2.f4218a;
        } catch (Throwable th) {
            this.f13270d = new jc0(interfaceC0659nx.getContext(), th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m7968d(InterfaceC0659nx interfaceC0659nx, Object obj) {
        InterfaceC1113zx context = interfaceC0659nx.getContext();
        ay0.m754l(context);
        InterfaceC1113zx interfaceC1113zx = this.f13270d;
        if (interfaceC1113zx != context) {
            if (interfaceC1113zx instanceof jc0) {
                throw new IllegalStateException(bl2.m1098w("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((jc0) interfaceC1113zx).f6120b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new yb2(this, 0))).intValue() != this.f13269c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f13268b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f13270d = context;
        }
        this.f13271e = interfaceC0659nx;
        lu0 lu0Var = xb2.f14318a;
        to0 to0Var = this.f13267a;
        to0Var.getClass();
        Object objMo2179a = lu0Var.mo2179a(to0Var, obj, this);
        if (!mb1.m5298b(objMo2179a, EnumC0475iy.f5865a)) {
            this.f13271e = null;
        }
        return objMo2179a;
    }

    @Override // p000.AbstractC0422hg, p000.InterfaceC0512jy
    public final InterfaceC0512jy getCallerFrame() {
        InterfaceC0659nx interfaceC0659nx = this.f13271e;
        if (interfaceC0659nx instanceof InterfaceC0512jy) {
            return (InterfaceC0512jy) interfaceC0659nx;
        }
        return null;
    }

    @Override // p000.AbstractC0704ox, p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        InterfaceC1113zx interfaceC1113zx = this.f13270d;
        return interfaceC1113zx == null ? ef0.f3479a : interfaceC1113zx;
    }

    @Override // p000.AbstractC0422hg
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        Throwable thM3010a = f92.m3010a(obj);
        if (thM3010a != null) {
            this.f13270d = new jc0(getContext(), thM3010a);
        }
        InterfaceC0659nx interfaceC0659nx = this.f13271e;
        if (interfaceC0659nx != null) {
            interfaceC0659nx.resumeWith(obj);
        }
        return EnumC0475iy.f5865a;
    }
}
