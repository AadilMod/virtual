package p000;

/* JADX INFO: loaded from: classes.dex */
public final class dn1 extends cn1 {

    /* JADX INFO: renamed from: e */
    public final en1 f3062e;

    public dn1(String str, boolean z, en1 en1Var) {
        super(en1Var, str, z);
        wx0.m8386j(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.f3062e = en1Var;
    }

    @Override // p000.cn1
    /* JADX INFO: renamed from: a */
    public final Object mo298a(byte[] bArr) {
        return this.f3062e.mo2259l(bArr);
    }

    @Override // p000.cn1
    /* JADX INFO: renamed from: b */
    public final byte[] mo299b(Object obj) {
        byte[] bArrMo2254d = this.f3062e.mo2254d(obj);
        wx0.m8388l(bArrMo2254d, "null marshaller.toAsciiString()");
        return bArrMo2254d;
    }
}
