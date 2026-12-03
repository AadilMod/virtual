package p000;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public abstract class dn3 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f3066a = m2290c(1, 0);

    /* JADX INFO: renamed from: b */
    public static final byte[] f3067b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f3068c;

    /* JADX INFO: renamed from: d */
    public static final byte[] f3069d;

    /* JADX INFO: renamed from: e */
    public static final byte[] f3070e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f3071f;

    /* JADX INFO: renamed from: g */
    public static final byte[] f3072g;

    /* JADX INFO: renamed from: h */
    public static final byte[] f3073h;

    /* JADX INFO: renamed from: i */
    public static final byte[] f3074i;

    /* JADX INFO: renamed from: j */
    public static final byte[] f3075j;

    /* JADX INFO: renamed from: k */
    public static final byte[] f3076k;

    /* JADX INFO: renamed from: l */
    public static final byte[] f3077l;

    /* JADX INFO: renamed from: m */
    public static final byte[] f3078m;

    /* JADX INFO: renamed from: n */
    public static final byte[] f3079n;

    /* JADX INFO: renamed from: o */
    public static final byte[] f3080o;

    static {
        m2290c(1, 2);
        f3067b = m2290c(2, 32);
        f3068c = m2290c(2, 16);
        f3069d = m2290c(2, 17);
        f3070e = m2290c(2, 18);
        m2290c(2, 25722);
        f3071f = m2290c(2, 1);
        f3072g = m2290c(2, 2);
        f3073h = m2290c(2, 3);
        f3074i = m2290c(2, 1);
        f3075j = m2290c(2, 2);
        f3076k = m2290c(2, 3);
        f3077l = new byte[0];
        Charset charset = jp3.f6313a;
        f3078m = "KEM".getBytes(charset);
        f3079n = "HPKE".getBytes(charset);
        f3080o = "HPKE-v1".getBytes(charset);
    }

    /* JADX INFO: renamed from: a */
    public static int m2288a(cm3 cm3Var) {
        if (cm3Var == cm3.f1759g) {
            return 32;
        }
        if (cm3Var == cm3.f1756d) {
            return 65;
        }
        if (cm3Var == cm3.f1757e) {
            return 97;
        }
        if (cm3Var == cm3.f1758f) {
            return 133;
        }
        if (cm3Var == cm3.f1760h) {
            return 1120;
        }
        pt1.m6581o("Unable to determine KEM-encoding length for ".concat(String.valueOf(cm3Var)));
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m2289b(cm3 cm3Var) throws GeneralSecurityException {
        if (cm3Var == cm3.f1759g || cm3Var == cm3.f1756d) {
            return 32;
        }
        if (cm3Var == cm3.f1757e) {
            return 48;
        }
        if (cm3Var == cm3.f1758f) {
            return 66;
        }
        if (cm3Var == cm3.f1760h) {
            return 32;
        }
        xv2.m8669l("Unrecognized HPKE KEM identifier");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m2290c(int i, int i2) {
        if (i2 < 0 || i2 >= (1 << (i * 8))) {
            pt1.m6581o("value too large");
            return null;
        }
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ((i2 >> (((i - i3) - 1) * 8)) & 255);
        }
        return bArr;
    }
}
