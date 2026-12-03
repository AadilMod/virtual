package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hm2 extends kw0 {
    private static final hm2 DEFAULT_INSTANCE;
    public static final int END_AT_FIELD_NUMBER = 8;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int LIMIT_FIELD_NUMBER = 5;
    public static final int OFFSET_FIELD_NUMBER = 6;
    public static final int ORDER_BY_FIELD_NUMBER = 4;
    private static volatile bw1 PARSER = null;
    public static final int SELECT_FIELD_NUMBER = 1;
    public static final int START_AT_FIELD_NUMBER = 7;
    public static final int WHERE_FIELD_NUMBER = 3;
    private int bitField0_;
    private a10 endAt_;
    private x61 from_;
    private m61 limit_;
    private int offset_;
    private x61 orderBy_;
    private dm2 select_;
    private a10 startAt_;
    private am2 where_;

    static {
        hm2 hm2Var = new hm2();
        DEFAULT_INSTANCE = hm2Var;
        kw0.m4883q(hm2.class, hm2Var);
    }

    public hm2() {
        w02 w02Var = w02.f13670e;
        this.from_ = w02Var;
        this.orderBy_ = w02Var;
    }

    /* JADX INFO: renamed from: M */
    public static ml2 m3770M() {
        return (ml2) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m3771t(hm2 hm2Var, ol2 ol2Var) {
        hm2Var.getClass();
        x61 x61Var = hm2Var.from_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            hm2Var.from_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        hm2Var.from_.add(ol2Var);
    }

    /* JADX INFO: renamed from: u */
    public static void m3772u(hm2 hm2Var, am2 am2Var) {
        hm2Var.getClass();
        Objects.requireNonNull(am2Var);
        hm2Var.where_ = am2Var;
        hm2Var.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: v */
    public static void m3773v(hm2 hm2Var, cm2 cm2Var) {
        hm2Var.getClass();
        x61 x61Var = hm2Var.orderBy_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            hm2Var.orderBy_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        hm2Var.orderBy_.add(cm2Var);
    }

    /* JADX INFO: renamed from: w */
    public static void m3774w(hm2 hm2Var, a10 a10Var) {
        hm2Var.getClass();
        hm2Var.startAt_ = a10Var;
        hm2Var.bitField0_ |= 4;
    }

    /* JADX INFO: renamed from: x */
    public static void m3775x(hm2 hm2Var, a10 a10Var) {
        hm2Var.getClass();
        hm2Var.endAt_ = a10Var;
        hm2Var.bitField0_ |= 8;
    }

    /* JADX INFO: renamed from: y */
    public static void m3776y(hm2 hm2Var, m61 m61Var) {
        hm2Var.getClass();
        hm2Var.limit_ = m61Var;
        hm2Var.bitField0_ |= 16;
    }

    /* JADX INFO: renamed from: z */
    public static hm2 m3777z() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final a10 m3778A() {
        a10 a10Var = this.endAt_;
        return a10Var == null ? a10.m2w() : a10Var;
    }

    /* JADX INFO: renamed from: B */
    public final ol2 m3779B() {
        return (ol2) this.from_.get(0);
    }

    /* JADX INFO: renamed from: C */
    public final int m3780C() {
        return this.from_.size();
    }

    /* JADX INFO: renamed from: D */
    public final m61 m3781D() {
        m61 m61Var = this.limit_;
        return m61Var == null ? m61.m5256u() : m61Var;
    }

    /* JADX INFO: renamed from: E */
    public final cm2 m3782E(int i) {
        return (cm2) this.orderBy_.get(i);
    }

    /* JADX INFO: renamed from: F */
    public final int m3783F() {
        return this.orderBy_.size();
    }

    /* JADX INFO: renamed from: G */
    public final a10 m3784G() {
        a10 a10Var = this.startAt_;
        return a10Var == null ? a10.m2w() : a10Var;
    }

    /* JADX INFO: renamed from: H */
    public final am2 m3785H() {
        am2 am2Var = this.where_;
        return am2Var == null ? am2.m293x() : am2Var;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m3786I() {
        return (this.bitField0_ & 8) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m3787J() {
        return (this.bitField0_ & 16) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m3788K() {
        return (this.bitField0_ & 4) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m3789L() {
        return (this.bitField0_ & 2) != 0;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b\u0005ဉ\u0004\u0006\u0004\u0007ဉ\u0002\bဉ\u0003", new Object[]{"bitField0_", "select_", "from_", ol2.class, "where_", "orderBy_", cm2.class, "limit_", "offset_", "startAt_", "endAt_"});
        }
        if (iM5079t == 3) {
            return new hm2();
        }
        if (iM5079t == 4) {
            return new ml2(DEFAULT_INSTANCE);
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
        synchronized (hm2.class) {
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
}
