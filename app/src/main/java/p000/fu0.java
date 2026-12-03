package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fu0 extends kw0 {
    public static final int ARGS_FIELD_NUMBER = 2;
    private static final fu0 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile bw1 PARSER;
    private li1 options_ = li1.f7277b;
    private String name_ = "";
    private x61 args_ = w02.f13670e;

    static {
        fu0 fu0Var = new fu0();
        DEFAULT_INSTANCE = fu0Var;
        kw0.m4883q(fu0.class, fu0Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m3150t(fu0 fu0Var, String str) {
        fu0Var.getClass();
        Objects.requireNonNull(str);
        fu0Var.name_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static li1 m3151u(fu0 fu0Var) {
        li1 li1Var = fu0Var.options_;
        if (!li1Var.f7278a) {
            fu0Var.options_ = li1Var.m5059d();
        }
        return fu0Var.options_;
    }

    /* JADX INFO: renamed from: v */
    public static void m3152v(fu0 fu0Var, gx2 gx2Var) {
        fu0Var.getClass();
        Objects.requireNonNull(gx2Var);
        x61 x61Var = fu0Var.args_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            fu0Var.args_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        fu0Var.args_.add(gx2Var);
    }

    /* JADX INFO: renamed from: x */
    public static fu0 m3153x() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: z */
    public static rt0 m3154z() {
        return (rt0) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0001\u0000\u0001Ȉ\u0002\u001b\u00032", new Object[]{"name_", "args_", gx2.class, "options_", st0.f12110a});
        }
        if (iM5079t == 3) {
            return new fu0();
        }
        if (iM5079t == 4) {
            return new rt0(DEFAULT_INSTANCE);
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
        synchronized (fu0.class) {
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
    public final x61 m3155w() {
        return this.args_;
    }

    /* JADX INFO: renamed from: y */
    public final String m3156y() {
        return this.name_;
    }
}
