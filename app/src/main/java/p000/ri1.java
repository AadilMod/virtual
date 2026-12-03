package p000;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ri1 extends kw0 {
    private static final ri1 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile bw1 PARSER;
    private li1 fields_ = li1.f7277b;

    static {
        ri1 ri1Var = new ri1();
        DEFAULT_INSTANCE = ri1Var;
        kw0.m4883q(ri1.class, ri1Var);
    }

    /* JADX INFO: renamed from: t */
    public static li1 m7000t(ri1 ri1Var) {
        li1 li1Var = ri1Var.fields_;
        if (!li1Var.f7278a) {
            ri1Var.fields_ = li1Var.m5059d();
        }
        return ri1Var.fields_;
    }

    /* JADX INFO: renamed from: u */
    public static ri1 m7001u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: z */
    public static pi1 m7002z() {
        return (pi1) DEFAULT_INSTANCE.m4886g();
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
            return new e42(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", qi1.f10991a});
        }
        if (iM5079t == 3) {
            return new ri1();
        }
        if (iM5079t == 4) {
            return new pi1(DEFAULT_INSTANCE);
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
        synchronized (ri1.class) {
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
    public final int m7003v() {
        return this.fields_.size();
    }

    /* JADX INFO: renamed from: w */
    public final Map m7004w() {
        return Collections.unmodifiableMap(this.fields_);
    }

    /* JADX INFO: renamed from: x */
    public final gx2 m7005x(String str) {
        Objects.requireNonNull(str);
        gx2 gx2Var = (gx2) this.fields_.get(str);
        if (gx2Var != null) {
            return gx2Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public final gx2 m7006y(String str) {
        Objects.requireNonNull(str);
        gx2 gx2Var = (gx2) this.fields_.get(str);
        if (gx2Var != null) {
            return gx2Var;
        }
        pt1.m6578l();
        return null;
    }
}
