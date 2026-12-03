package p000;

/* JADX INFO: loaded from: classes.dex */
public enum fp2 implements v61 {
    NO_CHANGE(0),
    ADD(1),
    REMOVE(2),
    CURRENT(3),
    RESET(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f4095a;

    fp2(int i) {
        this.f4095a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f4095a;
        }
        z61.m9079c();
        throw null;
    }
}
