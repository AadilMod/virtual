package p000;

import java.util.Objects;

/* JADX INFO: renamed from: pq */
/* JADX INFO: loaded from: classes.dex */
public final class C0734pq extends kw0 {
    private static final C0734pq DEFAULT_INSTANCE;
    public static final int FIREBASE_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private int bitField0_;
    private String googleAppId_ = "";
    private String firebaseInstanceId_ = "";

    static {
        C0734pq c0734pq = new C0734pq();
        DEFAULT_INSTANCE = c0734pq;
        kw0.m4883q(C0734pq.class, c0734pq);
    }

    /* JADX INFO: renamed from: t */
    public static void m6558t(C0734pq c0734pq, String str) {
        c0734pq.getClass();
        Objects.requireNonNull(str);
        c0734pq.bitField0_ |= 1;
        c0734pq.googleAppId_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m6559u(C0734pq c0734pq, String str) {
        c0734pq.getClass();
        Objects.requireNonNull(str);
        c0734pq.bitField0_ |= 2;
        c0734pq.firebaseInstanceId_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static C0652nq m6560v() {
        return (C0652nq) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"bitField0_", "googleAppId_", "firebaseInstanceId_"});
        }
        if (iM5079t == 3) {
            return new C0734pq();
        }
        if (iM5079t == 4) {
            return new C0652nq(DEFAULT_INSTANCE);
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
        synchronized (C0734pq.class) {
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
