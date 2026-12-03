package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f43 extends kw0 {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final f43 DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 5;
    private static volatile bw1 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 2;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 4;
    public static final int WRITES_FIELD_NUMBER = 3;
    private li1 labels_ = li1.f7277b;
    private String database_ = "";
    private String streamId_ = "";
    private x61 writes_ = w02.f13670e;
    private AbstractC0074bl streamToken_ = AbstractC0074bl.f1327b;

    static {
        f43 f43Var = new f43();
        DEFAULT_INSTANCE = f43Var;
        kw0.m4883q(f43.class, f43Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m2983t(f43 f43Var, String str) {
        f43Var.getClass();
        Objects.requireNonNull(str);
        f43Var.database_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m2984u(f43 f43Var, AbstractC0074bl abstractC0074bl) {
        f43Var.getClass();
        Objects.requireNonNull(abstractC0074bl);
        f43Var.streamToken_ = abstractC0074bl;
    }

    /* JADX INFO: renamed from: v */
    public static void m2985v(f43 f43Var, a43 a43Var) {
        f43Var.getClass();
        x61 x61Var = f43Var.writes_;
        if (!((AbstractC0932v0) x61Var).f13068a) {
            f43Var.writes_ = x61Var.mo5804c(x61Var.size() * 2);
        }
        f43Var.writes_.add(a43Var);
    }

    /* JADX INFO: renamed from: w */
    public static f43 m2986w() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static d43 m2987x() {
        return (d43) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\n\u00052", new Object[]{"database_", "streamId_", "writes_", a43.class, "streamToken_", "labels_", e43.f3333a});
        }
        if (iM5079t == 3) {
            return new f43();
        }
        if (iM5079t == 4) {
            return new d43(DEFAULT_INSTANCE);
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
        synchronized (f43.class) {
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
