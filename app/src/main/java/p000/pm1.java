package p000;

/* JADX INFO: loaded from: classes.dex */
public final class pm1 extends kw0 {
    public static final int BUTTON_HEX_COLOR_FIELD_NUMBER = 2;
    private static final pm1 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 1;
    private int bitField0_;
    private String buttonHexColor_ = "";
    private um1 text_;

    static {
        pm1 pm1Var = new pm1();
        DEFAULT_INSTANCE = pm1Var;
        kw0.m4883q(pm1.class, pm1Var);
    }

    /* JADX INFO: renamed from: u */
    public static pm1 m6506u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ", new Object[]{"bitField0_", "text_", "buttonHexColor_"});
        }
        if (iM5079t == 3) {
            return new pm1();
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
        synchronized (pm1.class) {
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
    public final String m6507t() {
        return this.buttonHexColor_;
    }

    /* JADX INFO: renamed from: v */
    public final um1 m6508v() {
        um1 um1Var = this.text_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m6509w() {
        return (this.bitField0_ & 1) != 0;
    }
}
