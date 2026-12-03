package p000;

/* JADX INFO: loaded from: classes.dex */
public final class er2 extends kw0 {
    private static final er2 DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static {
        er2 er2Var = new er2();
        DEFAULT_INSTANCE = er2Var;
        kw0.m4883q(er2.class, er2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m2793t(er2 er2Var, long j) {
        er2Var.seconds_ = j;
    }

    /* JADX INFO: renamed from: u */
    public static void m2794u(er2 er2Var, int i) {
        er2Var.nanos_ = i;
    }

    /* JADX INFO: renamed from: v */
    public static er2 m2795v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static br2 m2796y() {
        return (br2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
        }
        if (iM5079t == 3) {
            return new er2();
        }
        if (iM5079t == 4) {
            return new br2(DEFAULT_INSTANCE);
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
        synchronized (er2.class) {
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
    public final int m2797w() {
        return this.nanos_;
    }

    /* JADX INFO: renamed from: x */
    public final long m2798x() {
        return this.seconds_;
    }
}
