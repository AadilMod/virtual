package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class bp2 extends kw0 {
    private static final bp2 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile bw1 PARSER = null;
    public static final int PIPELINE_QUERY_FIELD_NUMBER = 13;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private er2 lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private er2 snapshotVersion_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private AbstractC0074bl resumeToken_ = AbstractC0074bl.f1327b;

    static {
        bp2 bp2Var = new bp2();
        DEFAULT_INSTANCE = bp2Var;
        kw0.m4883q(bp2.class, bp2Var);
    }

    /* JADX INFO: renamed from: A */
    public static void m1128A(bp2 bp2Var, AbstractC0074bl abstractC0074bl) {
        bp2Var.getClass();
        Objects.requireNonNull(abstractC0074bl);
        bp2Var.resumeToken_ = abstractC0074bl;
    }

    /* JADX INFO: renamed from: B */
    public static void m1129B(bp2 bp2Var, long j) {
        bp2Var.lastListenSequenceNumber_ = j;
    }

    /* JADX INFO: renamed from: L */
    public static so2 m1130L() {
        return (so2) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: M */
    public static bp2 m1131M(byte[] bArr) {
        return (bp2) kw0.m4881o(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: renamed from: t */
    public static void m1132t(bp2 bp2Var, yo2 yo2Var) {
        bp2Var.getClass();
        bp2Var.targetType_ = yo2Var;
        bp2Var.targetTypeCase_ = 5;
    }

    /* JADX INFO: renamed from: u */
    public static void m1133u(bp2 bp2Var, uo2 uo2Var) {
        bp2Var.getClass();
        bp2Var.targetType_ = uo2Var;
        bp2Var.targetTypeCase_ = 6;
    }

    /* JADX INFO: renamed from: v */
    public static void m1134v(bp2 bp2Var, wo2 wo2Var) {
        bp2Var.getClass();
        bp2Var.targetType_ = wo2Var;
        bp2Var.targetTypeCase_ = 13;
    }

    /* JADX INFO: renamed from: w */
    public static void m1135w(bp2 bp2Var, int i) {
        bp2Var.targetId_ = i;
    }

    /* JADX INFO: renamed from: x */
    public static void m1136x(bp2 bp2Var, er2 er2Var) {
        bp2Var.getClass();
        bp2Var.lastLimboFreeSnapshotVersion_ = er2Var;
        bp2Var.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: y */
    public static void m1137y(bp2 bp2Var) {
        bp2Var.lastLimboFreeSnapshotVersion_ = null;
        bp2Var.bitField0_ &= -3;
    }

    /* JADX INFO: renamed from: z */
    public static void m1138z(bp2 bp2Var, er2 er2Var) {
        bp2Var.getClass();
        bp2Var.snapshotVersion_ = er2Var;
        bp2Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: C */
    public final uo2 m1139C() {
        return this.targetTypeCase_ == 6 ? (uo2) this.targetType_ : uo2.m7782u();
    }

    /* JADX INFO: renamed from: D */
    public final er2 m1140D() {
        er2 er2Var = this.lastLimboFreeSnapshotVersion_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }

    /* JADX INFO: renamed from: E */
    public final long m1141E() {
        return this.lastListenSequenceNumber_;
    }

    /* JADX INFO: renamed from: F */
    public final wo2 m1142F() {
        return this.targetTypeCase_ == 13 ? (wo2) this.targetType_ : wo2.m8297u();
    }

    /* JADX INFO: renamed from: G */
    public final yo2 m1143G() {
        return this.targetTypeCase_ == 5 ? (yo2) this.targetType_ : yo2.m8903v();
    }

    /* JADX INFO: renamed from: H */
    public final AbstractC0074bl m1144H() {
        return this.resumeToken_;
    }

    /* JADX INFO: renamed from: I */
    public final er2 m1145I() {
        er2 er2Var = this.snapshotVersion_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }

    /* JADX INFO: renamed from: J */
    public final int m1146J() {
        return this.targetId_;
    }

    /* JADX INFO: renamed from: K */
    public final zo2 m1147K() {
        int i = this.targetTypeCase_;
        if (i == 0) {
            return zo2.f15683d;
        }
        if (i == 13) {
            return zo2.f15682c;
        }
        if (i == 5) {
            return zo2.f15680a;
        }
        if (i != 6) {
            return null;
        }
        return zo2.f15681b;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\b\u0001\u0001\u0001\r\b\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007ဉ\u0001\r<\u0000", new Object[]{"targetType_", "targetTypeCase_", "bitField0_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", yo2.class, uo2.class, "lastLimboFreeSnapshotVersion_", wo2.class});
        }
        if (iM5079t == 3) {
            return new bp2();
        }
        if (iM5079t == 4) {
            return new so2(DEFAULT_INSTANCE);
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
        synchronized (bp2.class) {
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
