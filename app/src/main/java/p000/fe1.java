package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fe1 extends kw0 {
    private static final fe1 DEFAULT_INSTANCE;
    public static final int DOCUMENT_CHANGE_FIELD_NUMBER = 3;
    public static final int DOCUMENT_DELETE_FIELD_NUMBER = 4;
    public static final int DOCUMENT_REMOVE_FIELD_NUMBER = 6;
    public static final int FILTER_FIELD_NUMBER = 5;
    private static volatile bw1 PARSER = null;
    public static final int TARGET_CHANGE_FIELD_NUMBER = 2;
    private int responseTypeCase_ = 0;
    private Object responseType_;

    static {
        fe1 fe1Var = new fe1();
        DEFAULT_INSTANCE = fe1Var;
        kw0.m4883q(fe1.class, fe1Var);
    }

    /* JADX INFO: renamed from: t */
    public static fe1 m3045t() {
        return DEFAULT_INSTANCE;
    }

    @Override // p000.kw0
    /* JADX INFO: renamed from: h */
    public final Object mo5h(int i) {
        bw1 iw0Var;
        int iM5079t = li2.m5079t(i);
        if (iM5079t == 0) {
            return (byte) 1;
        }
        if (iM5079t == 2) {
            return new e42(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"responseType_", "responseTypeCase_", gp2.class, eb0.class, gb0.class, ei0.class, ob0.class});
        }
        if (iM5079t == 3) {
            return new fe1();
        }
        if (iM5079t == 4) {
            return new C0375g6(DEFAULT_INSTANCE);
        }
        if (iM5079t == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iM5079t != 6) {
            throw null;
        }
        bw1 bw1Var = PARSER;
        if (bw1Var != null) {
            return bw1Var;
        }
        synchronized (fe1.class) {
            try {
                iw0Var = PARSER;
                if (iw0Var == null) {
                    iw0Var = new iw0(DEFAULT_INSTANCE);
                    PARSER = iw0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iw0Var;
    }

    /* JADX INFO: renamed from: u */
    public final eb0 m3046u() {
        return this.responseTypeCase_ == 3 ? (eb0) this.responseType_ : eb0.m2636t();
    }

    /* JADX INFO: renamed from: v */
    public final gb0 m3047v() {
        return this.responseTypeCase_ == 4 ? (gb0) this.responseType_ : gb0.m3324t();
    }

    /* JADX INFO: renamed from: w */
    public final ob0 m3048w() {
        return this.responseTypeCase_ == 6 ? (ob0) this.responseType_ : ob0.m5831t();
    }

    /* JADX INFO: renamed from: x */
    public final ei0 m3049x() {
        return this.responseTypeCase_ == 5 ? (ei0) this.responseType_ : ei0.m2732u();
    }

    /* JADX INFO: renamed from: y */
    public final int m3050y() {
        int i = this.responseTypeCase_;
        if (i == 0) {
            return 6;
        }
        if (i == 2) {
            return 1;
        }
        int i2 = 3;
        if (i == 3) {
            return 2;
        }
        if (i != 4) {
            i2 = 5;
            if (i != 5) {
                return i != 6 ? 0 : 4;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: z */
    public final gp2 m3051z() {
        return this.responseTypeCase_ == 2 ? (gp2) this.responseType_ : gp2.m3452u();
    }
}
