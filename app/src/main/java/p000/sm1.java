package p000;

/* JADX INFO: loaded from: classes.dex */
public final class sm1 extends kw0 {
    public static final int ACTION_FIELD_NUMBER = 2;
    private static final sm1 DEFAULT_INSTANCE;
    public static final int IMAGE_URL_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private nm1 action_;
    private int bitField0_;
    private String imageUrl_ = "";

    static {
        sm1 sm1Var = new sm1();
        DEFAULT_INSTANCE = sm1Var;
        kw0.m4883q(sm1.class, sm1Var);
    }

    /* JADX INFO: renamed from: u */
    public static sm1 m7317u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "imageUrl_", "action_"});
        }
        if (iM5079t == 3) {
            return new sm1();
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
        synchronized (sm1.class) {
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
    public final nm1 m7318t() {
        nm1 nm1Var = this.action_;
        return nm1Var == null ? nm1.m5647u() : nm1Var;
    }

    /* JADX INFO: renamed from: v */
    public final String m7319v() {
        return this.imageUrl_;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m7320w() {
        return (this.bitField0_ & 1) != 0;
    }
}
