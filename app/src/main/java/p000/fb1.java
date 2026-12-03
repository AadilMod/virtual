package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fb1 implements d12 {

    /* JADX INFO: renamed from: c */
    public static final Object f3859c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f3860a = f3859c;

    /* JADX INFO: renamed from: b */
    public volatile d12 f3861b;

    public fb1(d12 d12Var) {
        this.f3861b = d12Var;
    }

    @Override // p000.d12
    public final Object get() {
        Object obj;
        Object obj2 = this.f3860a;
        Object obj3 = f3859c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f3860a;
                if (obj == obj3) {
                    obj = this.f3861b.get();
                    this.f3860a = obj;
                    this.f3861b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
