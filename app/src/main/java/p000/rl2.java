package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class rl2 extends kw0 {
    private static final rl2 DEFAULT_INSTANCE;
    public static final int FILTERS_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private x61 filters_ = w02.f13670e;
    private int op_;

    static {
        rl2 rl2Var = new rl2();
        DEFAULT_INSTANCE = rl2Var;
        kw0.m4883q(rl2.class, rl2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m7043t(rl2 rl2Var, ql2 ql2Var) {
        rl2Var.getClass();
        rl2Var.op_ = ql2Var.mo928a();
    }

    /* JADX INFO: renamed from: u */
    public static void m7044u(rl2 rl2Var, ArrayList arrayList) {
        x61 x61Var = rl2Var.filters_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            rl2Var.filters_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        AbstractC0783r0.m6879b(arrayList, rl2Var.filters_);
    }

    /* JADX INFO: renamed from: v */
    public static rl2 m7045v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static pl2 m7046y() {
        return (pl2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", am2.class});
        }
        if (iM5079t == 3) {
            return new rl2();
        }
        if (iM5079t == 4) {
            return new pl2(DEFAULT_INSTANCE);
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
        synchronized (rl2.class) {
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
    public final x61 m7047w() {
        return this.filters_;
    }

    /* JADX INFO: renamed from: x */
    public final ql2 m7048x() {
        ql2 ql2Var;
        int i = this.op_;
        if (i == 0) {
            ql2Var = ql2.OPERATOR_UNSPECIFIED;
        } else if (i != 1) {
            ql2Var = i != 2 ? null : ql2.OR;
        } else {
            ql2Var = ql2.AND;
        }
        return ql2Var == null ? ql2.UNRECOGNIZED : ql2Var;
    }
}
