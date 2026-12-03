package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a10 extends kw0 {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final a10 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private x61 values_ = w02.f13670e;

    static {
        a10 a10Var = new a10();
        DEFAULT_INSTANCE = a10Var;
        kw0.m4883q(a10.class, a10Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m0t(a10 a10Var, Iterable iterable) {
        x61 x61Var = a10Var.values_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            a10Var.values_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        AbstractC0783r0.m6879b(iterable, a10Var.values_);
    }

    /* JADX INFO: renamed from: u */
    public static void m1u(a10 a10Var, boolean z) {
        a10Var.before_ = z;
    }

    /* JADX INFO: renamed from: w */
    public static a10 m2w() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static z00 m3x() {
        return (z00) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: a */
    public final List m4a() {
        return this.values_;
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", gx2.class, "before_"});
        }
        if (iM5079t == 3) {
            return new a10();
        }
        if (iM5079t == 4) {
            return new z00(DEFAULT_INSTANCE);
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
        synchronized (a10.class) {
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
    public final boolean m6v() {
        return this.before_;
    }
}
