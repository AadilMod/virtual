package p000;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class an1 extends cn1 {

    /* JADX INFO: renamed from: e */
    public final bn1 f355e;

    public an1(String str, bn1 bn1Var) {
        super(bn1Var, str, false);
        wx0.m8386j(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        wx0.m8388l(bn1Var, "marshaller");
        this.f355e = bn1Var;
    }

    @Override // p000.cn1
    /* JADX INFO: renamed from: a */
    public final Object mo298a(byte[] bArr) {
        return this.f355e.mo1117y(new String(bArr, StandardCharsets.US_ASCII));
    }

    @Override // p000.cn1
    /* JADX INFO: renamed from: b */
    public final byte[] mo299b(Object obj) {
        String strMo1116d = this.f355e.mo1116d(obj);
        wx0.m8388l(strMo1116d, "null marshaller.toAsciiString()");
        return strMo1116d.getBytes(StandardCharsets.US_ASCII);
    }
}
