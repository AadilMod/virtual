package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class cn2 extends AbstractC0704ox implements uu0 {
    private final int arity;

    public cn2(int i, InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.arity = i;
    }

    @Override // p000.uu0
    public int getArity() {
        return this.arity;
    }

    @Override // p000.AbstractC0422hg
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        y52.f14739a.getClass();
        return z52.m9076a(this);
    }
}
