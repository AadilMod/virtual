package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gm2 extends kw0 {
    private static final gm2 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private int op_;
    private int operandTypeCase_ = 0;
    private Object operandType_;

    static {
        gm2 gm2Var = new gm2();
        DEFAULT_INSTANCE = gm2Var;
        kw0.m4883q(gm2.class, gm2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m3425t(gm2 gm2Var, fm2 fm2Var) {
        gm2Var.getClass();
        gm2Var.op_ = fm2Var.mo928a();
    }

    /* JADX INFO: renamed from: u */
    public static void m3426u(gm2 gm2Var, xl2 xl2Var) {
        gm2Var.getClass();
        gm2Var.operandType_ = xl2Var;
        gm2Var.operandTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: v */
    public static gm2 m3427v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static em2 m3428y() {
        return (em2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", xl2.class});
        }
        if (iM5079t == 3) {
            return new gm2();
        }
        if (iM5079t == 4) {
            return new em2(DEFAULT_INSTANCE);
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
        synchronized (gm2.class) {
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
    public final xl2 m3429w() {
        return this.operandTypeCase_ == 2 ? (xl2) this.operandType_ : xl2.m8612u();
    }

    /* JADX INFO: renamed from: x */
    public final fm2 m3430x() {
        fm2 fm2Var;
        int i = this.op_;
        if (i == 0) {
            fm2Var = fm2.OPERATOR_UNSPECIFIED;
        } else if (i == 2) {
            fm2Var = fm2.IS_NAN;
        } else if (i == 3) {
            fm2Var = fm2.IS_NULL;
        } else if (i != 4) {
            fm2Var = i != 5 ? null : fm2.IS_NOT_NULL;
        } else {
            fm2Var = fm2.IS_NOT_NAN;
        }
        return fm2Var == null ? fm2.UNRECOGNIZED : fm2Var;
    }
}
