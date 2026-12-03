package p000;

/* JADX INFO: loaded from: classes.dex */
public enum k83 implements rd3 {
    KDF_UNKNOWN(0),
    HKDF_SHA256(1),
    HKDF_SHA384(2),
    HKDF_SHA512(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f6685a;

    k83(int i) {
        this.f6685a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f6685a);
    }
}
