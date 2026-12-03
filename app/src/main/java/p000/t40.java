package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class t40 {

    /* JADX INFO: renamed from: a */
    public static final i60 f12233a;

    static {
        String property;
        i60 i60Var;
        int i = oo2.f9889a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            q50 q50Var = ja0.f6084a;
            g11 g11Var = zg1.f15489a;
            g11 g11Var2 = g11Var.f4329e;
            i60Var = g11Var;
            if (g11Var == null) {
                i60Var = s40.f11809r;
            }
        } else {
            i60Var = s40.f11809r;
        }
        f12233a = i60Var;
    }
}
