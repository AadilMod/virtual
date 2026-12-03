package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ty1 extends kw0 {
    private static final ty1 DEFAULT_INSTANCE;
    public static final int EXISTS_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 2;
    private int conditionTypeCase_ = 0;
    private Object conditionType_;

    static {
        ty1 ty1Var = new ty1();
        DEFAULT_INSTANCE = ty1Var;
        kw0.m4883q(ty1.class, ty1Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m7604t(ty1 ty1Var, boolean z) {
        ty1Var.conditionTypeCase_ = 1;
        ty1Var.conditionType_ = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: u */
    public static void m7605u(ty1 ty1Var, er2 er2Var) {
        ty1Var.getClass();
        ty1Var.conditionType_ = er2Var;
        ty1Var.conditionTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: w */
    public static ty1 m7606w() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: z */
    public static sy1 m7607z() {
        return (sy1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000", new Object[]{"conditionType_", "conditionTypeCase_", er2.class});
        }
        if (iM5079t == 3) {
            return new ty1();
        }
        if (iM5079t == 4) {
            return new sy1(DEFAULT_INSTANCE);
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
        synchronized (ty1.class) {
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

    /* JADX INFO: renamed from: v */
    public final int m7608v() {
        int i = this.conditionTypeCase_;
        if (i == 0) {
            return 3;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m7609x() {
        if (this.conditionTypeCase_ == 1) {
            return ((Boolean) this.conditionType_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public final er2 m7610y() {
        return this.conditionTypeCase_ == 2 ? (er2) this.conditionType_ : er2.m2795v();
    }
}
