package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ck1 extends kw0 {
    private static final ck1 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 2;
    public static final int HAS_COMMITTED_MUTATIONS_FIELD_NUMBER = 4;
    public static final int NO_DOCUMENT_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int UNKNOWN_DOCUMENT_FIELD_NUMBER = 3;
    private int documentTypeCase_ = 0;
    private Object documentType_;
    private boolean hasCommittedMutations_;

    static {
        ck1 ck1Var = new ck1();
        DEFAULT_INSTANCE = ck1Var;
        kw0.m4883q(ck1.class, ck1Var);
    }

    /* JADX INFO: renamed from: C */
    public static bk1 m1413C() {
        return (bk1) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: D */
    public static ck1 m1414D(byte[] bArr) {
        return (ck1) kw0.m4881o(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: renamed from: t */
    public static void m1415t(ck1 ck1Var, boolean z) {
        ck1Var.hasCommittedMutations_ = z;
    }

    /* JADX INFO: renamed from: u */
    public static void m1416u(ck1 ck1Var, or1 or1Var) {
        ck1Var.getClass();
        ck1Var.documentType_ = or1Var;
        ck1Var.documentTypeCase_ = 1;
    }

    /* JADX INFO: renamed from: v */
    public static void m1417v(ck1 ck1Var, db0 db0Var) {
        ck1Var.getClass();
        ck1Var.documentType_ = db0Var;
        ck1Var.documentTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: w */
    public static void m1418w(ck1 ck1Var, ju2 ju2Var) {
        ck1Var.getClass();
        ck1Var.documentType_ = ju2Var;
        ck1Var.documentTypeCase_ = 3;
    }

    /* JADX INFO: renamed from: A */
    public final or1 m1419A() {
        return this.documentTypeCase_ == 1 ? (or1) this.documentType_ : or1.m6293v();
    }

    /* JADX INFO: renamed from: B */
    public final ju2 m1420B() {
        return this.documentTypeCase_ == 3 ? (ju2) this.documentType_ : ju2.m4589v();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004\u0007", new Object[]{"documentType_", "documentTypeCase_", or1.class, db0.class, ju2.class, "hasCommittedMutations_"});
        }
        if (iM5079t == 3) {
            return new ck1();
        }
        if (iM5079t == 4) {
            return new bk1(DEFAULT_INSTANCE);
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
        synchronized (ck1.class) {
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

    /* JADX INFO: renamed from: x */
    public final db0 m1421x() {
        return this.documentTypeCase_ == 2 ? (db0) this.documentType_ : db0.m2211w();
    }

    /* JADX INFO: renamed from: y */
    public final int m1422y() {
        int i = this.documentTypeCase_;
        if (i == 0) {
            return 4;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m1423z() {
        return this.hasCommittedMutations_;
    }
}
