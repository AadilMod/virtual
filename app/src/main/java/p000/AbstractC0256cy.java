package p000;

/* JADX INFO: renamed from: cy */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0256cy extends AbstractC0894u implements InterfaceC1039xx {

    /* JADX INFO: renamed from: b */
    public static final C0050ay f2751b = new C0050ay(vg3.f13363b, new C0488ja(11));

    public AbstractC0256cy() {
        super(vg3.f13363b);
    }

    @Override // p000.AbstractC0894u, p000.InterfaceC1113zx
    public final InterfaceC1039xx get(InterfaceC1076yx interfaceC1076yx) {
        InterfaceC1039xx interfaceC1039xx;
        interfaceC1076yx.getClass();
        if (interfaceC1076yx instanceof C0050ay) {
            C0050ay c0050ay = (C0050ay) interfaceC1076yx;
            InterfaceC1076yx interfaceC1076yx2 = this.f12589a;
            if ((interfaceC1076yx2 == c0050ay || c0050ay.f1039b == interfaceC1076yx2) && (interfaceC1039xx = (InterfaceC1039xx) c0050ay.f1038a.invoke(this)) != null) {
                return interfaceC1039xx;
            }
        } else if (vg3.f13363b == interfaceC1076yx) {
            return this;
        }
        return null;
    }

    @Override // p000.AbstractC0894u, p000.InterfaceC1113zx
    public final InterfaceC1113zx minusKey(InterfaceC1076yx interfaceC1076yx) {
        interfaceC1076yx.getClass();
        if (interfaceC1076yx instanceof C0050ay) {
            C0050ay c0050ay = (C0050ay) interfaceC1076yx;
            InterfaceC1076yx interfaceC1076yx2 = this.f12589a;
            if ((interfaceC1076yx2 != c0050ay && c0050ay.f1039b != interfaceC1076yx2) || ((InterfaceC1039xx) c0050ay.f1038a.invoke(this)) == null) {
                return this;
            }
        } else if (vg3.f13363b != interfaceC1076yx) {
            return this;
        }
        return ef0.f3479a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + f40.m2937l(this);
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable);

    /* JADX INFO: renamed from: x */
    public boolean mo2058x(InterfaceC1113zx interfaceC1113zx) {
        return !(this instanceof zt2);
    }

    /* JADX INFO: renamed from: y */
    public AbstractC0256cy mo2059y(int i, String str) {
        ye3.m8834b(i);
        return new rc1(this, i, str);
    }
}
