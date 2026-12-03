package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ll2 extends kw0 {
    private static final ll2 DEFAULT_INSTANCE;
    public static final int OPTIONS_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER = null;
    public static final int PIPELINE_FIELD_NUMBER = 1;
    private int bitField0_;
    private li1 options_ = li1.f7277b;
    private by1 pipeline_;

    static {
        ll2 ll2Var = new ll2();
        DEFAULT_INSTANCE = ll2Var;
        kw0.m4883q(ll2.class, ll2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m5098t(ll2 ll2Var, by1 by1Var) {
        ll2Var.getClass();
        ll2Var.pipeline_ = by1Var;
        ll2Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static ll2 m5099u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static jl2 m5100w() {
        return (jl2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဉ\u0000\u00022", new Object[]{"bitField0_", "pipeline_", "options_", kl2.f6840a});
        }
        if (iM5079t == 3) {
            return new ll2();
        }
        if (iM5079t == 4) {
            return new jl2(DEFAULT_INSTANCE);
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
        synchronized (ll2.class) {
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
    public final by1 m5101v() {
        by1 by1Var = this.pipeline_;
        return by1Var == null ? by1.m1263u() : by1Var;
    }
}
