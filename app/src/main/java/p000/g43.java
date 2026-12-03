package p000;

/* JADX INFO: loaded from: classes.dex */
public final class g43 extends kw0 {
    public static final int COMMIT_TIME_FIELD_NUMBER = 4;
    private static final g43 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 1;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 2;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 3;
    private int bitField0_;
    private er2 commitTime_;
    private String streamId_ = "";
    private AbstractC0074bl streamToken_ = AbstractC0074bl.f1327b;
    private x61 writeResults_ = w02.f13670e;

    static {
        g43 g43Var = new g43();
        DEFAULT_INSTANCE = g43Var;
        kw0.m4883q(g43.class, g43Var);
    }

    /* JADX INFO: renamed from: u */
    public static g43 m3268u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\n\u0003\u001b\u0004ဉ\u0000", new Object[]{"bitField0_", "streamId_", "streamToken_", "writeResults_", h43.class, "commitTime_"});
        }
        if (iM5079t == 3) {
            return new g43();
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
        synchronized (g43.class) {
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
    public final er2 m3269t() {
        er2 er2Var = this.commitTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC0074bl m3270v() {
        return this.streamToken_;
    }

    /* JADX INFO: renamed from: w */
    public final h43 m3271w(int i) {
        return (h43) this.writeResults_.get(i);
    }

    /* JADX INFO: renamed from: x */
    public final int m3272x() {
        return this.writeResults_.size();
    }
}
