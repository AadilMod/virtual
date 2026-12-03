package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: am */
/* JADX INFO: loaded from: classes.dex */
public final class C0023am extends kw0 {
    public static final int CONTENT_FIELD_NUMBER = 3;
    public static final int DATA_BUNDLE_FIELD_NUMBER = 8;
    private static final C0023am DEFAULT_INSTANCE;
    public static final int EXPERIMENTAL_PAYLOAD_FIELD_NUMBER = 2;
    public static final int IS_TEST_CAMPAIGN_FIELD_NUMBER = 7;
    private static volatile bw1 PARSER = null;
    public static final int PRIORITY_FIELD_NUMBER = 4;
    public static final int TRIGGERING_CONDITIONS_FIELD_NUMBER = 5;
    public static final int VANILLA_PAYLOAD_FIELD_NUMBER = 1;
    private int bitField0_;
    private rm1 content_;
    private boolean isTestCampaign_;
    private Object payload_;
    private C0045at priority_;
    private int payloadCase_ = 0;
    private li1 dataBundle_ = li1.f7277b;
    private x61 triggeringConditions_ = w02.f13670e;

    static {
        C0023am c0023am = new C0023am();
        DEFAULT_INSTANCE = c0023am;
        kw0.m4883q(C0023am.class, c0023am);
    }

    /* JADX INFO: renamed from: A */
    public final C0075bm m279A() {
        return this.payloadCase_ == 1 ? (C0075bm) this.payload_ : C0075bm.m1101x();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\b\u0007\u0001\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005\u001b\u0007\u0007\b2", new Object[]{"payload_", "payloadCase_", "bitField0_", C0075bm.class, C1064yl.class, "content_", "priority_", "triggeringConditions_", C0287dt.class, "isTestCampaign_", "dataBundle_", AbstractC1101zl.f15595a});
        }
        if (iM5079t == 3) {
            return new C0023am();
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
        synchronized (C0023am.class) {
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
    public final rm1 m280t() {
        rm1 rm1Var = this.content_;
        return rm1Var == null ? rm1.m7052v() : rm1Var;
    }

    /* JADX INFO: renamed from: u */
    public final Map m281u() {
        return Collections.unmodifiableMap(this.dataBundle_);
    }

    /* JADX INFO: renamed from: v */
    public final C1064yl m282v() {
        return this.payloadCase_ == 2 ? (C1064yl) this.payload_ : C1064yl.m8877x();
    }

    /* JADX INFO: renamed from: w */
    public final boolean m283w() {
        return this.isTestCampaign_;
    }

    /* JADX INFO: renamed from: x */
    public final int m284x() {
        int i = this.payloadCase_;
        if (i == 0) {
            return 3;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: y */
    public final C0045at m285y() {
        C0045at c0045at = this.priority_;
        return c0045at == null ? C0045at.m666t() : c0045at;
    }

    /* JADX INFO: renamed from: z */
    public final x61 m286z() {
        return this.triggeringConditions_;
    }
}
