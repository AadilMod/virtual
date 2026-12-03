package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class gx2 extends kw0 {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final gx2 DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int FIELD_REFERENCE_VALUE_FIELD_NUMBER = 19;
    public static final int FUNCTION_VALUE_FIELD_NUMBER = 20;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile bw1 PARSER = null;
    public static final int PIPELINE_VALUE_FIELD_NUMBER = 21;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    public static final int VARIABLE_REFERENCE_VALUE_FIELD_NUMBER = 22;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    static {
        gx2 gx2Var = new gx2();
        DEFAULT_INSTANCE = gx2Var;
        kw0.m4883q(gx2.class, gx2Var);
    }

    /* JADX INFO: renamed from: A */
    public static void m3532A(gx2 gx2Var) {
        gx2Var.getClass();
        gx2Var.valueType_ = Integer.valueOf(ps1.NULL_VALUE.mo928a());
        gx2Var.valueTypeCase_ = 11;
    }

    /* JADX INFO: renamed from: B */
    public static void m3533B(gx2 gx2Var, String str) {
        gx2Var.getClass();
        gx2Var.valueTypeCase_ = 19;
        gx2Var.valueType_ = str;
    }

    /* JADX INFO: renamed from: C */
    public static void m3534C(fu0 fu0Var, gx2 gx2Var) {
        gx2Var.getClass();
        gx2Var.valueType_ = fu0Var;
        gx2Var.valueTypeCase_ = 20;
    }

    /* JADX INFO: renamed from: D */
    public static void m3535D(gx2 gx2Var, boolean z) {
        gx2Var.valueTypeCase_ = 1;
        gx2Var.valueType_ = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: E */
    public static void m3536E(gx2 gx2Var, long j) {
        gx2Var.valueTypeCase_ = 2;
        gx2Var.valueType_ = Long.valueOf(j);
    }

    /* JADX INFO: renamed from: F */
    public static void m3537F(gx2 gx2Var, double d) {
        gx2Var.valueTypeCase_ = 3;
        gx2Var.valueType_ = Double.valueOf(d);
    }

    /* JADX INFO: renamed from: J */
    public static gx2 m3538J() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: b0 */
    public static fx2 m3539b0() {
        return (fx2) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m3540t(gx2 gx2Var, er2 er2Var) {
        gx2Var.getClass();
        gx2Var.valueType_ = er2Var;
        gx2Var.valueTypeCase_ = 10;
    }

    /* JADX INFO: renamed from: u */
    public static void m3541u(gx2 gx2Var, String str) {
        gx2Var.getClass();
        Objects.requireNonNull(str);
        gx2Var.valueTypeCase_ = 17;
        gx2Var.valueType_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static void m3542v(gx2 gx2Var, AbstractC0074bl abstractC0074bl) {
        gx2Var.getClass();
        Objects.requireNonNull(abstractC0074bl);
        gx2Var.valueTypeCase_ = 18;
        gx2Var.valueType_ = abstractC0074bl;
    }

    /* JADX INFO: renamed from: w */
    public static void m3543w(gx2 gx2Var, String str) {
        gx2Var.getClass();
        gx2Var.valueTypeCase_ = 5;
        gx2Var.valueType_ = str;
    }

    /* JADX INFO: renamed from: x */
    public static void m3544x(gx2 gx2Var, bb1 bb1Var) {
        gx2Var.getClass();
        gx2Var.valueType_ = bb1Var;
        gx2Var.valueTypeCase_ = 8;
    }

    /* JADX INFO: renamed from: y */
    public static void m3545y(C0306eb c0306eb, gx2 gx2Var) {
        gx2Var.getClass();
        Objects.requireNonNull(c0306eb);
        gx2Var.valueType_ = c0306eb;
        gx2Var.valueTypeCase_ = 9;
    }

    /* JADX INFO: renamed from: z */
    public static void m3546z(gx2 gx2Var, ri1 ri1Var) {
        gx2Var.getClass();
        Objects.requireNonNull(ri1Var);
        gx2Var.valueType_ = ri1Var;
        gx2Var.valueTypeCase_ = 6;
    }

    /* JADX INFO: renamed from: G */
    public final C0306eb m3547G() {
        return this.valueTypeCase_ == 9 ? (C0306eb) this.valueType_ : C0306eb.m2632x();
    }

    /* JADX INFO: renamed from: H */
    public final boolean m3548H() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public final AbstractC0074bl m3549I() {
        return this.valueTypeCase_ == 18 ? (AbstractC0074bl) this.valueType_ : AbstractC0074bl.f1327b;
    }

    /* JADX INFO: renamed from: K */
    public final double m3550K() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: L */
    public final String m3551L() {
        return this.valueTypeCase_ == 19 ? (String) this.valueType_ : "";
    }

    /* JADX INFO: renamed from: M */
    public final fu0 m3552M() {
        return this.valueTypeCase_ == 20 ? (fu0) this.valueType_ : fu0.m3153x();
    }

    /* JADX INFO: renamed from: N */
    public final bb1 m3553N() {
        return this.valueTypeCase_ == 8 ? (bb1) this.valueType_ : bb1.m1006v();
    }

    /* JADX INFO: renamed from: O */
    public final long m3554O() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: P */
    public final ri1 m3555P() {
        return this.valueTypeCase_ == 6 ? (ri1) this.valueType_ : ri1.m7001u();
    }

    /* JADX INFO: renamed from: Q */
    public final String m3556Q() {
        return this.valueTypeCase_ == 5 ? (String) this.valueType_ : "";
    }

    /* JADX INFO: renamed from: R */
    public final String m3557R() {
        return this.valueTypeCase_ == 17 ? (String) this.valueType_ : "";
    }

    /* JADX INFO: renamed from: S */
    public final er2 m3558S() {
        return this.valueTypeCase_ == 10 ? (er2) this.valueType_ : er2.m2795v();
    }

    /* JADX INFO: renamed from: T */
    public final int m3559T() {
        int i = this.valueTypeCase_;
        if (i == 0) {
            return 16;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 5) {
            return 8;
        }
        if (i == 6) {
            return 11;
        }
        switch (i) {
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 5;
            case 11:
                return 1;
            default:
                switch (i) {
                    case STRING_VALUE_FIELD_NUMBER /* 17 */:
                        return 6;
                    case BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        return 7;
                    case FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        return 12;
                    case FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        return 14;
                    case PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        return 15;
                    case VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                        return 13;
                    default:
                        return 0;
                }
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m3560U() {
        return this.valueTypeCase_ == 9;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m3561V() {
        return this.valueTypeCase_ == 3;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m3562W() {
        return this.valueTypeCase_ == 2;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m3563X() {
        return this.valueTypeCase_ == 6;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m3564Y() {
        return this.valueTypeCase_ == 11;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m3565Z() {
        return this.valueTypeCase_ == 5;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m3566a0() {
        return this.valueTypeCase_ == 17;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u000f\u0001\u0000\u0001\u0016\u000f\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000\u0013Ȼ\u0000\u0014<\u0000\u0015<\u0000\u0016Ȼ\u0000", new Object[]{"valueType_", "valueTypeCase_", ri1.class, bb1.class, C0306eb.class, er2.class, fu0.class, by1.class});
        }
        if (iM5079t == 3) {
            return new gx2();
        }
        if (iM5079t == 4) {
            return new fx2(DEFAULT_INSTANCE);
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
        synchronized (gx2.class) {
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
