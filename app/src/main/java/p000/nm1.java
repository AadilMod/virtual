package p000;

/* JADX INFO: loaded from: classes.dex */
public final class nm1 extends kw0 {
    public static final int ACTION_URL_FIELD_NUMBER = 1;
    private static final nm1 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER;
    private String actionUrl_ = "";

    static {
        nm1 nm1Var = new nm1();
        DEFAULT_INSTANCE = nm1Var;
        kw0.m4883q(nm1.class, nm1Var);
    }

    /* JADX INFO: renamed from: u */
    public static nm1 m5647u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"actionUrl_"});
        }
        if (iM5079t == 3) {
            return new nm1();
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
        synchronized (nm1.class) {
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
    public final String m5648t() {
        return this.actionUrl_;
    }
}
