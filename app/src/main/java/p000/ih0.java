package p000;

/* JADX INFO: loaded from: classes.dex */
public enum ih0 implements v61 {
    UNKNOWN_EVENT_TYPE(0),
    IMPRESSION_EVENT_TYPE(1),
    CLICK_EVENT_TYPE(2);


    /* JADX INFO: renamed from: a */
    public final int f5560a;

    ih0(int i) {
        this.f5560a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        return this.f5560a;
    }
}
