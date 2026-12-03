package p000;

/* JADX INFO: loaded from: classes.dex */
public final class am2 extends kw0 {
    public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
    private static final am2 DEFAULT_INSTANCE;
    public static final int FIELD_FILTER_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER = null;
    public static final int UNARY_FILTER_FIELD_NUMBER = 3;
    private int filterTypeCase_ = 0;
    private Object filterType_;

    static {
        am2 am2Var = new am2();
        DEFAULT_INSTANCE = am2Var;
        kw0.m4883q(am2.class, am2Var);
    }

    /* JADX INFO: renamed from: B */
    public static yl2 m289B() {
        return (yl2) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m290t(am2 am2Var, vl2 vl2Var) {
        am2Var.getClass();
        am2Var.filterType_ = vl2Var;
        am2Var.filterTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: u */
    public static void m291u(am2 am2Var, gm2 gm2Var) {
        am2Var.getClass();
        am2Var.filterType_ = gm2Var;
        am2Var.filterTypeCase_ = 3;
    }

    /* JADX INFO: renamed from: v */
    public static void m292v(am2 am2Var, rl2 rl2Var) {
        am2Var.getClass();
        am2Var.filterType_ = rl2Var;
        am2Var.filterTypeCase_ = 1;
    }

    /* JADX INFO: renamed from: x */
    public static am2 m293x() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final gm2 m294A() {
        return this.filterTypeCase_ == 3 ? (gm2) this.filterType_ : gm2.m3427v();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", rl2.class, vl2.class, gm2.class});
        }
        if (iM5079t == 3) {
            return new am2();
        }
        if (iM5079t == 4) {
            return new yl2(DEFAULT_INSTANCE);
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
        synchronized (am2.class) {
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

    /* JADX INFO: renamed from: w */
    public final rl2 m295w() {
        return this.filterTypeCase_ == 1 ? (rl2) this.filterType_ : rl2.m7045v();
    }

    /* JADX INFO: renamed from: y */
    public final vl2 m296y() {
        return this.filterTypeCase_ == 2 ? (vl2) this.filterType_ : vl2.m8003w();
    }

    /* JADX INFO: renamed from: z */
    public final zl2 m297z() {
        int i = this.filterTypeCase_;
        if (i == 0) {
            return zl2.f15599d;
        }
        if (i == 1) {
            return zl2.f15596a;
        }
        if (i == 2) {
            return zl2.f15597b;
        }
        if (i != 3) {
            return null;
        }
        return zl2.f15598c;
    }
}
