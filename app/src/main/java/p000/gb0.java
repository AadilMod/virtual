package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gb0 extends kw0 {
    private static final gb0 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    private int bitField0_;
    private er2 readTime_;
    private int removedTargetIdsMemoizedSerializedSize = -1;
    private String document_ = "";
    private w61 removedTargetIds_ = o61.f8872e;

    static {
        gb0 gb0Var = new gb0();
        DEFAULT_INSTANCE = gb0Var;
        kw0.m4883q(gb0.class, gb0Var);
    }

    /* JADX INFO: renamed from: t */
    public static gb0 m3324t() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0001\u0000\u0001Ȉ\u0004ဉ\u0000\u0006'", new Object[]{"bitField0_", "document_", "readTime_", "removedTargetIds_"});
        }
        if (iM5079t == 3) {
            return new gb0();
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
        synchronized (gb0.class) {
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
    public final String m3325u() {
        return this.document_;
    }

    /* JADX INFO: renamed from: v */
    public final er2 m3326v() {
        er2 er2Var = this.readTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }

    /* JADX INFO: renamed from: w */
    public final w61 m3327w() {
        return this.removedTargetIds_;
    }
}
