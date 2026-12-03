package p000;

import java.io.Serializable;

/* JADX INFO: renamed from: xs */
/* JADX INFO: loaded from: classes.dex */
public final class C1034xs implements InterfaceC1113zx, Serializable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1113zx f14579a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1039xx f14580b;

    public C1034xs(InterfaceC1039xx interfaceC1039xx, InterfaceC1113zx interfaceC1113zx) {
        interfaceC1113zx.getClass();
        interfaceC1039xx.getClass();
        this.f14579a = interfaceC1113zx;
        this.f14580b = interfaceC1039xx;
    }

    public final boolean equals(Object obj) {
        boolean zM5298b;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1034xs) {
            C1034xs c1034xs = (C1034xs) obj;
            int i = 2;
            C1034xs c1034xs2 = c1034xs;
            int i2 = 2;
            while (true) {
                InterfaceC1113zx interfaceC1113zx = c1034xs2.f14579a;
                c1034xs2 = interfaceC1113zx instanceof C1034xs ? (C1034xs) interfaceC1113zx : null;
                if (c1034xs2 == null) {
                    break;
                }
                i2++;
            }
            C1034xs c1034xs3 = this;
            while (true) {
                InterfaceC1113zx interfaceC1113zx2 = c1034xs3.f14579a;
                c1034xs3 = interfaceC1113zx2 instanceof C1034xs ? (C1034xs) interfaceC1113zx2 : null;
                if (c1034xs3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    InterfaceC1039xx interfaceC1039xx = this.f14580b;
                    if (!mb1.m5298b(c1034xs.get(interfaceC1039xx.getKey()), interfaceC1039xx)) {
                        zM5298b = false;
                        break;
                    }
                    InterfaceC1113zx interfaceC1113zx3 = this.f14579a;
                    if (!(interfaceC1113zx3 instanceof C1034xs)) {
                        interfaceC1113zx3.getClass();
                        InterfaceC1039xx interfaceC1039xx2 = (InterfaceC1039xx) interfaceC1113zx3;
                        zM5298b = mb1.m5298b(c1034xs.get(interfaceC1039xx2.getKey()), interfaceC1039xx2);
                        break;
                    }
                    this = (C1034xs) interfaceC1113zx3;
                }
                if (zM5298b) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC1113zx
    public final Object fold(Object obj, ju0 ju0Var) {
        return ju0Var.invoke(this.f14579a.fold(obj, ju0Var), this.f14580b);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1039xx get(InterfaceC1076yx interfaceC1076yx) {
        interfaceC1076yx.getClass();
        while (true) {
            InterfaceC1039xx interfaceC1039xx = this.f14580b.get(interfaceC1076yx);
            if (interfaceC1039xx != null) {
                return interfaceC1039xx;
            }
            InterfaceC1113zx interfaceC1113zx = this.f14579a;
            if (!(interfaceC1113zx instanceof C1034xs)) {
                return interfaceC1113zx.get(interfaceC1076yx);
            }
            this = (C1034xs) interfaceC1113zx;
        }
    }

    public final int hashCode() {
        return this.f14580b.hashCode() + this.f14579a.hashCode();
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx minusKey(InterfaceC1076yx interfaceC1076yx) {
        interfaceC1076yx.getClass();
        InterfaceC1039xx interfaceC1039xx = this.f14580b;
        InterfaceC1039xx interfaceC1039xx2 = interfaceC1039xx.get(interfaceC1076yx);
        InterfaceC1113zx interfaceC1113zx = this.f14579a;
        if (interfaceC1039xx2 != null) {
            return interfaceC1113zx;
        }
        InterfaceC1113zx interfaceC1113zxMinusKey = interfaceC1113zx.minusKey(interfaceC1076yx);
        if (interfaceC1113zxMinusKey == interfaceC1113zx) {
            return this;
        }
        return interfaceC1113zxMinusKey == ef0.f3479a ? interfaceC1039xx : new C1034xs(interfaceC1039xx, interfaceC1113zxMinusKey);
    }

    @Override // p000.InterfaceC1113zx
    public final InterfaceC1113zx plus(InterfaceC1113zx interfaceC1113zx) {
        interfaceC1113zx.getClass();
        return interfaceC1113zx == ef0.f3479a ? this : (InterfaceC1113zx) interfaceC1113zx.fold(this, new C0453ia(3));
    }

    public final String toString() {
        return "[" + ((String) fold("", new C0453ia(2))) + ']';
    }
}
