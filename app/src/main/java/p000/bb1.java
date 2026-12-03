package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bb1 extends kw0 {
    private static final bb1 DEFAULT_INSTANCE;
    public static final int LATITUDE_FIELD_NUMBER = 1;
    public static final int LONGITUDE_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private double latitude_;
    private double longitude_;

    static {
        bb1 bb1Var = new bb1();
        DEFAULT_INSTANCE = bb1Var;
        kw0.m4883q(bb1.class, bb1Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m1004t(bb1 bb1Var, double d) {
        bb1Var.latitude_ = d;
    }

    /* JADX INFO: renamed from: u */
    public static void m1005u(bb1 bb1Var, double d) {
        bb1Var.longitude_ = d;
    }

    /* JADX INFO: renamed from: v */
    public static bb1 m1006v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static ab1 m1007y() {
        return (ab1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"latitude_", "longitude_"});
        }
        if (iM5079t == 3) {
            return new bb1();
        }
        if (iM5079t == 4) {
            return new ab1(DEFAULT_INSTANCE);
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
        synchronized (bb1.class) {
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

    /* JADX INFO: renamed from: w */
    public final double m1008w() {
        return this.latitude_;
    }

    /* JADX INFO: renamed from: x */
    public final double m1009x() {
        return this.longitude_;
    }
}
