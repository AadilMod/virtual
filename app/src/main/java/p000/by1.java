package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class by1 extends kw0 {
    private static final by1 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int STAGES_FIELD_NUMBER = 1;
    private x61 stages_ = w02.f13670e;

    static {
        by1 by1Var = new by1();
        DEFAULT_INSTANCE = by1Var;
        kw0.m4883q(by1.class, by1Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m1262t(by1 by1Var, ArrayList arrayList) {
        x61 x61Var = by1Var.stages_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            by1Var.stages_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        AbstractC0783r0.m6879b(arrayList, by1Var.stages_);
    }

    /* JADX INFO: renamed from: u */
    public static by1 m1263u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static xx1 m1264w() {
        return (xx1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"stages_", ay1.class});
        }
        if (iM5079t == 3) {
            return new by1();
        }
        if (iM5079t == 4) {
            return new xx1(DEFAULT_INSTANCE);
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
        synchronized (by1.class) {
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

    /* JADX INFO: renamed from: v */
    public final x61 m1265v() {
        return this.stages_;
    }
}
