package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qi0 {

    /* JADX INFO: renamed from: a */
    public static volatile qi0 f10989a;

    /* JADX INFO: renamed from: b */
    public static final qi0 f10990b;

    static {
        qi0 qi0Var = new qi0();
        Map map = Collections.EMPTY_MAP;
        f10990b = qi0Var;
    }

    /* JADX INFO: renamed from: a */
    public static qi0 m6773a() {
        qi0 qi0Var;
        Class cls = AbstractC1010x4.f14227a;
        qi0 qi0Var2 = f10989a;
        if (qi0Var2 != null) {
            return qi0Var2;
        }
        synchronized (qi0.class) {
            try {
                qi0Var = f10989a;
                if (qi0Var == null) {
                    Class cls2 = oi0.f9042a;
                    qi0 qi0Var3 = null;
                    if (cls2 != null) {
                        try {
                            qi0Var3 = (qi0) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    qi0Var = qi0Var3 != null ? qi0Var3 : f10990b;
                    f10989a = qi0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qi0Var;
    }
}
