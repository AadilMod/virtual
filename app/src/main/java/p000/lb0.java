package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lb0 extends kw0 {
    private static final lb0 DEFAULT_INSTANCE;
    public static final int FIELD_PATHS_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private x61 fieldPaths_ = w02.f13670e;

    static {
        lb0 lb0Var = new lb0();
        DEFAULT_INSTANCE = lb0Var;
        kw0.m4883q(lb0.class, lb0Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m5006t(lb0 lb0Var, String str) {
        lb0Var.getClass();
        x61 x61Var = lb0Var.fieldPaths_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            lb0Var.fieldPaths_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        lb0Var.fieldPaths_.add(str);
    }

    /* JADX INFO: renamed from: u */
    public static lb0 m5007u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static kb0 m5008x() {
        return (kb0) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"fieldPaths_"});
        }
        if (iM5079t == 3) {
            return new lb0();
        }
        if (iM5079t == 4) {
            return new kb0(DEFAULT_INSTANCE);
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
        synchronized (lb0.class) {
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
    public final String m5009v(int i) {
        return (String) this.fieldPaths_.get(i);
    }

    /* JADX INFO: renamed from: w */
    public final int m5010w() {
        return this.fieldPaths_.size();
    }
}
