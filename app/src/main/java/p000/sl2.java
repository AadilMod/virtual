package p000;

/* JADX INFO: loaded from: classes.dex */
public enum sl2 implements v61 {
    DIRECTION_UNSPECIFIED(0),
    ASCENDING(1),
    DESCENDING(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f12050a;

    sl2(int i) {
        this.f12050a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f12050a;
        }
        z61.m9079c();
        throw null;
    }
}
