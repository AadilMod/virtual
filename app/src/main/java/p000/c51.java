package p000;

/* JADX INFO: loaded from: classes.dex */
public final class c51 extends kw0 {
    public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
    private static final c51 DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int ORDER_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private Object valueMode_;
    private int valueModeCase_ = 0;
    private String fieldPath_ = "";

    static {
        c51 c51Var = new c51();
        DEFAULT_INSTANCE = c51Var;
        kw0.m4883q(c51.class, c51Var);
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
        }
        if (iM5079t == 3) {
            return new c51();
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
        synchronized (c51.class) {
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
    public final String m1308t() {
        return this.fieldPath_;
    }

    /* JADX INFO: renamed from: u */
    public final b51 m1309u() {
        int i = this.valueModeCase_;
        b51 b51Var = b51.ORDER_UNSPECIFIED;
        if (i == 2) {
            int iIntValue = ((Integer) this.valueMode_).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    b51Var = iIntValue != 2 ? null : b51.DESCENDING;
                } else {
                    b51Var = b51.ASCENDING;
                }
            }
            if (b51Var == null) {
                return b51.UNRECOGNIZED;
            }
        }
        return b51Var;
    }

    /* JADX INFO: renamed from: v */
    public final int m1310v() {
        int i = this.valueModeCase_;
        if (i == 0) {
            return 3;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }
}
