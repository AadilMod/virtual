package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class db0 extends kw0 {
    public static final int CREATE_TIME_FIELD_NUMBER = 3;
    private static final db0 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private er2 createTime_;
    private li1 fields_ = li1.f7277b;
    private String name_ = "";
    private er2 updateTime_;

    static {
        db0 db0Var = new db0();
        DEFAULT_INSTANCE = db0Var;
        kw0.m4883q(db0.class, db0Var);
    }

    /* JADX INFO: renamed from: A */
    public static bb0 m2207A() {
        return (bb0) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m2208t(db0 db0Var, String str) {
        db0Var.getClass();
        db0Var.name_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static li1 m2209u(db0 db0Var) {
        li1 li1Var = db0Var.fields_;
        if (!li1Var.f7278a) {
            db0Var.fields_ = li1Var.m5059d();
        }
        return db0Var.fields_;
    }

    /* JADX INFO: renamed from: v */
    public static void m2210v(db0 db0Var, er2 er2Var) {
        db0Var.getClass();
        db0Var.updateTime_ = er2Var;
        db0Var.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: w */
    public static db0 m2211w() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u00022\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "name_", "fields_", cb0.f1638a, "createTime_", "updateTime_"});
        }
        if (iM5079t == 3) {
            return new db0();
        }
        if (iM5079t == 4) {
            return new bb0(DEFAULT_INSTANCE);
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
        synchronized (db0.class) {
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
    public final Map m2212x() {
        return Collections.unmodifiableMap(this.fields_);
    }

    /* JADX INFO: renamed from: y */
    public final String m2213y() {
        return this.name_;
    }

    /* JADX INFO: renamed from: z */
    public final er2 m2214z() {
        er2 er2Var = this.updateTime_;
        return er2Var == null ? er2.m2795v() : er2Var;
    }
}
