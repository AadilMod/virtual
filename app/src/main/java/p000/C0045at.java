package p000;

/* JADX INFO: renamed from: at */
/* JADX INFO: loaded from: classes.dex */
public final class C0045at extends kw0 {
    private static final C0045at DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

    static {
        C0045at c0045at = new C0045at();
        DEFAULT_INSTANCE = c0045at;
        kw0.m4883q(C0045at.class, c0045at);
    }

    /* JADX INFO: renamed from: t */
    public static C0045at m666t() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"value_"});
        }
        if (iM5079t == 3) {
            return new C0045at();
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
        synchronized (C0045at.class) {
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

    /* JADX INFO: renamed from: u */
    public final int m667u() {
        return this.value_;
    }
}
