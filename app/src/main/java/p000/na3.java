package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class na3 {

    /* JADX INFO: renamed from: a */
    public static final na3 f8341a;

    /* JADX INFO: renamed from: b */
    public static final na3 f8342b;

    /* JADX INFO: renamed from: c */
    public static final na3 f8343c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ na3[] f8344d;

    static {
        na3 na3Var = new na3("UNCOMPRESSED", 0);
        f8341a = na3Var;
        na3 na3Var2 = new na3("COMPRESSED", 1);
        f8342b = na3Var2;
        na3 na3Var3 = new na3("DO_NOT_USE_CRUNCHY_UNCOMPRESSED", 2);
        f8343c = na3Var3;
        f8344d = new na3[]{na3Var, na3Var2, na3Var3};
    }

    public static na3[] values() {
        return (na3[]) f8344d.clone();
    }
}
