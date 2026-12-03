package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s02 {

    /* JADX INFO: renamed from: a */
    public static final s02 f11759a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ s02[] f11760b;

    static {
        s02 s02Var = new s02("DEFAULT", 0);
        f11759a = s02Var;
        f11760b = new s02[]{s02Var, new s02("SIGNED", 1), new s02("FIXED", 2)};
    }

    public static s02 valueOf(String str) {
        return (s02) Enum.valueOf(s02.class, str);
    }

    public static s02[] values() {
        return (s02[]) f11760b.clone();
    }
}
