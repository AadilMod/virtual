package p000;

import java.util.Objects;

/* JADX INFO: renamed from: oq */
/* JADX INFO: loaded from: classes.dex */
public final class C0697oq extends kw0 {
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int APP_INSTANCE_ID_TOKEN_FIELD_NUMBER = 3;
    private static final C0697oq DEFAULT_INSTANCE;
    public static final int GMP_APP_ID_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private String gmpAppId_ = "";
    private String appInstanceId_ = "";
    private String appInstanceIdToken_ = "";

    static {
        C0697oq c0697oq = new C0697oq();
        DEFAULT_INSTANCE = c0697oq;
        kw0.m4883q(C0697oq.class, c0697oq);
    }

    /* JADX INFO: renamed from: t */
    public static void m6287t(C0697oq c0697oq, String str) {
        c0697oq.getClass();
        Objects.requireNonNull(str);
        c0697oq.gmpAppId_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m6288u(C0697oq c0697oq, String str) {
        c0697oq.getClass();
        Objects.requireNonNull(str);
        c0697oq.appInstanceId_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static void m6289v(C0697oq c0697oq, String str) {
        c0697oq.getClass();
        Objects.requireNonNull(str);
        c0697oq.appInstanceIdToken_ = str;
    }

    /* JADX INFO: renamed from: w */
    public static C0615mq m6290w() {
        return (C0615mq) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"gmpAppId_", "appInstanceId_", "appInstanceIdToken_"});
        }
        if (iM5079t == 3) {
            return new C0697oq();
        }
        if (iM5079t == 4) {
            return new C0615mq(DEFAULT_INSTANCE);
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
        synchronized (C0697oq.class) {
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
