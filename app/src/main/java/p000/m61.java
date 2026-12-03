package p000;

/* JADX INFO: loaded from: classes.dex */
public final class m61 extends kw0 {
    private static final m61 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

    static {
        m61 m61Var = new m61();
        DEFAULT_INSTANCE = m61Var;
        kw0.m4883q(m61.class, m61Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m5255t(m61 m61Var, int i) {
        m61Var.value_ = i;
    }

    /* JADX INFO: renamed from: u */
    public static m61 m5256u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static l61 m5257w() {
        return (l61) DEFAULT_INSTANCE.m4886g();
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
            return new m61();
        }
        if (iM5079t == 4) {
            return new l61(DEFAULT_INSTANCE);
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
        synchronized (m61.class) {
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
    public final int m5258v() {
        return this.value_;
    }
}
