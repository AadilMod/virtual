package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ac0 implements b12 {

    /* JADX INFO: renamed from: c */
    public static final Object f173c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile xi0 f174a;

    /* JADX INFO: renamed from: b */
    public volatile Object f175b;

    /* JADX INFO: renamed from: a */
    public static b12 m143a(xi0 xi0Var) {
        if (xi0Var instanceof ac0) {
            return xi0Var;
        }
        ac0 ac0Var = new ac0();
        ac0Var.f175b = f173c;
        ac0Var.f174a = xi0Var;
        return ac0Var;
    }

    @Override // p000.e12
    public final Object get() {
        Object obj;
        Object obj2 = this.f175b;
        Object obj3 = f173c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f175b;
            if (obj == obj3) {
                obj = this.f174a.get();
                Object obj4 = this.f175b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f175b = obj;
                this.f174a = null;
            }
        }
        return obj;
    }
}
