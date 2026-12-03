package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vl2 extends kw0 {
    private static final vl2 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 1;
    public static final int OP_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private xl2 field_;
    private int op_;
    private gx2 value_;

    static {
        vl2 vl2Var = new vl2();
        DEFAULT_INSTANCE = vl2Var;
        kw0.m4883q(vl2.class, vl2Var);
    }

    /* JADX INFO: renamed from: A */
    public static tl2 m7999A() {
        return (tl2) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m8000t(vl2 vl2Var, xl2 xl2Var) {
        vl2Var.getClass();
        vl2Var.field_ = xl2Var;
        vl2Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static void m8001u(vl2 vl2Var, ul2 ul2Var) {
        vl2Var.getClass();
        vl2Var.op_ = ul2Var.mo928a();
    }

    /* JADX INFO: renamed from: v */
    public static void m8002v(vl2 vl2Var, gx2 gx2Var) {
        vl2Var.getClass();
        Objects.requireNonNull(gx2Var);
        vl2Var.value_ = gx2Var;
        vl2Var.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: w */
    public static vl2 m8003w() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
        }
        if (iM5079t == 3) {
            return new vl2();
        }
        if (iM5079t == 4) {
            return new tl2(DEFAULT_INSTANCE);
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
        synchronized (vl2.class) {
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
    public final xl2 m8004x() {
        xl2 xl2Var = this.field_;
        return xl2Var == null ? xl2.m8612u() : xl2Var;
    }

    /* JADX INFO: renamed from: y */
    public final ul2 m8005y() {
        ul2 ul2Var;
        switch (this.op_) {
            case 0:
                ul2Var = ul2.OPERATOR_UNSPECIFIED;
                break;
            case 1:
                ul2Var = ul2.LESS_THAN;
                break;
            case 2:
                ul2Var = ul2.LESS_THAN_OR_EQUAL;
                break;
            case 3:
                ul2Var = ul2.GREATER_THAN;
                break;
            case 4:
                ul2Var = ul2.GREATER_THAN_OR_EQUAL;
                break;
            case 5:
                ul2Var = ul2.EQUAL;
                break;
            case 6:
                ul2Var = ul2.NOT_EQUAL;
                break;
            case 7:
                ul2Var = ul2.ARRAY_CONTAINS;
                break;
            case 8:
                ul2Var = ul2.IN;
                break;
            case 9:
                ul2Var = ul2.ARRAY_CONTAINS_ANY;
                break;
            case 10:
                ul2Var = ul2.NOT_IN;
                break;
            default:
                ul2Var = null;
                break;
        }
        return ul2Var == null ? ul2.UNRECOGNIZED : ul2Var;
    }

    /* JADX INFO: renamed from: z */
    public final gx2 m8006z() {
        gx2 gx2Var = this.value_;
        return gx2Var == null ? gx2.m3538J() : gx2Var;
    }
}
