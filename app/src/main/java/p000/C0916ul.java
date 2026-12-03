package p000;

/* JADX INFO: renamed from: ul */
/* JADX INFO: loaded from: classes.dex */
public final class C0916ul extends kw0 {
    public static final int CAMPAIGN_ID_FIELD_NUMBER = 1;
    private static final C0916ul DEFAULT_INSTANCE;
    public static final int IMPRESSION_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private String campaignId_ = "";
    private long impressionTimestampMillis_;

    static {
        C0916ul c0916ul = new C0916ul();
        DEFAULT_INSTANCE = c0916ul;
        kw0.m4883q(C0916ul.class, c0916ul);
    }

    /* JADX INFO: renamed from: t */
    public static void m7767t(C0916ul c0916ul, String str) {
        c0916ul.getClass();
        c0916ul.campaignId_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m7768u(C0916ul c0916ul, long j) {
        c0916ul.impressionTimestampMillis_ = j;
    }

    /* JADX INFO: renamed from: w */
    public static C0879tl m7769w() {
        return (C0879tl) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0002", new Object[]{"campaignId_", "impressionTimestampMillis_"});
        }
        if (iM5079t == 3) {
            return new C0916ul();
        }
        if (iM5079t == 4) {
            return new C0879tl(DEFAULT_INSTANCE);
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
        synchronized (C0916ul.class) {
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
    public final String m7770v() {
        return this.campaignId_;
    }
}
