package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class d92 extends c92 implements uu0 {

    /* JADX INFO: renamed from: a */
    public final int f2896a;

    public d92(InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.f2896a = 2;
    }

    @Override // p000.uu0
    public final int getArity() {
        return this.f2896a;
    }

    @Override // p000.AbstractC0422hg
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        y52.f14739a.getClass();
        return z52.m9076a(this);
    }
}
