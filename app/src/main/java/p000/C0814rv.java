package p000;

/* JADX INFO: renamed from: rv */
/* JADX INFO: loaded from: classes.dex */
public final class C0814rv extends C0914uj {

    /* JADX INFO: renamed from: v */
    public final EnumC0839sj f11684v;

    public C0814rv(int i, EnumC0839sj enumC0839sj) {
        super(i);
        this.f11684v = enumC0839sj;
        if (enumC0839sj != EnumC0839sj.f11980a) {
            if (i >= 1) {
                return;
            }
            C0933v1.m7864k(li2.m5066g("Buffered channel capacity must be at least 1, but ", i, " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + y52.m8739a(C0914uj.class).m7339b() + " instead").toString());
    }

    /* JADX INFO: renamed from: K */
    public final Object m7093K(Object obj, boolean z) throws ea0 {
        if (this.f11684v != EnumC0839sj.f11982c) {
            return m7739G(obj);
        }
        Object objMo5857d = super.mo5857d(obj);
        return (!(objMo5857d instanceof C0806rn) || (objMo5857d instanceof C0769qn)) ? objMo5857d : fu2.f4218a;
    }

    @Override // p000.C0914uj, p000.oe2
    /* JADX INFO: renamed from: a */
    public final Object mo5856a(InterfaceC0659nx interfaceC0659nx, Object obj) throws Throwable {
        if (m7093K(obj, true) instanceof C0769qn) {
            throw m7755q();
        }
        return fu2.f4218a;
    }

    @Override // p000.C0914uj, p000.oe2
    /* JADX INFO: renamed from: d */
    public final Object mo5857d(Object obj) {
        return m7093K(obj, false);
    }

    @Override // p000.C0914uj
    /* JADX INFO: renamed from: w */
    public final boolean mo7094w() {
        return this.f11684v == EnumC0839sj.f11981b;
    }
}
