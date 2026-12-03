package p000;

/* JADX INFO: loaded from: classes.dex */
public enum l83 implements rd3 {
    KEM_UNKNOWN(0),
    DHKEM_X25519_HKDF_SHA256(1),
    DHKEM_P256_HKDF_SHA256(2),
    DHKEM_P384_HKDF_SHA384(3),
    DHKEM_P521_HKDF_SHA512(4),
    X_WING(5),
    ML_KEM768(6),
    ML_KEM1024(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f7142a;

    l83(int i) {
        this.f7142a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f7142a);
    }
}
