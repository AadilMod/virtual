package p000;

/* JADX INFO: loaded from: classes.dex */
public final class a42 extends kw0 {
    private static final a42 DEFAULT_INSTANCE;
    public static final int LIMITS_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private li1 limits_ = li1.f7277b;

    static {
        a42 a42Var = new a42();
        DEFAULT_INSTANCE = a42Var;
        kw0.m4883q(a42.class, a42Var);
    }

    /* JADX INFO: renamed from: t */
    public static li1 m60t(a42 a42Var) {
        li1 li1Var = a42Var.limits_;
        if (!li1Var.f7278a) {
            a42Var.limits_ = li1Var.m5059d();
        }
        return a42Var.limits_;
    }

    /* JADX INFO: renamed from: u */
    public static a42 m61u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static y32 m62w(a42 a42Var) {
        gw0 gw0VarM4886g = DEFAULT_INSTANCE.m4886g();
        gw0VarM4886g.m3528e(a42Var);
        return (y32) gw0VarM4886g;
    }

    /* JADX INFO: renamed from: x */
    public static bw1 m63x() {
        return (bw1) DEFAULT_INSTANCE.mo5h(7);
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"limits_", z32.f15239a});
        }
        if (iM5079t == 3) {
            return new a42();
        }
        if (iM5079t == 4) {
            return new y32(DEFAULT_INSTANCE);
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
        synchronized (a42.class) {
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
    public final x32 m64v(x32 x32Var) {
        x32 x32Var2 = (x32) this.limits_.get("APP_FOREGROUND_ONE_PER_DAY_LIMITER_KEY");
        return x32Var2 != null ? x32Var2 : x32Var;
    }
}
