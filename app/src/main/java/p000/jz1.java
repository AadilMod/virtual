package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class jz1 {

    /* JADX INFO: renamed from: a */
    public static final jz1 f6460a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ jz1[] f6461b;

    /* JADX INFO: Fake field, exist only in values array */
    jz1 EF0;

    static {
        jz1 jz1Var = new jz1("SRGB", 0);
        jz1 jz1Var2 = new jz1("DISPLAY_P3", 1);
        f6460a = jz1Var2;
        f6461b = new jz1[]{jz1Var, jz1Var2};
    }

    public static jz1 valueOf(String str) {
        return (jz1) Enum.valueOf(jz1.class, str);
    }

    public static jz1[] values() {
        return (jz1[]) f6461b.clone();
    }
}
