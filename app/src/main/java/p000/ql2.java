package p000;

/* JADX INFO: loaded from: classes.dex */
public enum ql2 implements v61 {
    OPERATOR_UNSPECIFIED(0),
    AND(1),
    OR(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f11047a;

    ql2(int i) {
        this.f11047a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f11047a;
        }
        z61.m9079c();
        throw null;
    }
}
