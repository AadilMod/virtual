package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ay1 extends kw0 {
    public static final int ARGS_FIELD_NUMBER = 2;
    private static final ay1 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile bw1 PARSER;
    private li1 options_ = li1.f7277b;
    private String name_ = "";
    private x61 args_ = w02.f13670e;

    static {
        ay1 ay1Var = new ay1();
        DEFAULT_INSTANCE = ay1Var;
        kw0.m4883q(ay1.class, ay1Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m787t(ay1 ay1Var, String str) {
        ay1Var.getClass();
        ay1Var.name_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static li1 m788u(ay1 ay1Var) {
        li1 li1Var = ay1Var.options_;
        if (!li1Var.f7278a) {
            ay1Var.options_ = li1Var.m5059d();
        }
        return ay1Var.options_;
    }

    /* JADX INFO: renamed from: v */
    public static void m789v(ay1 ay1Var, gx2 gx2Var) {
        ay1Var.getClass();
        Objects.requireNonNull(gx2Var);
        x61 x61Var = ay1Var.args_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            ay1Var.args_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        ay1Var.args_.add(gx2Var);
    }

    /* JADX INFO: renamed from: y */
    public static yx1 m790y() {
        return (yx1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0001\u0000\u0001Ȉ\u0002\u001b\u00032", new Object[]{"name_", "args_", gx2.class, "options_", zx1.f15767a});
        }
        if (iM5079t == 3) {
            return new ay1();
        }
        if (iM5079t == 4) {
            return new yx1(DEFAULT_INSTANCE);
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
        synchronized (ay1.class) {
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

    /* JADX INFO: renamed from: w */
    public final x61 m791w() {
        return this.args_;
    }

    /* JADX INFO: renamed from: x */
    public final String m792x() {
        return this.name_;
    }
}
