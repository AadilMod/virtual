package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yo2 extends kw0 {
    private static final yo2 DEFAULT_INSTANCE;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private String parent_ = "";

    static {
        yo2 yo2Var = new yo2();
        DEFAULT_INSTANCE = yo2Var;
        kw0.m4883q(yo2.class, yo2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m8901t(yo2 yo2Var, hm2 hm2Var) {
        yo2Var.getClass();
        yo2Var.queryType_ = hm2Var;
        yo2Var.queryTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: u */
    public static void m8902u(yo2 yo2Var, String str) {
        yo2Var.getClass();
        yo2Var.parent_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static yo2 m8903v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static xo2 m8904y() {
        return (xo2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"queryType_", "queryTypeCase_", "parent_", hm2.class});
        }
        if (iM5079t == 3) {
            return new yo2();
        }
        if (iM5079t == 4) {
            return new xo2(DEFAULT_INSTANCE);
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
        synchronized (yo2.class) {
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
    public final String m8905w() {
        return this.parent_;
    }

    /* JADX INFO: renamed from: x */
    public final hm2 m8906x() {
        return this.queryTypeCase_ == 2 ? (hm2) this.queryType_ : hm2.m3777z();
    }
}
