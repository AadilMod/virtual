package p000;

/* JADX INFO: renamed from: dt */
/* JADX INFO: loaded from: classes.dex */
public final class C0287dt extends kw0 {
    private static final C0287dt DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    public static final int FIAM_TRIGGER_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private int conditionCase_ = 0;
    private Object condition_;

    static {
        C0287dt c0287dt = new C0287dt();
        DEFAULT_INSTANCE = c0287dt;
        kw0.m4883q(C0287dt.class, c0287dt);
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001?\u0000\u0002<\u0000", new Object[]{"condition_", "conditionCase_", C1108zs.class});
        }
        if (iM5079t == 3) {
            return new C0287dt();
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
        synchronized (C0287dt.class) {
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
    public final C1108zs m2385t() {
        return this.conditionCase_ == 2 ? (C1108zs) this.condition_ : C1108zs.m9248t();
    }

    /* JADX INFO: renamed from: u */
    public final EnumC0082bt m2386u() {
        int i = this.conditionCase_;
        EnumC0082bt enumC0082bt = EnumC0082bt.UNKNOWN_TRIGGER;
        if (i == 1) {
            int iIntValue = ((Integer) this.condition_).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    enumC0082bt = iIntValue != 2 ? null : EnumC0082bt.ON_FOREGROUND;
                } else {
                    enumC0082bt = EnumC0082bt.APP_LAUNCH;
                }
            }
            if (enumC0082bt == null) {
                return EnumC0082bt.UNRECOGNIZED;
            }
        }
        return enumC0082bt;
    }
}
