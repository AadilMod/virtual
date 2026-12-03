package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z33 {

    /* JADX INFO: renamed from: a */
    public static final z33 f15240a;

    /* JADX INFO: renamed from: b */
    public static final z33 f15241b;

    /* JADX INFO: renamed from: c */
    public static final z33 f15242c;

    /* JADX INFO: renamed from: d */
    public static final z33 f15243d;

    /* JADX INFO: renamed from: e */
    public static final z33 f15244e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ z33[] f15245f;

    static {
        z33 z33Var = new z33("UPDATE", 0);
        f15240a = z33Var;
        z33 z33Var2 = new z33("DELETE", 1);
        f15241b = z33Var2;
        z33 z33Var3 = new z33("VERIFY", 2);
        f15242c = z33Var3;
        z33 z33Var4 = new z33("TRANSFORM", 3);
        f15243d = z33Var4;
        z33 z33Var5 = new z33("OPERATION_NOT_SET", 4);
        f15244e = z33Var5;
        f15245f = new z33[]{z33Var, z33Var2, z33Var3, z33Var4, z33Var5};
    }

    public static z33 valueOf(String str) {
        return (z33) Enum.valueOf(z33.class, str);
    }

    public static z33[] values() {
        return (z33[]) f15245f.clone();
    }
}
