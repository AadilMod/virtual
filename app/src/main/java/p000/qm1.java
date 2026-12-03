package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qm1 extends kw0 {
    public static final int BACKGROUND_HEX_COLOR_FIELD_NUMBER = 5;
    public static final int BODY_FIELD_NUMBER = 2;
    private static final qm1 DEFAULT_INSTANCE;
    public static final int LANDSCAPE_IMAGE_URL_FIELD_NUMBER = 4;
    private static volatile bw1 PARSER = null;
    public static final int PORTRAIT_IMAGE_URL_FIELD_NUMBER = 3;
    public static final int PRIMARY_ACTION_BUTTON_FIELD_NUMBER = 6;
    public static final int PRIMARY_ACTION_FIELD_NUMBER = 7;
    public static final int SECONDARY_ACTION_BUTTON_FIELD_NUMBER = 8;
    public static final int SECONDARY_ACTION_FIELD_NUMBER = 9;
    public static final int TITLE_FIELD_NUMBER = 1;
    private int bitField0_;
    private um1 body_;
    private pm1 primaryActionButton_;
    private nm1 primaryAction_;
    private pm1 secondaryActionButton_;
    private nm1 secondaryAction_;
    private um1 title_;
    private String portraitImageUrl_ = "";
    private String landscapeImageUrl_ = "";
    private String backgroundHexColor_ = "";

    static {
        qm1 qm1Var = new qm1();
        DEFAULT_INSTANCE = qm1Var;
        kw0.m4883q(qm1.class, qm1Var);
    }

    /* JADX INFO: renamed from: v */
    public static qm1 m6801v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final nm1 m6802A() {
        nm1 nm1Var = this.secondaryAction_;
        return nm1Var == null ? nm1.m5647u() : nm1Var;
    }

    /* JADX INFO: renamed from: B */
    public final pm1 m6803B() {
        pm1 pm1Var = this.secondaryActionButton_;
        return pm1Var == null ? pm1.m6506u() : pm1Var;
    }

    /* JADX INFO: renamed from: C */
    public final um1 m6804C() {
        um1 um1Var = this.title_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m6805D() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m6806E() {
        return (this.bitField0_ & 8) != 0;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m6807F() {
        return (this.bitField0_ & 4) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m6808G() {
        return (this.bitField0_ & 32) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m6809H() {
        return (this.bitField0_ & 16) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m6810I() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006ဉ\u0002\u0007ဉ\u0003\bဉ\u0004\tဉ\u0005", new Object[]{"bitField0_", "title_", "body_", "portraitImageUrl_", "landscapeImageUrl_", "backgroundHexColor_", "primaryActionButton_", "primaryAction_", "secondaryActionButton_", "secondaryAction_"});
        }
        if (iM5079t == 3) {
            return new qm1();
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
        synchronized (qm1.class) {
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
    public final String m6811t() {
        return this.backgroundHexColor_;
    }

    /* JADX INFO: renamed from: u */
    public final um1 m6812u() {
        um1 um1Var = this.body_;
        return um1Var == null ? um1.m7771t() : um1Var;
    }

    /* JADX INFO: renamed from: w */
    public final String m6813w() {
        return this.landscapeImageUrl_;
    }

    /* JADX INFO: renamed from: x */
    public final String m6814x() {
        return this.portraitImageUrl_;
    }

    /* JADX INFO: renamed from: y */
    public final nm1 m6815y() {
        nm1 nm1Var = this.primaryAction_;
        return nm1Var == null ? nm1.m5647u() : nm1Var;
    }

    /* JADX INFO: renamed from: z */
    public final pm1 m6816z() {
        pm1 pm1Var = this.primaryActionButton_;
        return pm1Var == null ? pm1.m6506u() : pm1Var;
    }
}
