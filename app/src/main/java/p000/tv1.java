package p000;

/* JADX INFO: loaded from: classes.dex */
public final class tv1 implements InterfaceC0808rp {

    /* JADX INFO: renamed from: a */
    public final Class f12539a;

    public tv1(Class cls) {
        cls.getClass();
        this.f12539a = cls;
    }

    @Override // p000.InterfaceC0808rp
    /* JADX INFO: renamed from: a */
    public final Class mo7072a() {
        return this.f12539a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tv1) {
            return mb1.m5298b(this.f12539a, ((tv1) obj).f12539a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12539a.hashCode();
    }

    public final String toString() {
        return this.f12539a.toString() + " (Kotlin reflection is not available)";
    }
}
