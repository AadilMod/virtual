package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: wv */
/* JADX INFO: loaded from: classes.dex */
public final class C1000wv {

    /* JADX INFO: renamed from: e */
    public static final C1000wv f14100e;

    /* JADX INFO: renamed from: a */
    public final boolean f14101a;

    /* JADX INFO: renamed from: b */
    public final String[] f14102b;

    /* JADX INFO: renamed from: c */
    public final String[] f14103c;

    /* JADX INFO: renamed from: d */
    public final boolean f14104d;

    static {
        EnumC0283dp[] enumC0283dpArr = {EnumC0283dp.TLS_AES_128_GCM_SHA256, EnumC0283dp.TLS_AES_256_GCM_SHA384, EnumC0283dp.TLS_CHACHA20_POLY1305_SHA256, EnumC0283dp.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC0283dp.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC0283dp.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, EnumC0283dp.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, EnumC0283dp.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, EnumC0283dp.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, EnumC0283dp.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, EnumC0283dp.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, EnumC0283dp.TLS_RSA_WITH_AES_128_GCM_SHA256, EnumC0283dp.TLS_RSA_WITH_AES_256_GCM_SHA384, EnumC0283dp.TLS_RSA_WITH_AES_128_CBC_SHA, EnumC0283dp.TLS_RSA_WITH_AES_256_CBC_SHA, EnumC0283dp.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        C0963vv c0963vv = new C0963vv(true);
        c0963vv.m8046b(enumC0283dpArr);
        jr2 jr2Var = jr2.TLS_1_3;
        jr2 jr2Var2 = jr2.TLS_1_2;
        c0963vv.m8048d(jr2Var, jr2Var2);
        c0963vv.m8047c();
        C1000wv c1000wv = new C1000wv(c0963vv);
        f14100e = c1000wv;
        C0963vv c0963vv2 = new C0963vv(c1000wv);
        c0963vv2.m8048d(jr2Var, jr2Var2, jr2.TLS_1_1, jr2.TLS_1_0);
        c0963vv2.m8047c();
        c0963vv2.m8045a();
        new C0963vv(false).m8045a();
    }

    public C1000wv(C0963vv c0963vv) {
        this.f14101a = c0963vv.f13553a;
        this.f14102b = (String[]) c0963vv.f13555c;
        this.f14103c = (String[]) c0963vv.f13556d;
        this.f14104d = c0963vv.f13554b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1000wv)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C1000wv c1000wv = (C1000wv) obj;
        boolean z = c1000wv.f14101a;
        boolean z2 = this.f14101a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.f14102b, c1000wv.f14102b) && Arrays.equals(this.f14103c, c1000wv.f14103c) && this.f14104d == c1000wv.f14104d;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f14101a) {
            return ((((527 + Arrays.hashCode(this.f14102b)) * 31) + Arrays.hashCode(this.f14103c)) * 31) + (!this.f14104d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listUnmodifiableList;
        jr2 jr2Var;
        if (!this.f14101a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f14102b;
        if (strArr == null) {
            listUnmodifiableList = null;
        } else {
            EnumC0283dp[] enumC0283dpArr = new EnumC0283dp[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                enumC0283dpArr[i] = str.startsWith("SSL_") ? EnumC0283dp.valueOf("TLS_".concat(str.substring(4))) : EnumC0283dp.valueOf(str);
            }
            String[] strArr2 = kw2.f6984a;
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) enumC0283dpArr.clone()));
        }
        StringBuilder sbM5073n = li2.m5073n("ConnectionSpec(cipherSuites=", listUnmodifiableList == null ? "[use default]" : listUnmodifiableList.toString(), ", tlsVersions=");
        String[] strArr3 = this.f14103c;
        jr2[] jr2VarArr = new jr2[strArr3.length];
        for (int i2 = 0; i2 < strArr3.length; i2++) {
            String str2 = strArr3[i2];
            if ("TLSv1.3".equals(str2)) {
                jr2Var = jr2.TLS_1_3;
            } else if ("TLSv1.2".equals(str2)) {
                jr2Var = jr2.TLS_1_2;
            } else if ("TLSv1.1".equals(str2)) {
                jr2Var = jr2.TLS_1_1;
            } else if ("TLSv1".equals(str2)) {
                jr2Var = jr2.TLS_1_0;
            } else {
                if (!"SSLv3".equals(str2)) {
                    pt1.m6581o(li2.m5067h("Unexpected TLS version: ", str2));
                    return null;
                }
                jr2Var = jr2.SSL_3_0;
            }
            jr2VarArr[i2] = jr2Var;
        }
        String[] strArr4 = kw2.f6984a;
        sbM5073n.append(Collections.unmodifiableList(Arrays.asList((Object[]) jr2VarArr.clone())));
        sbM5073n.append(", supportsTlsExtensions=");
        sbM5073n.append(this.f14104d);
        sbM5073n.append(")");
        return sbM5073n.toString();
    }
}
