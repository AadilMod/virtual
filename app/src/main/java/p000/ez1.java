package p000;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ez1 extends lw0 {
    private static final ez1 DEFAULT_INSTANCE;
    private static volatile dw1 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private mi1 preferences_ = mi1.f7814b;

    static {
        ez1 ez1Var = new ez1();
        DEFAULT_INSTANCE = ez1Var;
        lw0.m5192j(ez1.class, ez1Var);
    }

    /* JADX INFO: renamed from: l */
    public static mi1 m2867l(ez1 ez1Var) {
        mi1 mi1Var = ez1Var.preferences_;
        if (!mi1Var.f7815a) {
            ez1Var.preferences_ = mi1Var.m5346c();
        }
        return ez1Var.preferences_;
    }

    /* JADX INFO: renamed from: n */
    public static cz1 m2868n() {
        return (cz1) ((hw0) DEFAULT_INSTANCE.mo2870c(5));
    }

    /* JADX INFO: renamed from: o */
    public static ez1 m2869o(FileInputStream fileInputStream) {
        ez1 ez1Var = DEFAULT_INSTANCE;
        C1107zr c1107zr = new C1107zr(fileInputStream);
        ri0 ri0VarM6999a = ri0.m6999a();
        lw0 lw0VarM5197i = ez1Var.m5197i();
        try {
            v02 v02Var = v02.f13073c;
            v02Var.getClass();
            od2 od2VarM7854a = v02Var.m7854a(lw0VarM5197i.getClass());
            C0250cs c0250cs = (C0250cs) c1107zr.f1421c;
            if (c0250cs == null) {
                c0250cs = new C0250cs(c1107zr);
            }
            od2VarM7854a.mo4824f(lw0VarM5197i, c0250cs, ri0VarM6999a);
            od2VarM7854a.mo4820b(lw0VarM5197i);
            if (lw0.m5191f(lw0VarM5197i, true)) {
                return (ez1) lw0VarM5197i;
            }
            throw new g81(new eu2().getMessage());
        } catch (eu2 e) {
            throw new g81(e.getMessage());
        } catch (g81 e2) {
            if (e2.f4393a) {
                throw new g81(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof g81) {
                throw ((g81) e3.getCause());
            }
            throw new g81(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof g81) {
                throw ((g81) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // p000.lw0
    /* JADX INFO: renamed from: c */
    public final Object mo2870c(int i) {
        dw1 jw0Var;
        switch (li2.m5079t(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f42(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", dz1.f3264a});
            case 3:
                return new ez1();
            case 4:
                return new cz1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                dw1 dw1Var = PARSER;
                if (dw1Var != null) {
                    return dw1Var;
                }
                synchronized (ez1.class) {
                    try {
                        jw0Var = PARSER;
                        if (jw0Var == null) {
                            jw0Var = new jw0();
                            PARSER = jw0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return jw0Var;
            default:
                pt1.m6570b();
                return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Map m2871m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
