package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bc0 implements c12 {

    /* JADX INFO: renamed from: c */
    public static final Object f1239c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile c12 f1240a;

    /* JADX INFO: renamed from: b */
    public volatile Object f1241b;

    /* JADX INFO: renamed from: a */
    public static c12 m1013a(c12 c12Var) {
        if (c12Var instanceof bc0) {
            return c12Var;
        }
        bc0 bc0Var = new bc0();
        bc0Var.f1241b = f1239c;
        bc0Var.f1240a = c12Var;
        return bc0Var;
    }

    @Override // p000.e12
    public final Object get() {
        Object obj;
        Object obj2 = this.f1241b;
        Object obj3 = f1239c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f1241b;
            if (obj == obj3) {
                obj = this.f1240a.get();
                Object obj4 = this.f1241b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f1241b = obj;
                this.f1240a = null;
            }
        }
        return obj;
    }
}
