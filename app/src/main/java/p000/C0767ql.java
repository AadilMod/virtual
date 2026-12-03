package p000;

import java.util.Objects;

/* JADX INFO: renamed from: ql */
/* JADX INFO: loaded from: classes.dex */
public final class C0767ql extends kw0 {
    public static final int CAMPAIGN_ID_FIELD_NUMBER = 2;
    public static final int CLIENT_APP_FIELD_NUMBER = 3;
    public static final int CLIENT_TIMESTAMP_MILLIS_FIELD_NUMBER = 4;
    private static final C0767ql DEFAULT_INSTANCE;
    public static final int DISMISS_TYPE_FIELD_NUMBER = 6;
    public static final int ENGAGEMENTMETRICS_DELIVERY_RETRY_COUNT_FIELD_NUMBER = 10;
    public static final int EVENT_TYPE_FIELD_NUMBER = 5;
    public static final int FETCH_ERROR_REASON_FIELD_NUMBER = 8;
    public static final int FIAM_SDK_VERSION_FIELD_NUMBER = 9;
    private static volatile bw1 PARSER = null;
    public static final int PROJECT_NUMBER_FIELD_NUMBER = 1;
    public static final int RENDER_ERROR_REASON_FIELD_NUMBER = 7;
    private int bitField0_;
    private C0734pq clientApp_;
    private long clientTimestampMillis_;
    private int engagementMetricsDeliveryRetryCount_;
    private Object event_;
    private int eventCase_ = 0;
    private String projectNumber_ = "";
    private String campaignId_ = "";
    private String fiamSdkVersion_ = "";

    static {
        C0767ql c0767ql = new C0767ql();
        DEFAULT_INSTANCE = c0767ql;
        kw0.m4883q(C0767ql.class, c0767ql);
    }

    /* JADX INFO: renamed from: A */
    public static void m6781A(C0767ql c0767ql, C0734pq c0734pq) {
        c0767ql.getClass();
        c0767ql.clientApp_ = c0734pq;
        c0767ql.bitField0_ |= 4;
    }

    /* JADX INFO: renamed from: B */
    public static C0729pl m6782B() {
        return (C0729pl) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m6783t(C0767ql c0767ql, long j) {
        c0767ql.bitField0_ |= 8;
        c0767ql.clientTimestampMillis_ = j;
    }

    /* JADX INFO: renamed from: u */
    public static void m6784u(C0767ql c0767ql, ih0 ih0Var) {
        c0767ql.getClass();
        c0767ql.event_ = Integer.valueOf(ih0Var.f5560a);
        c0767ql.eventCase_ = 5;
    }

    /* JADX INFO: renamed from: v */
    public static void m6785v(C0767ql c0767ql, da0 da0Var) {
        c0767ql.getClass();
        c0767ql.event_ = Integer.valueOf(da0Var.f2904a);
        c0767ql.eventCase_ = 6;
    }

    /* JADX INFO: renamed from: w */
    public static void m6786w(C0767ql c0767ql, f72 f72Var) {
        c0767ql.getClass();
        c0767ql.event_ = Integer.valueOf(f72Var.f3819a);
        c0767ql.eventCase_ = 7;
    }

    /* JADX INFO: renamed from: x */
    public static void m6787x(C0767ql c0767ql, String str) {
        c0767ql.getClass();
        Objects.requireNonNull(str);
        c0767ql.bitField0_ |= 1;
        c0767ql.projectNumber_ = str;
    }

    /* JADX INFO: renamed from: y */
    public static void m6788y(C0767ql c0767ql) {
        c0767ql.getClass();
        c0767ql.bitField0_ |= 16;
        c0767ql.fiamSdkVersion_ = "23.0.0";
    }

    /* JADX INFO: renamed from: z */
    public static void m6789z(C0767ql c0767ql, String str) {
        c0767ql.getClass();
        c0767ql.bitField0_ |= 2;
        c0767ql.campaignId_ = str;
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
            return new e42(DEFAULT_INSTANCE, "\u0001\n\u0001\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဂ\u0003\u0005\u083f\u0000\u0006\u083f\u0000\u0007\u083f\u0000\b\u083f\u0000\tဈ\u0004\nင\u0005", new Object[]{"event_", "eventCase_", "bitField0_", "projectNumber_", "campaignId_", "clientApp_", "clientTimestampMillis_", ca0.f1627c, ca0.f1626b, ca0.f1629e, ca0.f1628d, "fiamSdkVersion_", "engagementMetricsDeliveryRetryCount_"});
        }
        if (iM5079t == 3) {
            return new C0767ql();
        }
        if (iM5079t == 4) {
            return new C0729pl(DEFAULT_INSTANCE);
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
        synchronized (C0767ql.class) {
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
}
