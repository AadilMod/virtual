package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bk2 extends kw0 {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final bk2 DEFAULT_INSTANCE;
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private int code_;
    private String message_ = "";
    private x61 details_ = w02.f13670e;

    static {
        bk2 bk2Var = new bk2();
        DEFAULT_INSTANCE = bk2Var;
        kw0.m4883q(bk2.class, bk2Var);
    }

    /* JADX INFO: renamed from: u */
    public static bk2 m1070u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b", new Object[]{"code_", "message_", "details_", C0412h6.class});
        }
        if (iM5079t == 3) {
            return new bk2();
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
        synchronized (bk2.class) {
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
    public final int m1071t() {
        return this.code_;
    }

    /* JADX INFO: renamed from: v */
    public final String m1072v() {
        return this.message_;
    }
}
