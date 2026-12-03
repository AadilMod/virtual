package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ci1 implements gm1 {

    /* JADX INFO: renamed from: a */
    public gm1[] f1707a;

    @Override // p000.gm1
    /* JADX INFO: renamed from: a */
    public final f42 mo1396a(Class cls) {
        for (gm1 gm1Var : this.f1707a) {
            if (gm1Var.mo1397b(cls)) {
                return gm1Var.mo1396a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // p000.gm1
    /* JADX INFO: renamed from: b */
    public final boolean mo1397b(Class cls) {
        for (gm1 gm1Var : this.f1707a) {
            if (gm1Var.mo1397b(cls)) {
                return true;
            }
        }
        return false;
    }
}
