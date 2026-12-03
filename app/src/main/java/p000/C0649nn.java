package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: nn */
/* JADX INFO: loaded from: classes.dex */
public final class C0649nn implements av0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1113zx f8544a;

    /* JADX INFO: renamed from: b */
    public final int f8545b;

    /* JADX INFO: renamed from: c */
    public final EnumC0839sj f8546c;

    /* JADX INFO: renamed from: d */
    public final so0 f8547d;

    public C0649nn(so0 so0Var, InterfaceC1113zx interfaceC1113zx, int i, EnumC0839sj enumC0839sj) {
        this.f8544a = interfaceC1113zx;
        this.f8545b = i;
        this.f8546c = enumC0839sj;
        this.f8547d = so0Var;
    }

    /* JADX INFO: renamed from: a */
    public final String m5650a() {
        ArrayList arrayList = new ArrayList(4);
        ef0 ef0Var = ef0.f3479a;
        InterfaceC1113zx interfaceC1113zx = this.f8544a;
        if (interfaceC1113zx != ef0Var) {
            arrayList.add("context=" + interfaceC1113zx);
        }
        int i = this.f8545b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        EnumC0839sj enumC0839sj = EnumC0839sj.f11980a;
        EnumC0839sj enumC0839sj2 = this.f8546c;
        if (enumC0839sj2 != enumC0839sj) {
            arrayList.add("onBufferOverflow=" + enumC0839sj2);
        }
        return getClass().getSimpleName() + '[' + AbstractC0617ms.m5431Q(arrayList, ", ", null, null, null, 62) + ']';
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // p000.av0
    /* JADX INFO: renamed from: g */
    public final so0 mo740g(InterfaceC1113zx interfaceC1113zx, int i, EnumC0839sj enumC0839sj) {
        InterfaceC1113zx interfaceC1113zx2 = this.f8544a;
        InterfaceC1113zx interfaceC1113zxPlus = interfaceC1113zx.plus(interfaceC1113zx2);
        EnumC0839sj enumC0839sj2 = EnumC0839sj.f11980a;
        EnumC0839sj enumC0839sj3 = this.f8546c;
        int i2 = this.f8545b;
        if (enumC0839sj == enumC0839sj2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC0839sj = enumC0839sj3;
        }
        return (mb1.m5298b(interfaceC1113zxPlus, interfaceC1113zx2) && i == i2 && enumC0839sj == enumC0839sj3) ? this : new C0649nn(this.f8547d, interfaceC1113zxPlus, i, enumC0839sj);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f A[RETURN] */
    @Override // p000.so0
    /* JADX INFO: renamed from: t */
    public final Object mo822t(to0 to0Var, AbstractC0704ox abstractC0704ox) {
        Object objM7887g;
        int i = this.f8545b;
        int i2 = 0;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        InterfaceC0659nx interfaceC0659nx = null;
        fu2 fu2Var = fu2.f4218a;
        if (i == -3) {
            InterfaceC1113zx context = abstractC0704ox.getContext();
            Boolean bool = Boolean.FALSE;
            C0453ia c0453ia = new C0453ia(4);
            InterfaceC1113zx interfaceC1113zx = this.f8544a;
            InterfaceC1113zx interfaceC1113zxPlus = !((Boolean) interfaceC1113zx.fold(bool, c0453ia)).booleanValue() ? context.plus(interfaceC1113zx) : by0.m1246k(context, interfaceC1113zx, false);
            if (mb1.m5298b(interfaceC1113zxPlus, context)) {
                Object objMo822t = this.f8547d.mo822t(to0Var, abstractC0704ox);
                if (objMo822t != enumC0475iy) {
                    objMo822t = fu2Var;
                }
                if (objMo822t == enumC0475iy) {
                    return objMo822t;
                }
            } else {
                vg3 vg3Var = vg3.f13363b;
                if (mb1.m5298b(interfaceC1113zxPlus.get(vg3Var), context.get(vg3Var))) {
                    InterfaceC1113zx context2 = abstractC0704ox.getContext();
                    if (!(to0Var instanceof pe2)) {
                        to0Var = new ap0(to0Var, context2);
                    }
                    Object objM5286D = mb1.m5286D(interfaceC1113zxPlus, to0Var, v41.m7898w(interfaceC1113zxPlus), new C0612mn(this, interfaceC0659nx, 1), abstractC0704ox);
                    if (objM5286D == enumC0475iy) {
                        return objM5286D;
                    }
                } else {
                    objM7887g = v41.m7887g(new C0575ln(to0Var, this, interfaceC0659nx, i2), abstractC0704ox);
                    if (objM7887g != enumC0475iy) {
                        objM7887g = fu2Var;
                    }
                    if (objM7887g == enumC0475iy) {
                        return objM7887g;
                    }
                }
            }
        } else {
            objM7887g = v41.m7887g(new C0575ln(to0Var, this, interfaceC0659nx, i2), abstractC0704ox);
            if (objM7887g != enumC0475iy) {
                objM7887g = fu2Var;
            }
            if (objM7887g == enumC0475iy) {
                return objM7887g;
            }
        }
        return fu2Var;
    }

    public final String toString() {
        return this.f8547d + " -> " + m5650a();
    }
}
