package p000;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public final class nn3 implements df3 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f8594e = new byte[0];

    /* JADX INFO: renamed from: a */
    public final PublicKey f8595a;

    /* JADX INFO: renamed from: b */
    public final String f8596b;

    /* JADX INFO: renamed from: c */
    public final int f8597c;

    /* JADX INFO: renamed from: d */
    public final byte[] f8598d;

    public /* synthetic */ nn3(PublicKey publicKey, String str, int i, byte[] bArr) {
        this.f8595a = publicKey;
        this.f8596b = str;
        this.f8597c = i;
        this.f8598d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static nn3 m5655a(fm3 fm3Var) {
        String str;
        if (!m5656b()) {
            xv2.m8669l("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
            return null;
        }
        Provider providerM8829H = ye3.m8829H();
        if (providerM8829H == null) {
            xv2.m8669l("Can't use X-Wing as Conscrypt is not available");
            return null;
        }
        dm3 dm3Var = fm3Var.f4057i;
        cm3 cm3Var = dm3Var.f3045a;
        am3 am3Var = dm3Var.f3047c;
        bm3 bm3Var = dm3Var.f3046b;
        if (cm3Var != cm3.f1760h) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(cm3Var)));
        }
        if (bm3Var != bm3.f1347d) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(bm3Var)));
        }
        if (am3Var == am3.f333d) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (am3Var == am3.f334e) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (am3Var != am3.f335f) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(am3Var)));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        return new nn3(KeyFactory.getInstance("XWING", providerM8829H).generatePublic(new ln3(fm3Var.f4058j.m7231b(), 1)), str, dn3.m2288a(cm3Var), fm3Var.f4059k.m7231b());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5656b() {
        Provider providerM8829H;
        if (!xk1.m8579O(1)) {
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        if ((i < 37 && (i < 31 || SdkExtensions.getExtensionVersion(31) < 22)) || (providerM8829H = ye3.m8829H()) == null) {
            return false;
        }
        try {
            KeyFactory.getInstance("XWING", providerM8829H);
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
