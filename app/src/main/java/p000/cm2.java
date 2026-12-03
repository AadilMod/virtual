package p000;

/* JADX INFO: loaded from: classes.dex */
public final class cm2 extends kw0 {
    private static final cm2 DEFAULT_INSTANCE;
    public static final int DIRECTION_FIELD_NUMBER = 2;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private int bitField0_;
    private int direction_;
    private xl2 field_;

    static {
        cm2 cm2Var = new cm2();
        DEFAULT_INSTANCE = cm2Var;
        kw0.m4883q(cm2.class, cm2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m1451t(cm2 cm2Var, xl2 xl2Var) {
        cm2Var.getClass();
        cm2Var.field_ = xl2Var;
        cm2Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static void m1452u(cm2 cm2Var, sl2 sl2Var) {
        cm2Var.getClass();
        cm2Var.direction_ = sl2Var.mo928a();
    }

    /* JADX INFO: renamed from: x */
    public static bm2 m1453x() {
        return (bm2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
        }
        if (iM5079t == 3) {
            return new cm2();
        }
        if (iM5079t == 4) {
            return new bm2(DEFAULT_INSTANCE);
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
        synchronized (cm2.class) {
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

    /* JADX INFO: renamed from: v */
    public final sl2 m1454v() {
        sl2 sl2Var;
        int i = this.direction_;
        if (i == 0) {
            sl2Var = sl2.DIRECTION_UNSPECIFIED;
        } else if (i != 1) {
            sl2Var = i != 2 ? null : sl2.DESCENDING;
        } else {
            sl2Var = sl2.ASCENDING;
        }
        return sl2Var == null ? sl2.UNRECOGNIZED : sl2Var;
    }

    /* JADX INFO: renamed from: w */
    public final xl2 m1455w() {
        xl2 xl2Var = this.field_;
        return xl2Var == null ? xl2.m8612u() : xl2Var;
    }
}
