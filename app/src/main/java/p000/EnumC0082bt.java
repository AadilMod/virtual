package p000;

/* JADX INFO: renamed from: bt */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0082bt implements v61 {
    UNKNOWN_TRIGGER(0),
    APP_LAUNCH(1),
    ON_FOREGROUND(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f1432a;

    EnumC0082bt(int i) {
        this.f1432a = i;
    }

    @Override // p000.v61
    /* JADX INFO: renamed from: a */
    public final int mo928a() {
        if (this != UNRECOGNIZED) {
            return this.f1432a;
        }
        z61.m9079c();
        throw null;
    }
}
