package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ei0 extends kw0 {
    public static final int COUNT_FIELD_NUMBER = 2;
    private static final ei0 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    public static final int UNCHANGED_NAMES_FIELD_NUMBER = 3;
    private int bitField0_;
    private int count_;
    private int targetId_;
    private C0838si unchangedNames_;

    static {
        ei0 ei0Var = new ei0();
        DEFAULT_INSTANCE = ei0Var;
        kw0.m4883q(ei0.class, ei0Var);
    }

    /* JADX INFO: renamed from: u */
    public static ei0 m2732u() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "targetId_", "count_", "unchangedNames_"});
        }
        if (iM5079t == 3) {
            return new ei0();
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
        synchronized (ei0.class) {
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
    public final int m2733t() {
        return this.count_;
    }

    /* JADX INFO: renamed from: v */
    public final int m2734v() {
        return this.targetId_;
    }

    /* JADX INFO: renamed from: w */
    public final C0838si m2735w() {
        C0838si c0838si = this.unchangedNames_;
        return c0838si == null ? C0838si.m7288u() : c0838si;
    }
}
