package p000;

/* JADX INFO: loaded from: classes.dex */
public final class tm1 extends kw0 {
    public static final int ACTION_BUTTON_FIELD_NUMBER = 4;
    public static final int ACTION_FIELD_NUMBER = 5;
    public static final int BACKGROUND_HEX_COLOR_FIELD_NUMBER = 6;
    public static final int BODY_FIELD_NUMBER = 2;
    private static final tm1 DEFAULT_INSTANCE;
    public static final int IMAGE_URL_FIELD_NUMBER = 3;
    private static volatile bw1 PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 1;
    private pm1 actionButton_;
    private nm1 action_;
    private int bitField0_;
    private um1 body_;
    private um1 title_;
    private String imageUrl_ = "";
    private String backgroundHexColor_ = "";

    static {
        tm1 tm1Var = new tm1();
        DEFAULT_INSTANCE = tm1Var;
        kw0.m4883q(tm1.class, tm1Var);
    }

    /* JADX INFO: renamed from: x */
    public static tm1 m7558x() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m7559A() {
        return (this.bitField0_ & 8) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m7560B() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m7561C() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004ဉ\u0002\u0005ဉ\u0003\u0006Ȉ", new Object[]{"bitField0_", "title_", "body_", "imageUrl_", "actionButton_", "action_", "backgroundHexColor_"});
        }
        if (iM5079t == 3) {
            return new tm1();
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
        synchronized (tm1.class) {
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
    public final nm1 m7562t() {
        nm1 nm1Var = this.action_;
        return nm1Var == null ? nm1.m5647u() : nm1Var;
    }

    /* JADX INFO: renamed from: u */
    public final pm1 m7563u() {
        pm1 pm1Var = this.actionButton_;
        return pm1Var == null ? pm1.m6506u() : pm1Var;
    }

    /* JADX INFO: renamed from: v */
    public final String m7564v() {
        return this.backgroundHexColor_;
    }

    /* JADX INFO: renamed from: w */
    public final um1 m7565w() {
        um1 um1Var = this.body_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }

    /* JADX INFO: renamed from: y */
    public final String m7566y() {
        return this.imageUrl_;
    }

    /* JADX INFO: renamed from: z */
    public final um1 m7567z() {
        um1 um1Var = this.title_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }
}
