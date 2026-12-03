package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class p33 {

    /* JADX INFO: renamed from: a */
    public static final p33 f10126a;

    /* JADX INFO: renamed from: b */
    public static final p33 f10127b;

    /* JADX INFO: renamed from: c */
    public static final p33 f10128c;

    /* JADX INFO: renamed from: d */
    public static final p33 f10129d;

    /* JADX INFO: renamed from: e */
    public static final p33 f10130e;

    /* JADX INFO: renamed from: f */
    public static final p33 f10131f;

    /* JADX INFO: renamed from: m */
    public static final p33 f10132m;

    /* JADX INFO: renamed from: n */
    public static final p33 f10133n;

    /* JADX INFO: renamed from: o */
    public static final p33 f10134o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ p33[] f10135p;

    static {
        p33 p33Var = new p33("INT", 0);
        f10126a = p33Var;
        p33 p33Var2 = new p33("LONG", 1);
        f10127b = p33Var2;
        p33 p33Var3 = new p33("FLOAT", 2);
        f10128c = p33Var3;
        p33 p33Var4 = new p33("DOUBLE", 3);
        f10129d = p33Var4;
        p33 p33Var5 = new p33("BOOLEAN", 4);
        f10130e = p33Var5;
        p33 p33Var6 = new p33("STRING", 5);
        f10131f = p33Var6;
        C1100zk c1100zk = AbstractC0074bl.f1327b;
        p33 p33Var7 = new p33("BYTE_STRING", 6);
        f10132m = p33Var7;
        p33 p33Var8 = new p33("ENUM", 7);
        f10133n = p33Var8;
        p33 p33Var9 = new p33("MESSAGE", 8);
        f10134o = p33Var9;
        f10135p = new p33[]{p33Var, p33Var2, p33Var3, p33Var4, p33Var5, p33Var6, p33Var7, p33Var8, p33Var9};
    }

    public static p33 valueOf(String name) {
        return (p33) Enum.valueOf(p33.class, name);
    }

    public static p33[] values() {
        return (p33[]) f10135p.clone();
    }
}
