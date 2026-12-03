package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class lq2 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f7421a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static zg0 m5135a() {
        ThreadLocal threadLocal = f7421a;
        zg0 zg0Var = (zg0) threadLocal.get();
        if (zg0Var != null) {
            return zg0Var;
        }
        C0764qi c0764qi = new C0764qi(Thread.currentThread());
        threadLocal.set(c0764qi);
        return c0764qi;
    }
}
