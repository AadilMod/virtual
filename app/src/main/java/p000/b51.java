package p000;

/* JADX INFO: loaded from: classes.dex */
public enum b51 implements v61 {
    ORDER_UNSPECIFIED(0),
    ASCENDING(1),
    DESCENDING(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f1153a;

    b51(int i) {
        this.f1153a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f1153a;
        }
        z61.m9079c();
        throw null;
    }
}
