package p000;

/* JADX INFO: loaded from: classes.dex */
public enum ur3 implements rd3 {
    UNKNOWN_FORMAT(0),
    UNCOMPRESSED(1),
    COMPRESSED(2),
    DO_NOT_USE_CRUNCHY_UNCOMPRESSED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f12971a;

    ur3(int i) {
        this.f12971a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f12971a);
    }
}
