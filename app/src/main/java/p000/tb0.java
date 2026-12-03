package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class tb0 extends kw0 {
    public static final int APPEND_MISSING_ELEMENTS_FIELD_NUMBER = 6;
    private static final tb0 DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int INCREMENT_FIELD_NUMBER = 3;
    public static final int MAXIMUM_FIELD_NUMBER = 4;
    public static final int MINIMUM_FIELD_NUMBER = 5;
    private static volatile bw1 PARSER = null;
    public static final int REMOVE_ALL_FROM_ARRAY_FIELD_NUMBER = 7;
    public static final int SET_TO_SERVER_VALUE_FIELD_NUMBER = 2;
    private Object transformType_;
    private int transformTypeCase_ = 0;
    private String fieldPath_ = "";

    static {
        tb0 tb0Var = new tb0();
        DEFAULT_INSTANCE = tb0Var;
        kw0.m4883q(tb0.class, tb0Var);
    }

    /* JADX INFO: renamed from: I */
    public static rb0 m7472I() {
        return (rb0) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m7473t(tb0 tb0Var, gx2 gx2Var) {
        tb0Var.getClass();
        Objects.requireNonNull(gx2Var);
        tb0Var.transformType_ = gx2Var;
        tb0Var.transformTypeCase_ = 4;
    }

    /* JADX INFO: renamed from: u */
    public static void m7474u(tb0 tb0Var, gx2 gx2Var) {
        tb0Var.getClass();
        Objects.requireNonNull(gx2Var);
        tb0Var.transformType_ = gx2Var;
        tb0Var.transformTypeCase_ = 5;
    }

    /* JADX INFO: renamed from: v */
    public static void m7475v(tb0 tb0Var, C0306eb c0306eb) {
        tb0Var.getClass();
        tb0Var.transformType_ = c0306eb;
        tb0Var.transformTypeCase_ = 6;
    }

    /* JADX INFO: renamed from: w */
    public static void m7476w(tb0 tb0Var, String str) {
        tb0Var.getClass();
        tb0Var.fieldPath_ = str;
    }

    /* JADX INFO: renamed from: x */
    public static void m7477x(tb0 tb0Var, C0306eb c0306eb) {
        tb0Var.getClass();
        tb0Var.transformType_ = c0306eb;
        tb0Var.transformTypeCase_ = 7;
    }

    /* JADX INFO: renamed from: y */
    public static void m7478y(tb0 tb0Var) {
        tb0Var.getClass();
        tb0Var.transformType_ = Integer.valueOf(sb0.REQUEST_TIME.mo928a());
        tb0Var.transformTypeCase_ = 2;
    }

    /* JADX INFO: renamed from: z */
    public static void m7479z(tb0 tb0Var, gx2 gx2Var) {
        tb0Var.getClass();
        Objects.requireNonNull(gx2Var);
        tb0Var.transformType_ = gx2Var;
        tb0Var.transformTypeCase_ = 3;
    }

    /* JADX INFO: renamed from: A */
    public final C0306eb m7480A() {
        return this.transformTypeCase_ == 6 ? (C0306eb) this.transformType_ : C0306eb.m2632x();
    }

    /* JADX INFO: renamed from: B */
    public final String m7481B() {
        return this.fieldPath_;
    }

    /* JADX INFO: renamed from: C */
    public final gx2 m7482C() {
        return this.transformTypeCase_ == 3 ? (gx2) this.transformType_ : gx2.m3538J();
    }

    /* JADX INFO: renamed from: D */
    public final gx2 m7483D() {
        return this.transformTypeCase_ == 4 ? (gx2) this.transformType_ : gx2.m3538J();
    }

    /* JADX INFO: renamed from: E */
    public final gx2 m7484E() {
        return this.transformTypeCase_ == 5 ? (gx2) this.transformType_ : gx2.m3538J();
    }

    /* JADX INFO: renamed from: F */
    public final C0306eb m7485F() {
        return this.transformTypeCase_ == 7 ? (C0306eb) this.transformType_ : C0306eb.m2632x();
    }

    /* JADX INFO: renamed from: G */
    public final sb0 m7486G() {
        int i = this.transformTypeCase_;
        sb0 sb0Var = sb0.SERVER_VALUE_UNSPECIFIED;
        if (i == 2) {
            int iIntValue = ((Integer) this.transformType_).intValue();
            if (iIntValue != 0) {
                sb0Var = iIntValue != 1 ? null : sb0.REQUEST_TIME;
            }
            if (sb0Var == null) {
                return sb0.UNRECOGNIZED;
            }
        }
        return sb0Var;
    }

    /* JADX INFO: renamed from: H */
    public final int m7487H() {
        int i = this.transformTypeCase_;
        if (i == 0) {
            return 7;
        }
        switch (i) {
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            default:
                return 0;
        }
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"transformType_", "transformTypeCase_", "fieldPath_", gx2.class, gx2.class, gx2.class, C0306eb.class, C0306eb.class});
        }
        if (iM5079t == 3) {
            return new tb0();
        }
        if (iM5079t == 4) {
            return new rb0(DEFAULT_INSTANCE);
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
        synchronized (tb0.class) {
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
