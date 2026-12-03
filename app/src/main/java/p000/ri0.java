package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ri0 {

    /* JADX INFO: renamed from: a */
    public static volatile ri0 f11554a;

    /* JADX INFO: renamed from: b */
    public static final ri0 f11555b;

    static {
        ri0 ri0Var = new ri0();
        Map map = Collections.EMPTY_MAP;
        f11555b = ri0Var;
    }

    /* JADX INFO: renamed from: a */
    public static ri0 m6999a() {
        ri0 ri0Var;
        v02 v02Var = v02.f13073c;
        ri0 ri0Var2 = f11554a;
        if (ri0Var2 != null) {
            return ri0Var2;
        }
        synchronized (ri0.class) {
            try {
                ri0Var = f11554a;
                if (ri0Var == null) {
                    Class cls = pi0.f10341a;
                    ri0 ri0Var3 = null;
                    if (cls != null) {
                        try {
                            ri0Var3 = (ri0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    ri0Var = ri0Var3 != null ? ri0Var3 : f11555b;
                    f11554a = ri0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ri0Var;
    }
}
