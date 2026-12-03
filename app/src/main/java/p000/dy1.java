package p000;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class dy1 extends hy1 {

    /* JADX INFO: renamed from: e */
    public final s31 f3249e;

    /* JADX INFO: renamed from: f */
    public final s31 f3250f;

    /* JADX INFO: renamed from: g */
    public final s31 f3251g;

    /* JADX INFO: renamed from: h */
    public final s31 f3252h;

    /* JADX INFO: renamed from: i */
    public final int f3253i;

    public dy1(s31 s31Var, s31 s31Var2, s31 s31Var3, s31 s31Var4, Provider provider, int i) {
        super(provider);
        this.f3249e = s31Var;
        this.f3250f = s31Var2;
        this.f3251g = s31Var3;
        this.f3252h = s31Var4;
        this.f3253i = i;
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: c */
    public final void mo2476c(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.f3249e.m7182I(sSLSocket, Boolean.TRUE);
            this.f3250f.m7182I(sSLSocket, str);
        }
        Class<?> cls = sSLSocket.getClass();
        s31 s31Var = this.f3252h;
        if (s31Var.m7175A(cls) != null) {
            s31Var.m7183J(sSLSocket, hy1.m3912b(list));
        }
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: d */
    public final String mo2477d(SSLSocket sSLSocket) {
        byte[] bArr;
        Class<?> cls = sSLSocket.getClass();
        s31 s31Var = this.f3251g;
        if (s31Var.m7175A(cls) == null || (bArr = (byte[]) s31Var.m7183J(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, kw2.f6985b);
    }

    @Override // p000.hy1
    /* JADX INFO: renamed from: e */
    public final int mo2478e() {
        return this.f3253i;
    }
}
