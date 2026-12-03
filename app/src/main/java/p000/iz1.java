package p000;

/* JADX INFO: loaded from: classes.dex */
public final class iz1 extends lw0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final iz1 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile dw1 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        iz1 iz1Var = new iz1();
        DEFAULT_INSTANCE = iz1Var;
        lw0.m5192j(iz1.class, iz1Var);
    }

    /* JADX INFO: renamed from: D */
    public static hz1 m4281D() {
        return (hz1) ((hw0) DEFAULT_INSTANCE.mo2870c(5));
    }

    /* JADX INFO: renamed from: l */
    public static void m4282l(iz1 iz1Var, long j) {
        iz1Var.valueCase_ = 4;
        iz1Var.value_ = Long.valueOf(j);
    }

    /* JADX INFO: renamed from: m */
    public static void m4283m(iz1 iz1Var, String str) {
        iz1Var.getClass();
        iz1Var.valueCase_ = 5;
        iz1Var.value_ = str;
    }

    /* JADX INFO: renamed from: n */
    public static void m4284n(iz1 iz1Var, gz1 gz1Var) {
        iz1Var.getClass();
        iz1Var.value_ = gz1Var;
        iz1Var.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: o */
    public static void m4285o(iz1 iz1Var, double d) {
        iz1Var.valueCase_ = 7;
        iz1Var.value_ = Double.valueOf(d);
    }

    /* JADX INFO: renamed from: p */
    public static void m4286p(iz1 iz1Var, C0022al c0022al) {
        iz1Var.getClass();
        iz1Var.valueCase_ = 8;
        iz1Var.value_ = c0022al;
    }

    /* JADX INFO: renamed from: q */
    public static void m4287q(iz1 iz1Var, boolean z) {
        iz1Var.valueCase_ = 1;
        iz1Var.value_ = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: r */
    public static void m4288r(iz1 iz1Var, float f) {
        iz1Var.valueCase_ = 2;
        iz1Var.value_ = Float.valueOf(f);
    }

    /* JADX INFO: renamed from: s */
    public static void m4289s(iz1 iz1Var, int i) {
        iz1Var.valueCase_ = 3;
        iz1Var.value_ = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: v */
    public static iz1 m4290v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final String m4291A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: B */
    public final gz1 m4292B() {
        return this.valueCase_ == 6 ? (gz1) this.value_ : gz1.m3584m();
    }

    /* JADX INFO: renamed from: C */
    public final int m4293C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // p000.lw0
    /* JADX INFO: renamed from: c */
    public final Object mo2870c(int i) {
        dw1 jw0Var;
        switch (li2.m5079t(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f42(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", gz1.class});
            case 3:
                return new iz1();
            case 4:
                return new hz1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                dw1 dw1Var = PARSER;
                if (dw1Var != null) {
                    return dw1Var;
                }
                synchronized (iz1.class) {
                    try {
                        jw0Var = PARSER;
                        if (jw0Var == null) {
                            jw0Var = new jw0();
                            PARSER = jw0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return jw0Var;
            default:
                pt1.m6570b();
                return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4294t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final C0022al m4295u() {
        return this.valueCase_ == 8 ? (C0022al) this.value_ : C0022al.f316c;
    }

    /* JADX INFO: renamed from: w */
    public final double m4296w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public final float m4297x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: y */
    public final int m4298y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public final long m4299z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
