package p000;

/* JADX INFO: loaded from: classes.dex */
public enum qb2 {
    NO_DOCUMENT(1),
    FOUND_DOCUMENT(2),
    UNKNOWN_DOCUMENT(3),
    INVALID_DOCUMENT(4);


    /* JADX INFO: renamed from: a */
    public final int f10836a;

    qb2(int i) {
        this.f10836a = i;
    }

    /* JADX INFO: renamed from: a */
    public static qb2 m6722a(kp1 kp1Var) {
        if (li2.m5061b(kp1Var.f6891b, 3)) {
            return NO_DOCUMENT;
        }
        if (kp1Var.m4851d()) {
            return FOUND_DOCUMENT;
        }
        if (li2.m5061b(kp1Var.f6891b, 4)) {
            return UNKNOWN_DOCUMENT;
        }
        iw2.m4271v(!kp1Var.m4852e(), "MutableDocument has an unknown type", new Object[0]);
        return INVALID_DOCUMENT;
    }
}
