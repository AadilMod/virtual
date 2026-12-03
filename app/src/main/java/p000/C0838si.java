package p000;

/* JADX INFO: renamed from: si */
/* JADX INFO: loaded from: classes.dex */
public final class C0838si extends kw0 {
    public static final int BITS_FIELD_NUMBER = 1;
    private static final C0838si DEFAULT_INSTANCE;
    public static final int HASH_COUNT_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private int bitField0_;
    private C0313ei bits_;
    private int hashCount_;

    static {
        C0838si c0838si = new C0838si();
        DEFAULT_INSTANCE = c0838si;
        kw0.m4883q(C0838si.class, c0838si);
    }

    /* JADX INFO: renamed from: u */
    public static C0838si m7288u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "bits_", "hashCount_"});
        }
        if (iM5079t == 3) {
            return new C0838si();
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
        synchronized (C0838si.class) {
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
    public final C0313ei m7289t() {
        C0313ei c0313ei = this.bits_;
        return c0313ei == null ? C0313ei.m2729u() : c0313ei;
    }

    /* JADX INFO: renamed from: v */
    public final int m7290v() {
        return this.hashCount_;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m7291w() {
        return (this.bitField0_ & 1) != 0;
    }
}
