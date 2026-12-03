package p000;

/* JADX INFO: loaded from: classes.dex */
public interface rz2 {
    /* JADX INFO: renamed from: a */
    default oz2 mo1891a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    /* JADX INFO: renamed from: b */
    default oz2 mo2253b(Class cls, jp1 jp1Var) {
        return mo1891a(cls);
    }

    /* JADX INFO: renamed from: e */
    default oz2 mo2255e(C0845sp c0845sp, jp1 jp1Var) {
        return mo2253b(dy0.m2458i(c0845sp), jp1Var);
    }
}
