package p000;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: eb */
/* JADX INFO: loaded from: classes.dex */
public final class C0306eb extends kw0 implements InterfaceC0343fb {
    private static final C0306eb DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private x61 values_ = w02.f13670e;

    static {
        C0306eb c0306eb = new C0306eb();
        DEFAULT_INSTANCE = c0306eb;
        kw0.m4883q(C0306eb.class, c0306eb);
    }

    /* JADX INFO: renamed from: A */
    public static C0270db m2628A() {
        return (C0270db) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: t */
    public static void m2629t(C0306eb c0306eb, gx2 gx2Var) {
        c0306eb.getClass();
        Objects.requireNonNull(gx2Var);
        c0306eb.m2633w();
        c0306eb.values_.add(gx2Var);
    }

    /* JADX INFO: renamed from: u */
    public static void m2630u(C0306eb c0306eb, Iterable iterable) {
        c0306eb.m2633w();
        AbstractC0783r0.m6879b(iterable, c0306eb.values_);
    }

    /* JADX INFO: renamed from: v */
    public static void m2631v(C0306eb c0306eb, int i) {
        c0306eb.m2633w();
        c0306eb.values_.remove(i);
    }

    /* JADX INFO: renamed from: x */
    public static C0306eb m2632x() {
        return DEFAULT_INSTANCE;
    }

    @Override // p000.InterfaceC0343fb
    /* JADX INFO: renamed from: a */
    public final List mo2206a() {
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", gx2.class});
        }
        if (iM5079t == 3) {
            return new C0306eb();
        }
        if (iM5079t == 4) {
            return new C0270db(DEFAULT_INSTANCE);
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
        synchronized (C0306eb.class) {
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
    public final void m2633w() {
        x61 x61Var = this.values_;
        if (((AbstractC0932v0) x61Var).f13068a) {
            return;
        }
        this.values_ = x61Var.mo5804c(x61Var.size() * 2);
    }

    /* JADX INFO: renamed from: y */
    public final gx2 m2634y(int i) {
        return (gx2) this.values_.get(i);
    }

    /* JADX INFO: renamed from: z */
    public final int m2635z() {
        return this.values_.size();
    }
}
