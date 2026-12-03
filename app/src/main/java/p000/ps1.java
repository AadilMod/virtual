package p000;

/* JADX INFO: loaded from: classes.dex */
public enum ps1 implements v61 {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f10491a;

    ps1(int i) {
        this.f10491a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f10491a;
        }
        z61.m9079c();
        throw null;
    }
}
