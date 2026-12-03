package p000;

/* JADX INFO: loaded from: classes.dex */
public final class om1 extends kw0 {
    public static final int ACTION_FIELD_NUMBER = 4;
    public static final int BACKGROUND_HEX_COLOR_FIELD_NUMBER = 5;
    public static final int BODY_FIELD_NUMBER = 2;
    private static final om1 DEFAULT_INSTANCE;
    public static final int IMAGE_URL_FIELD_NUMBER = 3;
    private static volatile bw1 PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 1;
    private nm1 action_;
    private int bitField0_;
    private um1 body_;
    private um1 title_;
    private String imageUrl_ = "";
    private String backgroundHexColor_ = "";

    static {
        om1 om1Var = new om1();
        DEFAULT_INSTANCE = om1Var;
        kw0.m4883q(om1.class, om1Var);
    }

    /* JADX INFO: renamed from: w */
    public static om1 m6223w() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m6224A() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m6225B() {
        return (this.bitField0_ & 1) != 0;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004ဉ\u0002\u0005Ȉ", new Object[]{"bitField0_", "title_", "body_", "imageUrl_", "action_", "backgroundHexColor_"});
        }
        if (iM5079t == 3) {
            return new om1();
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
        synchronized (om1.class) {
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
    public final nm1 m6226t() {
        nm1 nm1Var = this.action_;
        return nm1Var == null ? nm1.m5647u() : nm1Var;
    }

    /* JADX INFO: renamed from: u */
    public final String m6227u() {
        return this.backgroundHexColor_;
    }

    /* JADX INFO: renamed from: v */
    public final um1 m6228v() {
        um1 um1Var = this.body_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }

    /* JADX INFO: renamed from: x */
    public final String m6229x() {
        return this.imageUrl_;
    }

    /* JADX INFO: renamed from: y */
    public final um1 m6230y() {
        um1 um1Var = this.title_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m6231z() {
        return (this.bitField0_ & 4) != 0;
    }
}
