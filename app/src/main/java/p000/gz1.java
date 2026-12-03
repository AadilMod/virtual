package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gz1 extends lw0 {
    private static final gz1 DEFAULT_INSTANCE;
    private static volatile dw1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private y61 strings_ = x02.f14187d;

    static {
        gz1 gz1Var = new gz1();
        DEFAULT_INSTANCE = gz1Var;
        lw0.m5192j(gz1.class, gz1Var);
    }

    /* JADX INFO: renamed from: l */
    public static void m3583l(gz1 gz1Var, Set set) {
        y61 y61Var = gz1Var.strings_;
        if (!((x02) y61Var).f14188a) {
            x02 x02Var = (x02) y61Var;
            int i = x02Var.f14190c;
            gz1Var.strings_ = x02Var.m8432q(i == 0 ? 10 : i * 2);
        }
        RandomAccess randomAccess = gz1Var.strings_;
        Charset charset = a71.f92a;
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((x02) randomAccess).f14190c);
        }
        x02 x02Var2 = (x02) randomAccess;
        int i2 = x02Var2.f14190c;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (x02Var2.f14190c - i2) + " is null.";
                for (int i3 = x02Var2.f14190c - 1; i3 >= i2; i3--) {
                    x02Var2.remove(i3);
                }
                C0933v1.m7865l(str);
                return;
            }
            x02Var2.add(obj);
        }
    }

    /* JADX INFO: renamed from: m */
    public static gz1 m3584m() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: o */
    public static fz1 m3585o() {
        return (fz1) ((hw0) DEFAULT_INSTANCE.mo2870c(5));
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
                return new f42(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new gz1();
            case 4:
                return new fz1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                dw1 dw1Var = PARSER;
                if (dw1Var != null) {
                    return dw1Var;
                }
                synchronized (gz1.class) {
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

    /* JADX INFO: renamed from: n */
    public final y61 m3586n() {
        return this.strings_;
    }
}
