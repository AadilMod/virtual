package p000;

/* JADX INFO: loaded from: classes.dex */
public final class cc0 implements f12 {

    /* JADX INFO: renamed from: c */
    public static final Object f1646c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile yi0 f1647a;

    /* JADX INFO: renamed from: b */
    public volatile Object f1648b;

    /* JADX INFO: renamed from: a */
    public static f12 m1374a(yi0 yi0Var) {
        if (yi0Var instanceof cc0) {
            return yi0Var;
        }
        cc0 cc0Var = new cc0();
        cc0Var.f1648b = f1646c;
        cc0Var.f1647a = yi0Var;
        return cc0Var;
    }

    @Override // p000.e12
    public final Object get() {
        Object obj;
        Object obj2 = this.f1648b;
        Object obj3 = f1646c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f1648b;
            if (obj == obj3) {
                obj = this.f1647a.get();
                Object obj4 = this.f1648b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f1648b = obj;
                this.f1647a = null;
            }
        }
        return obj;
    }
}
