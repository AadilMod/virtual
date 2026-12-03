package p000;

/* JADX INFO: renamed from: ei */
/* JADX INFO: loaded from: classes.dex */
public final class C0313ei extends kw0 {
    public static final int BITMAP_FIELD_NUMBER = 1;
    private static final C0313ei DEFAULT_INSTANCE;
    public static final int PADDING_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private AbstractC0074bl bitmap_ = AbstractC0074bl.f1327b;
    private int padding_;

    static {
        C0313ei c0313ei = new C0313ei();
        DEFAULT_INSTANCE = c0313ei;
        kw0.m4883q(C0313ei.class, c0313ei);
    }

    /* JADX INFO: renamed from: u */
    public static C0313ei m2729u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u0004", new Object[]{"bitmap_", "padding_"});
        }
        if (iM5079t == 3) {
            return new C0313ei();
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
        synchronized (C0313ei.class) {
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
    public final AbstractC0074bl m2730t() {
        return this.bitmap_;
    }

    /* JADX INFO: renamed from: v */
    public final int m2731v() {
        return this.padding_;
    }
}
