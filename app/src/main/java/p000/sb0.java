package p000;

/* JADX INFO: loaded from: classes.dex */
public enum sb0 implements v61 {
    SERVER_VALUE_UNSPECIFIED(0),
    REQUEST_TIME(1),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f11893a;

    sb0(int i) {
        this.f11893a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f11893a;
        }
        z61.m9079c();
        throw null;
    }
}
