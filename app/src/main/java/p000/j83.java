package p000;

/* JADX INFO: loaded from: classes.dex */
public enum j83 implements rd3 {
    AEAD_UNKNOWN(0),
    AES_128_GCM(1),
    AES_256_GCM(2),
    CHACHA20_POLY1305(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f6073a;

    j83(int i) {
        this.f6073a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f6073a);
    }
}
