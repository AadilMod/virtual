package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h40 {

    /* JADX INFO: renamed from: a */
    public static final h40 f4824a;

    /* JADX INFO: renamed from: b */
    public static final h40 f4825b;

    /* JADX INFO: renamed from: c */
    public static final h40 f4826c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ h40[] f4827d;

    static {
        h40 h40Var = new h40("PREFER_ARGB_8888", 0);
        f4824a = h40Var;
        h40 h40Var2 = new h40("PREFER_RGB_565", 1);
        f4825b = h40Var2;
        f4827d = new h40[]{h40Var, h40Var2};
        f4826c = h40Var;
    }

    public static h40 valueOf(String str) {
        return (h40) Enum.valueOf(h40.class, str);
    }

    public static h40[] values() {
        return (h40[]) f4827d.clone();
    }
}
