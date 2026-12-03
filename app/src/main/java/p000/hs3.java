package p000;

/* JADX INFO: loaded from: classes.dex */
public enum hs3 implements rd3 {
    UNKNOWN_CURVE(0),
    NIST_P256(2),
    NIST_P384(3),
    NIST_P521(4),
    CURVE25519(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f5212a;

    hs3(int i) {
        this.f5212a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f5212a);
    }
}
