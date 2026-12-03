package p000;

/* JADX INFO: loaded from: classes.dex */
public enum fm2 implements v61 {
    OPERATOR_UNSPECIFIED(0),
    IS_NAN(2),
    IS_NULL(3),
    IS_NOT_NAN(4),
    IS_NOT_NULL(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f4056a;

    fm2(int i) {
        this.f4056a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f4056a;
        }
        z61.m9079c();
        throw null;
    }
}
