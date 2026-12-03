package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z12 {

    /* JADX INFO: renamed from: a */
    public static final z12 f15214a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ z12[] f15215b;

    static {
        z12 z12Var = new z12("DEFAULT", 0);
        f15214a = z12Var;
        z12 z12Var2 = new z12("UNMETERED_ONLY", 1);
        z12 z12Var3 = new z12("UNMETERED_OR_DAILY", 2);
        z12 z12Var4 = new z12("FAST_IF_RADIO_AWAKE", 3);
        z12 z12Var5 = new z12("NEVER", 4);
        z12 z12Var6 = new z12("UNRECOGNIZED", 5);
        f15215b = new z12[]{z12Var, z12Var2, z12Var3, z12Var4, z12Var5, z12Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, z12Var);
        sparseArray.put(1, z12Var2);
        sparseArray.put(2, z12Var3);
        sparseArray.put(3, z12Var4);
        sparseArray.put(4, z12Var5);
        sparseArray.put(-1, z12Var6);
    }

    public static z12 valueOf(String str) {
        return (z12) Enum.valueOf(z12.class, str);
    }

    public static z12[] values() {
        return (z12[]) f15215b.clone();
    }
}
