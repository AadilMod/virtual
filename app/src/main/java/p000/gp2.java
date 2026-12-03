package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gp2 extends kw0 {
    public static final int CAUSE_FIELD_NUMBER = 3;
    private static final gp2 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 6;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_CHANGE_TYPE_FIELD_NUMBER = 1;
    public static final int TARGET_IDS_FIELD_NUMBER = 2;
    private int bitField0_;
    private bk2 cause_;
    private er2 readTime_;
    private int targetChangeType_;
    private int targetIdsMemoizedSerializedSize = -1;
    private w61 targetIds_ = o61.f8872e;
    private AbstractC0074bl resumeToken_ = AbstractC0074bl.f1327b;

    static {
        gp2 gp2Var = new gp2();
        DEFAULT_INSTANCE = gp2Var;
        kw0.m4883q(gp2.class, gp2Var);
    }

    /* JADX INFO: renamed from: u */
    public static gp2 m3452u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001\f\u0002'\u0003ဉ\u0000\u0004\n\u0006ဉ\u0001", new Object[]{"bitField0_", "targetChangeType_", "targetIds_", "cause_", "resumeToken_", "readTime_"});
        }
        if (iM5079t == 3) {
            return new gp2();
        }
        if (iM5079t == 4) {
            return new ep2(DEFAULT_INSTANCE);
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
        synchronized (gp2.class) {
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

    /* JADX INFO: renamed from: t */
    public final bk2 m3453t() {
        bk2 bk2Var = this.cause_;
        return bk2Var == null ? bk2.m1070u() : bk2Var;
    }

    /* JADX INFO: renamed from: v */
    public final er2 m3454v() {
        er2 er2Var = this.readTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC0074bl m3455w() {
        return this.resumeToken_;
    }

    /* JADX INFO: renamed from: x */
    public final fp2 m3456x() {
        fp2 fp2Var;
        int i = this.targetChangeType_;
        if (i == 0) {
            fp2Var = fp2.NO_CHANGE;
        } else if (i == 1) {
            fp2Var = fp2.ADD;
        } else if (i == 2) {
            fp2Var = fp2.REMOVE;
        } else if (i != 3) {
            fp2Var = i != 4 ? null : fp2.RESET;
        } else {
            fp2Var = fp2.CURRENT;
        }
        return fp2Var == null ? fp2.UNRECOGNIZED : fp2Var;
    }

    /* JADX INFO: renamed from: y */
    public final int m3457y() {
        return ((o61) this.targetIds_).size();
    }

    /* JADX INFO: renamed from: z */
    public final w61 m3458z() {
        return this.targetIds_;
    }
}
