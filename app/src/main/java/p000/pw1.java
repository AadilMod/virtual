package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class pw1 {

    /* JADX INFO: renamed from: a */
    public static final g41 f10539a;

    static {
        Object obj;
        Class<?> cls;
        g41 g41Var;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                g41Var = (g41) cls.asSubclass(g41.class).getConstructor(po2.class).newInstance(g41.f4357a);
            } catch (Throwable th2) {
                obj = th2;
                g41Var = null;
            }
        } else {
            g41Var = null;
        }
        if (g41Var != null) {
            f10539a = g41Var;
        } else {
            f10539a = new g41();
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, pw1.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6596a() {
        f10539a.getClass();
    }

    /* JADX INFO: renamed from: b */
    public static void m6597b() {
        f10539a.getClass();
    }

    /* JADX INFO: renamed from: c */
    public static void m6598c() {
        f10539a.getClass();
    }
}
