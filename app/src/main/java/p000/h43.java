package p000;

/* JADX INFO: loaded from: classes.dex */
public final class h43 extends kw0 {
    private static final h43 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int TRANSFORM_RESULTS_FIELD_NUMBER = 2;
    public static final int UPDATE_TIME_FIELD_NUMBER = 1;
    private int bitField0_;
    private x61 transformResults_ = w02.f13670e;
    private er2 updateTime_;

    static {
        h43 h43Var = new h43();
        DEFAULT_INSTANCE = h43Var;
        kw0.m4883q(h43.class, h43Var);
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "updateTime_", "transformResults_", gx2.class});
        }
        if (iM5079t == 3) {
            return new h43();
        }
        if (iM5079t == 4) {
            return new ep2(DEFAULT_INSTANCE);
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
        synchronized (h43.class) {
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
    public final gx2 m3608t(int i) {
        return (gx2) this.transformResults_.get(i);
    }

    /* JADX INFO: renamed from: u */
    public final int m3609u() {
        return this.transformResults_.size();
    }

    /* JADX INFO: renamed from: v */
    public final er2 m3610v() {
        er2 er2Var = this.updateTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }
}
