package p000;

/* JADX INFO: loaded from: classes.dex */
public final class p83 extends qd3 {
    private static final p83 zza;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        p83 p83Var = new p83();
        zza = p83Var;
        qd3.m6731k(p83.class, p83Var);
    }

    /* JADX INFO: renamed from: A */
    public static void m6426A(p83 p83Var, k83 k83Var) {
        if (k83Var != k83.UNRECOGNIZED) {
            p83Var.zze = k83Var.f6685a;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m6427B(p83 p83Var, l83 l83Var) {
        if (l83Var != l83.UNRECOGNIZED) {
            p83Var.zzd = l83Var.f7142a;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: x */
    public static o83 m6428x() {
        return (o83) zza.m6739q();
    }

    /* JADX INFO: renamed from: y */
    public static p83 m6429y() {
        return zza;
    }

    /* JADX INFO: renamed from: z */
    public static void m6430z(p83 p83Var, j83 j83Var) {
        if (j83Var != j83.UNRECOGNIZED) {
            p83Var.zzf = j83Var.f6073a;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new p83();
        }
        if (i2 == 4) {
            return new o83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final j83 m6431u() {
        j83 j83Var;
        int i = this.zzf;
        if (i == 0) {
            j83Var = j83.AEAD_UNKNOWN;
        } else if (i == 1) {
            j83Var = j83.AES_128_GCM;
        } else if (i != 2) {
            j83Var = i != 3 ? null : j83.CHACHA20_POLY1305;
        } else {
            j83Var = j83.AES_256_GCM;
        }
        return j83Var == null ? j83.UNRECOGNIZED : j83Var;
    }

    /* JADX INFO: renamed from: v */
    public final k83 m6432v() {
        k83 k83Var;
        int i = this.zze;
        if (i == 0) {
            k83Var = k83.KDF_UNKNOWN;
        } else if (i == 1) {
            k83Var = k83.HKDF_SHA256;
        } else if (i != 2) {
            k83Var = i != 3 ? null : k83.HKDF_SHA512;
        } else {
            k83Var = k83.HKDF_SHA384;
        }
        return k83Var == null ? k83.UNRECOGNIZED : k83Var;
    }

    /* JADX INFO: renamed from: w */
    public final l83 m6433w() {
        l83 l83Var;
        switch (this.zzd) {
            case 0:
                l83Var = l83.KEM_UNKNOWN;
                break;
            case 1:
                l83Var = l83.DHKEM_X25519_HKDF_SHA256;
                break;
            case 2:
                l83Var = l83.DHKEM_P256_HKDF_SHA256;
                break;
            case 3:
                l83Var = l83.DHKEM_P384_HKDF_SHA384;
                break;
            case 4:
                l83Var = l83.DHKEM_P521_HKDF_SHA512;
                break;
            case 5:
                l83Var = l83.X_WING;
                break;
            case 6:
                l83Var = l83.ML_KEM768;
                break;
            case 7:
                l83Var = l83.ML_KEM1024;
                break;
            default:
                l83Var = null;
                break;
        }
        return l83Var == null ? l83.UNRECOGNIZED : l83Var;
    }
}
