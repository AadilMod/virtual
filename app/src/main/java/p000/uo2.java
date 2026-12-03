package p000;

/* JADX INFO: loaded from: classes.dex */
public final class uo2 extends kw0 {
    private static final uo2 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 2;
    private static volatile bw1 PARSER;
    private x61 documents_ = w02.f13670e;

    static {
        uo2 uo2Var = new uo2();
        DEFAULT_INSTANCE = uo2Var;
        kw0.m4883q(uo2.class, uo2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m7781t(uo2 uo2Var, String str) {
        uo2Var.getClass();
        x61 x61Var = uo2Var.documents_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            uo2Var.documents_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        uo2Var.documents_.add(str);
    }

    /* JADX INFO: renamed from: u */
    public static uo2 m7782u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static to2 m7783x() {
        return (to2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002Ț", new Object[]{"documents_"});
        }
        if (iM5079t == 3) {
            return new uo2();
        }
        if (iM5079t == 4) {
            return new to2(DEFAULT_INSTANCE);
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
        synchronized (uo2.class) {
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
    public final String m7784v() {
        return (String) this.documents_.get(0);
    }

    /* JADX INFO: renamed from: w */
    public final int m7785w() {
        return this.documents_.size();
    }
}
