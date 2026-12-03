package p000;

/* JADX INFO: loaded from: classes.dex */
public final class c43 extends kw0 {
    public static final int BASE_WRITES_FIELD_NUMBER = 4;
    public static final int BATCH_ID_FIELD_NUMBER = 1;
    private static final c43 DEFAULT_INSTANCE;
    public static final int LOCAL_WRITE_TIME_FIELD_NUMBER = 3;
    private static volatile bw1 PARSER = null;
    public static final int WRITES_FIELD_NUMBER = 2;
    private x61 baseWrites_;
    private int batchId_;
    private int bitField0_;
    private er2 localWriteTime_;
    private x61 writes_;

    static {
        c43 c43Var = new c43();
        DEFAULT_INSTANCE = c43Var;
        kw0.m4883q(c43.class, c43Var);
    }

    public c43() {
        w02 w02Var = w02.f13670e;
        this.writes_ = w02Var;
        this.baseWrites_ = w02Var;
    }

    /* JADX INFO: renamed from: D */
    public static b43 m1292D() {
        return (b43) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: E */
    public static c43 m1293E(AbstractC0074bl abstractC0074bl) throws f81 {
        c43 c43Var = DEFAULT_INSTANCE;
        qi0 qi0VarM6773a = qi0.m6773a();
        AbstractC0044as abstractC0044asMo1083D = abstractC0074bl.mo1083D();
        kw0 kw0VarM4882p = kw0.m4882p(c43Var, abstractC0044asMo1083D, qi0VarM6773a);
        abstractC0044asMo1083D.mo629d(0);
        kw0.m4877f(kw0VarM4882p);
        kw0.m4877f(kw0VarM4882p);
        return (c43) kw0VarM4882p;
    }

    /* JADX INFO: renamed from: F */
    public static c43 m1294F(byte[] bArr) {
        return (c43) kw0.m4881o(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: renamed from: t */
    public static void m1295t(c43 c43Var, int i) {
        c43Var.batchId_ = i;
    }

    /* JADX INFO: renamed from: u */
    public static void m1296u(c43 c43Var, a43 a43Var) {
        c43Var.getClass();
        x61 x61Var = c43Var.baseWrites_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            c43Var.baseWrites_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        c43Var.baseWrites_.add(a43Var);
    }

    /* JADX INFO: renamed from: v */
    public static void m1297v(c43 c43Var, a43 a43Var) {
        c43Var.getClass();
        x61 x61Var = c43Var.writes_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            c43Var.writes_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        c43Var.writes_.add(a43Var);
    }

    /* JADX INFO: renamed from: w */
    public static void m1298w(c43 c43Var, er2 er2Var) {
        c43Var.getClass();
        c43Var.localWriteTime_ = er2Var;
        c43Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: A */
    public final er2 m1299A() {
        er2 er2Var = this.localWriteTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }

    /* JADX INFO: renamed from: B */
    public final a43 m1300B(int i) {
        return (a43) this.writes_.get(i);
    }

    /* JADX INFO: renamed from: C */
    public final int m1301C() {
        return this.writes_.size();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003ဉ\u0000\u0004\u001b", new Object[]{"bitField0_", "batchId_", "writes_", a43.class, "localWriteTime_", "baseWrites_", a43.class});
        }
        if (iM5079t == 3) {
            return new c43();
        }
        if (iM5079t == 4) {
            return new b43(DEFAULT_INSTANCE);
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
        synchronized (c43.class) {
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
    public final a43 m1302x(int i) {
        return (a43) this.baseWrites_.get(i);
    }

    /* JADX INFO: renamed from: y */
    public final int m1303y() {
        return this.baseWrites_.size();
    }

    /* JADX INFO: renamed from: z */
    public final int m1304z() {
        return this.batchId_;
    }
}
