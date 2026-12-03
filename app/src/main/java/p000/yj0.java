package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yj0 extends kw0 {
    private static final yj0 DEFAULT_INSTANCE;
    public static final int EXPIRATION_EPOCH_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
    public static final int MESSAGES_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private long expirationEpochTimestampMillis_;
    private x61 messages_ = w02.f13670e;

    static {
        yj0 yj0Var = new yj0();
        DEFAULT_INSTANCE = yj0Var;
        kw0.m4883q(yj0.class, yj0Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m8864t(yj0 yj0Var, long j) {
        yj0Var.expirationEpochTimestampMillis_ = j;
    }

    /* JADX INFO: renamed from: u */
    public static yj0 m8865u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static xj0 m8866x() {
        return (xj0) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: y */
    public static bw1 m8867y() {
        return (bw1) DEFAULT_INSTANCE.mo5h(7);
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"messages_", C0023am.class, "expirationEpochTimestampMillis_"});
        }
        if (iM5079t == 3) {
            return new yj0();
        }
        if (iM5079t == 4) {
            return new xj0(DEFAULT_INSTANCE);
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
        synchronized (yj0.class) {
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
    public final long m8868v() {
        return this.expirationEpochTimestampMillis_;
    }

    /* JADX INFO: renamed from: w */
    public final x61 m8869w() {
        return this.messages_;
    }
}
