package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class jt0 {

    /* JADX INFO: renamed from: a */
    public static final it0 f6404a = it0.f5813a;

    /* JADX INFO: renamed from: a */
    public static it0 m4583a(hs0 hs0Var) {
        while (hs0Var != null) {
            if (hs0Var.m3861v()) {
                hs0Var.m3857r();
            }
            hs0Var = hs0Var.f5156B;
        }
        return f6404a;
    }

    /* JADX INFO: renamed from: b */
    public static void m4584b(u03 u03Var) {
        if (at0.m668F(3)) {
            u03Var.f12599a.getClass();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4585c(hs0 hs0Var, String str) {
        str.getClass();
        m4584b(new ft0(hs0Var, "Attempting to reuse fragment " + hs0Var + " with previous ID " + str));
        m4583a(hs0Var).getClass();
    }
}
