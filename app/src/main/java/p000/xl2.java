package p000;

/* JADX INFO: loaded from: classes.dex */
public final class xl2 extends kw0 {
    private static final xl2 DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private String fieldPath_ = "";

    static {
        xl2 xl2Var = new xl2();
        DEFAULT_INSTANCE = xl2Var;
        kw0.m4883q(xl2.class, xl2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m8611t(xl2 xl2Var, String str) {
        xl2Var.getClass();
        xl2Var.fieldPath_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static xl2 m8612u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static wl2 m8613w() {
        return (wl2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
        }
        if (iM5079t == 3) {
            return new xl2();
        }
        if (iM5079t == 4) {
            return new wl2(DEFAULT_INSTANCE);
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
        synchronized (xl2.class) {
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
    public final String m8614v() {
        return this.fieldPath_;
    }
}
