package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class y52 {

    /* JADX INFO: renamed from: a */
    public static final z52 f14739a;

    static {
        z52 z52Var = null;
        try {
            z52Var = (z52) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (z52Var == null) {
            z52Var = new z52();
        }
        f14739a = z52Var;
    }

    /* JADX INFO: renamed from: a */
    public static C0845sp m8739a(Class cls) {
        f14739a.getClass();
        return new C0845sp(cls);
    }
}
