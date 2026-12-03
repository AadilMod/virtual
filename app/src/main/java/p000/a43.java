package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a43 extends kw0 {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final a43 DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private int bitField0_;
    private ty1 currentDocument_;
    private Object operation_;
    private lb0 updateMask_;
    private int operationCase_ = 0;
    private x61 updateTransforms_ = w02.f13670e;

    static {
        a43 a43Var = new a43();
        DEFAULT_INSTANCE = a43Var;
        kw0.m4883q(a43.class, a43Var);
    }

    /* JADX INFO: renamed from: L */
    public static y33 m65L() {
        return (y33) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: M */
    public static y33 m66M(a43 a43Var) {
        gw0 gw0VarM4886g = DEFAULT_INSTANCE.m4886g();
        gw0VarM4886g.m3528e(a43Var);
        return (y33) gw0VarM4886g;
    }

    /* JADX INFO: renamed from: N */
    public static a43 m67N(byte[] bArr) {
        return (a43) kw0.m4881o(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: renamed from: t */
    public static void m68t(a43 a43Var, lb0 lb0Var) {
        a43Var.getClass();
        a43Var.updateMask_ = lb0Var;
        a43Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static void m69u(a43 a43Var, tb0 tb0Var) {
        a43Var.getClass();
        Objects.requireNonNull(tb0Var);
        x61 x61Var = a43Var.updateTransforms_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            a43Var.updateTransforms_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        a43Var.updateTransforms_.add(tb0Var);
    }

    /* JADX INFO: renamed from: v */
    public static void m70v(a43 a43Var, db0 db0Var) {
        a43Var.getClass();
        a43Var.operation_ = db0Var;
        a43Var.operationCase_ = 1;
    }

    /* JADX INFO: renamed from: w */
    public static void m71w(a43 a43Var, ty1 ty1Var) {
        a43Var.getClass();
        a43Var.currentDocument_ = ty1Var;
        a43Var.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: x */
    public static void m72x(a43 a43Var, String str) {
        a43Var.getClass();
        a43Var.operationCase_ = 2;
        a43Var.operation_ = str;
    }

    /* JADX INFO: renamed from: y */
    public static void m73y(a43 a43Var, String str) {
        a43Var.getClass();
        a43Var.operationCase_ = 5;
        a43Var.operation_ = str;
    }

    /* JADX INFO: renamed from: A */
    public final String m74A() {
        return this.operationCase_ == 2 ? (String) this.operation_ : "";
    }

    /* JADX INFO: renamed from: B */
    public final z33 m75B() {
        int i = this.operationCase_;
        if (i == 0) {
            return z33.f15244e;
        }
        if (i == 1) {
            return z33.f15240a;
        }
        if (i == 2) {
            return z33.f15241b;
        }
        if (i == 5) {
            return z33.f15242c;
        }
        if (i != 6) {
            return null;
        }
        return z33.f15243d;
    }

    /* JADX INFO: renamed from: C */
    public final ub0 m76C() {
        return this.operationCase_ == 6 ? (ub0) this.operation_ : ub0.m7674t();
    }

    /* JADX INFO: renamed from: D */
    public final db0 m77D() {
        return this.operationCase_ == 1 ? (db0) this.operation_ : db0.m2211w();
    }

    /* JADX INFO: renamed from: E */
    public final lb0 m78E() {
        lb0 lb0Var = this.updateMask_;
        return lb0Var == null ? lb0.m5007u() : lb0Var;
    }

    /* JADX INFO: renamed from: F */
    public final x61 m79F() {
        return this.updateTransforms_;
    }

    /* JADX INFO: renamed from: G */
    public final String m80G() {
        return this.operationCase_ == 5 ? (String) this.operation_ : "";
    }

    /* JADX INFO: renamed from: H */
    public final boolean m81H() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m82I() {
        return this.operationCase_ == 6;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m83J() {
        return this.operationCase_ == 1;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m84K() {
        return (this.bitField0_ & 1) != 0;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", "bitField0_", db0.class, "updateMask_", "currentDocument_", ub0.class, "updateTransforms_", tb0.class});
        }
        if (iM5079t == 3) {
            return new a43();
        }
        if (iM5079t == 4) {
            return new y33(DEFAULT_INSTANCE);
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
        synchronized (a43.class) {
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

    /* JADX INFO: renamed from: z */
    public final ty1 m85z() {
        ty1 ty1Var = this.currentDocument_;
        return ty1Var == null ? ty1.m7606w() : ty1Var;
    }
}
