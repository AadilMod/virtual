package p000;

/* JADX INFO: loaded from: classes.dex */
public final class eb0 extends kw0 {
    private static final eb0 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    public static final int TARGET_IDS_FIELD_NUMBER = 5;
    private int bitField0_;
    private db0 document_;
    private w61 removedTargetIds_;
    private w61 targetIds_;
    private int targetIdsMemoizedSerializedSize = -1;
    private int removedTargetIdsMemoizedSerializedSize = -1;

    static {
        eb0 eb0Var = new eb0();
        DEFAULT_INSTANCE = eb0Var;
        kw0.m4883q(eb0.class, eb0Var);
    }

    public eb0() {
        o61 o61Var = o61.f8872e;
        this.targetIds_ = o61Var;
        this.removedTargetIds_ = o61Var;
    }

    /* JADX INFO: renamed from: t */
    public static eb0 m2636t() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0005'\u0006'", new Object[]{"bitField0_", "document_", "targetIds_", "removedTargetIds_"});
        }
        if (iM5079t == 3) {
            return new eb0();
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
        synchronized (eb0.class) {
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
    public final db0 m2637u() {
        db0 db0Var = this.document_;
        return db0Var == null ? db0.m2211w() : db0Var;
    }

    /* JADX INFO: renamed from: v */
    public final w61 m2638v() {
        return this.removedTargetIds_;
    }

    /* JADX INFO: renamed from: w */
    public final w61 m2639w() {
        return this.targetIds_;
    }
}
