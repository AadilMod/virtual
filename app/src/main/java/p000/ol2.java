package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ol2 extends kw0 {
    public static final int ALL_DESCENDANTS_FIELD_NUMBER = 3;
    public static final int COLLECTION_ID_FIELD_NUMBER = 2;
    private static final ol2 DEFAULT_INSTANCE;
    private static volatile bw1 PARSER;
    private boolean allDescendants_;
    private String collectionId_ = "";

    static {
        ol2 ol2Var = new ol2();
        DEFAULT_INSTANCE = ol2Var;
        kw0.m4883q(ol2.class, ol2Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m6217t(ol2 ol2Var, String str) {
        ol2Var.getClass();
        Objects.requireNonNull(str);
        ol2Var.collectionId_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m6218u(ol2 ol2Var) {
        ol2Var.allDescendants_ = true;
    }

    /* JADX INFO: renamed from: x */
    public static nl2 m6219x() {
        return (nl2) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003\u0007", new Object[]{"collectionId_", "allDescendants_"});
        }
        if (iM5079t == 3) {
            return new ol2();
        }
        if (iM5079t == 4) {
            return new nl2(DEFAULT_INSTANCE);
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
        synchronized (ol2.class) {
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
    public final boolean m6220v() {
        return this.allDescendants_;
    }

    /* JADX INFO: renamed from: w */
    public final String m6221w() {
        return this.collectionId_;
    }
}
