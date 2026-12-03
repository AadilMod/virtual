package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wo2 extends kw0 {
    private static final wo2 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int STRUCTURED_PIPELINE_FIELD_NUMBER = 1;
    private int pipelineTypeCase_ = 0;
    private Object pipelineType_;

    static {
        wo2 wo2Var = new wo2();
        DEFAULT_INSTANCE = wo2Var;
        kw0.m4883q(wo2.class, wo2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m8296t(wo2 wo2Var, ll2 ll2Var) {
        wo2Var.getClass();
        wo2Var.pipelineType_ = ll2Var;
        wo2Var.pipelineTypeCase_ = 1;
    }

    /* JADX INFO: renamed from: u */
    public static wo2 m8297u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static vo2 m8298x() {
        return (vo2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"pipelineType_", "pipelineTypeCase_", ll2.class});
        }
        if (iM5079t == 3) {
            return new wo2();
        }
        if (iM5079t == 4) {
            return new vo2(DEFAULT_INSTANCE);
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
        synchronized (wo2.class) {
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
    public final int m8299v() {
        int i = this.pipelineTypeCase_;
        if (i != 0) {
            return i != 1 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: w */
    public final ll2 m8300w() {
        return this.pipelineTypeCase_ == 1 ? (ll2) this.pipelineType_ : ll2.m5099u();
    }
}
