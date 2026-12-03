package p000;

/* JADX INFO: loaded from: classes.dex */
public final class x32 extends kw0 {
    private static final x32 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int START_TIME_EPOCH_FIELD_NUMBER = 2;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long startTimeEpoch_;
    private long value_;

    static {
        x32 x32Var = new x32();
        DEFAULT_INSTANCE = x32Var;
        kw0.m4883q(x32.class, x32Var);
    }

    /* JADX INFO: renamed from: A */
    public static w32 m8463A(x32 x32Var) {
        gw0 gw0VarM4886g = DEFAULT_INSTANCE.m4886g();
        gw0VarM4886g.m3528e(x32Var);
        return (w32) gw0VarM4886g;
    }

    /* JADX INFO: renamed from: t */
    public static void m8464t(x32 x32Var, long j) {
        x32Var.value_ = j;
    }

    /* JADX INFO: renamed from: u */
    public static void m8465u(x32 x32Var) {
        x32Var.value_ = 0L;
    }

    /* JADX INFO: renamed from: v */
    public static void m8466v(x32 x32Var, long j) {
        x32Var.startTimeEpoch_ = j;
    }

    /* JADX INFO: renamed from: w */
    public static x32 m8467w() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: z */
    public static w32 m8468z() {
        return (w32) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002", new Object[]{"value_", "startTimeEpoch_"});
        }
        if (iM5079t == 3) {
            return new x32();
        }
        if (iM5079t == 4) {
            return new w32(DEFAULT_INSTANCE);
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
        synchronized (x32.class) {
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

    /* JADX INFO: renamed from: x */
    public final long m8469x() {
        return this.startTimeEpoch_;
    }

    /* JADX INFO: renamed from: y */
    public final long m8470y() {
        return this.value_;
    }
}
