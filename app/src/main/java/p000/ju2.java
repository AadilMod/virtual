package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ju2 extends kw0 {
    private static final ju2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private er2 version_;

    static {
        ju2 ju2Var = new ju2();
        DEFAULT_INSTANCE = ju2Var;
        kw0.m4883q(ju2.class, ju2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m4587t(ju2 ju2Var, String str) {
        ju2Var.getClass();
        ju2Var.name_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m4588u(ju2 ju2Var, er2 er2Var) {
        ju2Var.getClass();
        ju2Var.version_ = er2Var;
        ju2Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static ju2 m4589v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static iu2 m4590y() {
        return (iu2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "version_"});
        }
        if (iM5079t == 3) {
            return new ju2();
        }
        if (iM5079t == 4) {
            return new iu2(DEFAULT_INSTANCE);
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
        synchronized (ju2.class) {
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
    public final String m4591w() {
        return this.name_;
    }

    /* JADX INFO: renamed from: x */
    public final er2 m4592x() {
        er2 er2Var = this.version_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }
}
