package p000;

/* JADX INFO: renamed from: wl */
/* JADX INFO: loaded from: classes.dex */
public final class C0990wl extends kw0 {
    public static final int ALREADY_SEEN_CAMPAIGNS_FIELD_NUMBER = 1;
    private static final C0990wl DEFAULT_INSTANCE;
    private static volatile bw1 PARSER;
    private x61 alreadySeenCampaigns_ = w02.f13670e;

    static {
        C0990wl c0990wl = new C0990wl();
        DEFAULT_INSTANCE = c0990wl;
        kw0.m4883q(C0990wl.class, c0990wl);
    }

    /* JADX INFO: renamed from: t */
    public static void m8283t(C0990wl c0990wl, C0916ul c0916ul) {
        c0990wl.getClass();
        x61 x61Var = c0990wl.alreadySeenCampaigns_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            c0990wl.alreadySeenCampaigns_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        c0990wl.alreadySeenCampaigns_.add(c0916ul);
    }

    /* JADX INFO: renamed from: v */
    public static C0990wl m8284v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static C0953vl m8285w() {
        return (C0953vl) DEFAULT_INSTANCE.m4886g();
    }

    /* JADX INFO: renamed from: x */
    public static C0953vl m8286x(C0990wl c0990wl) {
        gw0 gw0VarM4886g = DEFAULT_INSTANCE.m4886g();
        gw0VarM4886g.m3528e(c0990wl);
        return (C0953vl) gw0VarM4886g;
    }

    /* JADX INFO: renamed from: y */
    public static bw1 m8287y() {
        return (bw1) DEFAULT_INSTANCE.mo5h(7);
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"alreadySeenCampaigns_", C0916ul.class});
        }
        if (iM5079t == 3) {
            return new C0990wl();
        }
        if (iM5079t == 4) {
            return new C0953vl(DEFAULT_INSTANCE);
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
        synchronized (C0990wl.class) {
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

    /* JADX INFO: renamed from: u */
    public final x61 m8288u() {
        return this.alreadySeenCampaigns_;
    }
}
