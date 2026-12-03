package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rm0 {

    /* JADX INFO: renamed from: a */
    public final m72 f11597a;

    /* JADX INFO: renamed from: b */
    public final t30 f11598b;

    /* JADX INFO: renamed from: c */
    public l72 f11599c;

    public rm0(t30 t30Var, m72 m72Var) {
        this.f11597a = m72Var;
        this.f11598b = t30Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7049a() {
        if (this.f11599c == null) {
            this.f11597a.getClass();
            this.f11599c = n72.m5566a(this.f11598b, this.f11597a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final y30 m7050b(String str) {
        m7049a();
        if (str == null) {
            C0933v1.m7865l("Can't pass null for argument 'pathString' in FirebaseDatabase.getReference()");
            return null;
        }
        ex2.m2855b(str);
        return new y30(this.f11599c, new iw1(str));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m7051c() {
        try {
            if (this.f11599c != null) {
                throw new v30("Calls to setPersistenceEnabled() must be made before any other usage of FirebaseDatabase instance.");
            }
            t30 t30Var = this.f11598b;
            synchronized (t30Var) {
                try {
                    if (t30Var.f12226j) {
                        throw new v30("Modifications to DatabaseConfig objects must occur before they are in use");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
