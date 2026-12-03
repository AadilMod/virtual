package p000;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ol0 implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final ba1 f9835a;

    static {
        ba1 ba1Var;
        try {
            Class.forName("java.nio.file.Files");
            ba1Var = new lr1();
        } catch (ClassNotFoundException unused) {
            ba1Var = new ba1();
        }
        f9835a = ba1Var;
        String str = hw1.f5262b;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        di1.m2252r(property);
        ClassLoader classLoader = r82.class.getClassLoader();
        classLoader.getClass();
        new r82(classLoader);
    }

    /* JADX INFO: renamed from: f */
    public abstract aa1 mo1003f(hw1 hw1Var);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
