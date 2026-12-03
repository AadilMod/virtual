package p000;

import java.util.Objects;

/* JADX INFO: renamed from: hr */
/* JADX INFO: loaded from: classes.dex */
public final class C0433hr extends kw0 {
    public static final int APP_VERSION_FIELD_NUMBER = 1;
    private static final C0433hr DEFAULT_INSTANCE;
    public static final int LANGUAGE_CODE_FIELD_NUMBER = 3;
    private static volatile bw1 PARSER = null;
    public static final int PLATFORM_VERSION_FIELD_NUMBER = 2;
    public static final int TIME_ZONE_FIELD_NUMBER = 4;
    private String appVersion_ = "";
    private String platformVersion_ = "";
    private String languageCode_ = "";
    private String timeZone_ = "";

    static {
        C0433hr c0433hr = new C0433hr();
        DEFAULT_INSTANCE = c0433hr;
        kw0.m4883q(C0433hr.class, c0433hr);
    }

    /* JADX INFO: renamed from: t */
    public static void m3832t(C0433hr c0433hr, String str) {
        c0433hr.getClass();
        Objects.requireNonNull(str);
        c0433hr.appVersion_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m3833u(C0433hr c0433hr, String str) {
        c0433hr.getClass();
        Objects.requireNonNull(str);
        c0433hr.timeZone_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static void m3834v(C0433hr c0433hr, String str) {
        c0433hr.getClass();
        Objects.requireNonNull(str);
        c0433hr.platformVersion_ = str;
    }

    /* JADX INFO: renamed from: w */
    public static void m3835w(C0433hr c0433hr, String str) {
        c0433hr.getClass();
        Objects.requireNonNull(str);
        c0433hr.languageCode_ = str;
    }

    /* JADX INFO: renamed from: x */
    public static C0396gr m3836x() {
        return (C0396gr) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"appVersion_", "platformVersion_", "languageCode_", "timeZone_"});
        }
        if (iM5079t == 3) {
            return new C0433hr();
        }
        if (iM5079t == 4) {
            return new C0396gr(DEFAULT_INSTANCE);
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
        synchronized (C0433hr.class) {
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
