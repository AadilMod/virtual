package p000;

/* JADX INFO: loaded from: classes.dex */
public enum zj0 implements v61 {
    UNSPECIFIED_FETCH_ERROR(0),
    SERVER_ERROR(1),
    CLIENT_ERROR(2),
    NETWORK_ERROR(3);


    /* JADX INFO: renamed from: a */
    public final int f15566a;

    zj0(int i) {
        this.f15566a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        return this.f15566a;
    }
}
