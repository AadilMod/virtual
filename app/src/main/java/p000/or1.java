package p000;

/* JADX INFO: loaded from: classes.dex */
public final class or1 extends kw0 {
    private static final or1 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private er2 readTime_;

    static {
        or1 or1Var = new or1();
        DEFAULT_INSTANCE = or1Var;
        kw0.m4883q(or1.class, or1Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m6291t(or1 or1Var, String str) {
        or1Var.getClass();
        or1Var.name_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m6292u(or1 or1Var, er2 er2Var) {
        or1Var.getClass();
        or1Var.readTime_ = er2Var;
        or1Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static or1 m6293v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static nr1 m6294y() {
        return (nr1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "readTime_"});
        }
        if (iM5079t == 3) {
            return new or1();
        }
        if (iM5079t == 4) {
            return new nr1(DEFAULT_INSTANCE);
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
        synchronized (or1.class) {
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
    public final String m6295w() {
        return this.name_;
    }

    /* JADX INFO: renamed from: x */
    public final er2 m6296x() {
        er2 er2Var = this.readTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }
}
