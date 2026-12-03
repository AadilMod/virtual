package p000;

/* JADX INFO: renamed from: ia */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0453ia implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5442a;

    public /* synthetic */ C0453ia(int i) {
        this.f5442a = i;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        C1034xs c1034xs;
        Object obj3;
        int i = -1;
        switch (this.f5442a) {
            case 0:
                int iOrdinal = ox2.m6364a((gx2) obj, (gx2) obj2).ordinal();
                if (iOrdinal != 0) {
                    i = iOrdinal != 2 ? 0 : 1;
                }
                return Integer.valueOf(i);
            case 1:
                int iOrdinal2 = ox2.m6364a((gx2) obj, (gx2) obj2).ordinal();
                if (iOrdinal2 == 0) {
                    i = 1;
                } else if (iOrdinal2 != 2) {
                    i = 0;
                }
                return Integer.valueOf(i);
            case 2:
                String str = (String) obj;
                InterfaceC1039xx interfaceC1039xx = (InterfaceC1039xx) obj2;
                str.getClass();
                interfaceC1039xx.getClass();
                if (str.length() == 0) {
                    return interfaceC1039xx.toString();
                }
                return str + ", " + interfaceC1039xx;
            case 3:
                InterfaceC1113zx interfaceC1113zx = (InterfaceC1113zx) obj;
                InterfaceC1039xx interfaceC1039xx2 = (InterfaceC1039xx) obj2;
                interfaceC1113zx.getClass();
                interfaceC1039xx2.getClass();
                InterfaceC1113zx interfaceC1113zxMinusKey = interfaceC1113zx.minusKey(interfaceC1039xx2.getKey());
                ef0 ef0Var = ef0.f3479a;
                if (interfaceC1113zxMinusKey == ef0Var) {
                    return interfaceC1039xx2;
                }
                vg3 vg3Var = vg3.f13363b;
                AbstractC0256cy abstractC0256cy = (AbstractC0256cy) interfaceC1113zxMinusKey.get(vg3Var);
                if (abstractC0256cy == null) {
                    c1034xs = new C1034xs(interfaceC1039xx2, interfaceC1113zxMinusKey);
                } else {
                    InterfaceC1113zx interfaceC1113zxMinusKey2 = interfaceC1113zxMinusKey.minusKey(vg3Var);
                    if (interfaceC1113zxMinusKey2 == ef0Var) {
                        return new C1034xs(abstractC0256cy, interfaceC1039xx2);
                    }
                    c1034xs = new C1034xs(abstractC0256cy, new C1034xs(interfaceC1039xx2, interfaceC1113zxMinusKey2));
                }
                return c1034xs;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                obj3 = bool;
                break;
            case 5:
                return ((InterfaceC1113zx) obj).plus((InterfaceC1039xx) obj2);
            case 6:
                return ((InterfaceC1113zx) obj).plus((InterfaceC1039xx) obj2);
            case 7:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 8:
                return obj;
            case 9:
                if (obj == null) {
                    return null;
                }
                qm0.m6792b();
                return null;
            default:
                obj3 = (nq2) obj;
                break;
        }
        return obj3;
    }
}
