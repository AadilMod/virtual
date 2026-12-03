package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rm1 extends kw0 {
    public static final int BANNER_FIELD_NUMBER = 1;
    public static final int CARD_FIELD_NUMBER = 4;
    private static final rm1 DEFAULT_INSTANCE;
    public static final int IMAGE_ONLY_FIELD_NUMBER = 3;
    public static final int MODAL_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private int messageDetailsCase_ = 0;
    private Object messageDetails_;

    static {
        rm1 rm1Var = new rm1();
        DEFAULT_INSTANCE = rm1Var;
        kw0.m4883q(rm1.class, rm1Var);
    }

    /* JADX INFO: renamed from: v */
    public static rm1 m7052v() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"messageDetails_", "messageDetailsCase_", om1.class, tm1.class, sm1.class, qm1.class});
        }
        if (iM5079t == 3) {
            return new rm1();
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
        synchronized (rm1.class) {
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
    public final om1 m7053t() {
        return this.messageDetailsCase_ == 1 ? (om1) this.messageDetails_ : om1.m6223w();
    }

    /* JADX INFO: renamed from: u */
    public final qm1 m7054u() {
        return this.messageDetailsCase_ == 4 ? (qm1) this.messageDetails_ : qm1.m6801v();
    }

    /* JADX INFO: renamed from: w */
    public final sm1 m7055w() {
        return this.messageDetailsCase_ == 3 ? (sm1) this.messageDetails_ : sm1.m7317u();
    }

    /* JADX INFO: renamed from: x */
    public final int m7056x() {
        int i = this.messageDetailsCase_;
        if (i == 0) {
            return 5;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: y */
    public final tm1 m7057y() {
        return this.messageDetailsCase_ == 2 ? (tm1) this.messageDetails_ : tm1.m7558x();
    }
}
