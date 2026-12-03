package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class wj0 extends kw0 {
    public static final int ALREADY_SEEN_CAMPAIGNS_FIELD_NUMBER = 3;
    public static final int CLIENT_SIGNALS_FIELD_NUMBER = 4;
    private static final wj0 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER = null;
    public static final int PROJECT_NUMBER_FIELD_NUMBER = 1;
    public static final int REQUESTING_CLIENT_APP_FIELD_NUMBER = 2;
    private int bitField0_;
    private C0433hr clientSignals_;
    private C0697oq requestingClientApp_;
    private String projectNumber_ = "";
    private x61 alreadySeenCampaigns_ = w02.f13670e;

    static {
        wj0 wj0Var = new wj0();
        DEFAULT_INSTANCE = wj0Var;
        kw0.m4883q(wj0.class, wj0Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m8276t(wj0 wj0Var, String str) {
        wj0Var.getClass();
        Objects.requireNonNull(str);
        wj0Var.projectNumber_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m8277u(wj0 wj0Var, x61 x61Var) {
        x61 x61Var2 = wj0Var.alreadySeenCampaigns_;
        if (!((AbstractC0932v0) x61Var2).f13068a) {
            wj0Var.alreadySeenCampaigns_ = x61Var2.mo5804c(x61Var2.size() * 2);
        }
        AbstractC0783r0.m6879b(x61Var, wj0Var.alreadySeenCampaigns_);
    }

    /* JADX INFO: renamed from: v */
    public static void m8278v(wj0 wj0Var, C0433hr c0433hr) {
        wj0Var.getClass();
        wj0Var.clientSignals_ = c0433hr;
        wj0Var.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: w */
    public static void m8279w(wj0 wj0Var, C0697oq c0697oq) {
        wj0Var.getClass();
        wj0Var.requestingClientApp_ = c0697oq;
        wj0Var.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: x */
    public static wj0 m8280x() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: y */
    public static vj0 m8281y() {
        return (vj0) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u001b\u0004ဉ\u0001", new Object[]{"bitField0_", "projectNumber_", "requestingClientApp_", "alreadySeenCampaigns_", C0916ul.class, "clientSignals_"});
        }
        if (iM5079t == 3) {
            return new wj0();
        }
        if (iM5079t == 4) {
            return new vj0(DEFAULT_INSTANCE);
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
        synchronized (wj0.class) {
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
