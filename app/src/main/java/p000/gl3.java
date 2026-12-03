package p000;

import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes.dex */
public abstract class gl3 implements ve3 {

    /* JADX INFO: renamed from: a */
    public static final Provider f4570a;

    /* JADX INFO: renamed from: b */
    public static final gj0 f4571b;

    static {
        Provider provider = null;
        try {
            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
        } catch (Throwable unused) {
        }
        f4570a = provider;
        f4571b = new gj0(10);
    }

    /* JADX INFO: renamed from: c */
    public static xk3 m3421c(ti3 ti3Var) {
        byte[] bArr = xk3.f14474c;
        if (xk3.m8609c(m3422d())) {
            return new xk3(((sa3) ti3Var.f12405j.f15249a).m7231b(), ti3Var.f12406k.m7231b());
        }
        C0933v1.m7860g("Cipher does not implement AES GCM SIV.");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Cipher m3422d() throws GeneralSecurityException {
        Cipher cipher = (Cipher) f4571b.get();
        if (cipher != null) {
            return cipher;
        }
        xv2.m8669l("AES GCM SIV cipher is not available or is invalid.");
        return null;
    }
}
