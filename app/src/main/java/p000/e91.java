package p000;

/* JADX INFO: loaded from: classes.dex */
public class e91 extends q91 {

    /* JADX INFO: renamed from: e */
    public final boolean f3393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e91() {
        super(true);
        boolean z = true;
        m6718z(null);
        InterfaceC0919uo interfaceC0919uoM6715v = m6715v();
        C0956vo c0956vo = interfaceC0919uoM6715v instanceof C0956vo ? (C0956vo) interfaceC0919uoM6715v : null;
        if (c0956vo == null) {
            z = false;
            break;
        }
        q91 q91VarM3292p = c0956vo.m3292p();
        while (!q91VarM3292p.mo2617s()) {
            InterfaceC0919uo interfaceC0919uoM6715v2 = q91VarM3292p.m6715v();
            C0956vo c0956vo2 = interfaceC0919uoM6715v2 instanceof C0956vo ? (C0956vo) interfaceC0919uoM6715v2 : null;
            if (c0956vo2 == null) {
                z = false;
                break;
            }
            q91VarM3292p = c0956vo2.m3292p();
        }
        this.f3393e = z;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: s */
    public final boolean mo2617s() {
        return this.f3393e;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: t */
    public final boolean mo2618t() {
        return true;
    }
}
