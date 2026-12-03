package p000;

/* JADX INFO: renamed from: yl */
/* JADX INFO: loaded from: classes.dex */
public final class C1064yl extends kw0 {
    public static final int CAMPAIGN_END_TIME_MILLIS_FIELD_NUMBER = 4;
    public static final int CAMPAIGN_ID_FIELD_NUMBER = 1;
    public static final int CAMPAIGN_NAME_FIELD_NUMBER = 5;
    public static final int CAMPAIGN_START_TIME_MILLIS_FIELD_NUMBER = 3;
    private static final C1064yl DEFAULT_INSTANCE;
    public static final int EXPERIMENT_PAYLOAD_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private int bitField0_;
    private long campaignEndTimeMillis_;
    private String campaignId_ = "";
    private String campaignName_ = "";
    private long campaignStartTimeMillis_;
    private hi0 experimentPayload_;

    static {
        C1064yl c1064yl = new C1064yl();
        DEFAULT_INSTANCE = c1064yl;
        kw0.m4883q(C1064yl.class, c1064yl);
    }

    /* JADX INFO: renamed from: x */
    public static C1064yl m8877x() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u0002\u0004\u0002\u0005Ȉ", new Object[]{"bitField0_", "campaignId_", "experimentPayload_", "campaignStartTimeMillis_", "campaignEndTimeMillis_", "campaignName_"});
        }
        if (iM5079t == 3) {
            return new C1064yl();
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
        synchronized (C1064yl.class) {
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
    public final long m8878t() {
        return this.campaignEndTimeMillis_;
    }

    /* JADX INFO: renamed from: u */
    public final String m8879u() {
        return this.campaignId_;
    }

    /* JADX INFO: renamed from: v */
    public final String m8880v() {
        return this.campaignName_;
    }

    /* JADX INFO: renamed from: w */
    public final long m8881w() {
        return this.campaignStartTimeMillis_;
    }

    /* JADX INFO: renamed from: y */
    public final hi0 m8882y() {
        hi0 hi0Var = this.experimentPayload_;
        return hi0Var == null ? hi0.m3713t() : hi0Var;
    }
}
