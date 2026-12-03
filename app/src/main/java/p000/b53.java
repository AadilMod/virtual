package p000;

/* JADX INFO: loaded from: classes.dex */
public final class b53 implements d53 {

    /* JADX INFO: renamed from: c */
    public static final Object f1169c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile d53 f1170a;

    /* JADX INFO: renamed from: b */
    public volatile Object f1171b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static b53 m966b(c53 c53Var) {
        if (c53Var instanceof b53) {
            return (b53) c53Var;
        }
        b53 b53Var = new b53();
        b53Var.f1171b = f1169c;
        b53Var.f1170a = c53Var;
        return b53Var;
    }

    @Override // p000.d53
    /* JADX INFO: renamed from: a */
    public final Object mo967a() {
        Object objMo967a;
        Object obj = this.f1171b;
        Object obj2 = f1169c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objMo967a = this.f1171b;
                if (objMo967a == obj2) {
                    objMo967a = this.f1170a.mo967a();
                    Object obj3 = this.f1171b;
                    if (obj3 != obj2 && obj3 != objMo967a) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo967a + ". This is likely due to a circular dependency.");
                    }
                    this.f1171b = objMo967a;
                    this.f1170a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objMo967a;
    }
}
