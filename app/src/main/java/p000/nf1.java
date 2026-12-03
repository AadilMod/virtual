package p000;

/* JADX INFO: loaded from: classes.dex */
public enum nf1 implements m02 {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);


    /* JADX INFO: renamed from: a */
    public final int f8442a;

    nf1(int i) {
        this.f8442a = i;
    }

    @Override // p000.m02
    /* JADX INFO: renamed from: a */
    public final int mo5206a() {
        return this.f8442a;
    }
}
