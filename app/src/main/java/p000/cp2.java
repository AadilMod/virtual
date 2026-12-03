package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cp2 extends kw0 {
    private static final cp2 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 3;
    public static final int EXPECTED_COUNT_FIELD_NUMBER = 12;
    public static final int ONCE_FIELD_NUMBER = 6;
    private static volatile bw1 PARSER = null;
    public static final int PIPELINE_QUERY_FIELD_NUMBER = 13;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int READ_TIME_FIELD_NUMBER = 11;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_ID_FIELD_NUMBER = 5;
    private int bitField0_;
    private m61 expectedCount_;
    private boolean once_;
    private Object resumeType_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private int resumeTypeCase_ = 0;

    static {
        cp2 cp2Var = new cp2();
        DEFAULT_INSTANCE = cp2Var;
        kw0.m4883q(cp2.class, cp2Var);
    }

    /* JADX INFO: renamed from: A */
    public static ro2 m1782A() {
        return (ro2) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m1783t(cp2 cp2Var, yo2 yo2Var) {
        cp2Var.getClass();
        cp2Var.targetType_ = yo2Var;
        cp2Var.targetTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: u */
    public static void m1784u(cp2 cp2Var, uo2 uo2Var) {
        cp2Var.getClass();
        cp2Var.targetType_ = uo2Var;
        cp2Var.targetTypeCase_ = 3;
    }

    /* JADX INFO: renamed from: v */
    public static void m1785v(cp2 cp2Var, wo2 wo2Var) {
        cp2Var.getClass();
        cp2Var.targetType_ = wo2Var;
        cp2Var.targetTypeCase_ = 13;
    }

    /* JADX INFO: renamed from: w */
    public static void m1786w(cp2 cp2Var, AbstractC0074bl abstractC0074bl) {
        cp2Var.getClass();
        Objects.requireNonNull(abstractC0074bl);
        cp2Var.resumeTypeCase_ = 4;
        cp2Var.resumeType_ = abstractC0074bl;
    }

    /* JADX INFO: renamed from: x */
    public static void m1787x(cp2 cp2Var, er2 er2Var) {
        cp2Var.getClass();
        cp2Var.resumeType_ = er2Var;
        cp2Var.resumeTypeCase_ = 11;
    }

    /* JADX INFO: renamed from: y */
    public static void m1788y(cp2 cp2Var, int i) {
        cp2Var.targetId_ = i;
    }

    /* JADX INFO: renamed from: z */
    public static void m1789z(cp2 cp2Var, m61 m61Var) {
        cp2Var.getClass();
        cp2Var.expectedCount_ = m61Var;
        cp2Var.bitField0_ |= 1;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\b\u0002\u0001\u0002\r\b\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004=\u0001\u0005\u0004\u0006\u0007\u000b<\u0001\fဉ\u0000\r<\u0000", new Object[]{"targetType_", "targetTypeCase_", "resumeType_", "resumeTypeCase_", "bitField0_", yo2.class, uo2.class, "targetId_", "once_", er2.class, "expectedCount_", wo2.class});
        }
        if (iM5079t == 3) {
            return new cp2();
        }
        if (iM5079t == 4) {
            return new ro2(DEFAULT_INSTANCE);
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
        synchronized (cp2.class) {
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
