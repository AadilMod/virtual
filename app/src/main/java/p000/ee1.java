package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ee1 extends kw0 {
    public static final int ADD_TARGET_FIELD_NUMBER = 2;
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final ee1 DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 4;
    private static volatile bw1 PARSER = null;
    public static final int REMOVE_TARGET_FIELD_NUMBER = 3;
    private Object targetChange_;
    private int targetChangeCase_ = 0;
    private li1 labels_ = li1.f7277b;
    private String database_ = "";

    static {
        ee1 ee1Var = new ee1();
        DEFAULT_INSTANCE = ee1Var;
        kw0.m4883q(ee1.class, ee1Var);
    }

    /* JADX INFO: renamed from: t */
    public static li1 m2682t(ee1 ee1Var) {
        li1 li1Var = ee1Var.labels_;
        if (!li1Var.f7278a) {
            ee1Var.labels_ = li1Var.m5059d();
        }
        return ee1Var.labels_;
    }

    /* JADX INFO: renamed from: u */
    public static void m2683u(ee1 ee1Var, String str) {
        ee1Var.getClass();
        Objects.requireNonNull(str);
        ee1Var.database_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static void m2684v(ee1 ee1Var, cp2 cp2Var) {
        ee1Var.getClass();
        ee1Var.targetChange_ = cp2Var;
        ee1Var.targetChangeCase_ = 2;
    }

    /* JADX INFO: renamed from: w */
    public static void m2685w(ee1 ee1Var, int i) {
        ee1Var.targetChangeCase_ = 3;
        ee1Var.targetChange_ = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: x */
    public static ee1 m2686x() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static ce1 m2687y() {
        return (ce1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002<\u0000\u00037\u0000\u00042", new Object[]{"targetChange_", "targetChangeCase_", "database_", cp2.class, "labels_", de1.f2963a});
        }
        if (iM5079t == 3) {
            return new ee1();
        }
        if (iM5079t == 4) {
            return new ce1(DEFAULT_INSTANCE);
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
        synchronized (ee1.class) {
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
