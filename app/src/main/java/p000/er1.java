package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class er1 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f3636a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ er1[] f3637b;

    /* JADX INFO: Fake field, exist only in values array */
    er1 EF1;

    static {
        er1 er1Var = new er1("UNKNOWN_MOBILE_SUBTYPE", 0);
        er1 er1Var2 = new er1("GPRS", 1);
        er1 er1Var3 = new er1("EDGE", 2);
        er1 er1Var4 = new er1("UMTS", 3);
        er1 er1Var5 = new er1("CDMA", 4);
        er1 er1Var6 = new er1("EVDO_0", 5);
        er1 er1Var7 = new er1("EVDO_A", 6);
        er1 er1Var8 = new er1("RTT", 7);
        er1 er1Var9 = new er1("HSDPA", 8);
        er1 er1Var10 = new er1("HSUPA", 9);
        er1 er1Var11 = new er1("HSPA", 10);
        er1 er1Var12 = new er1("IDEN", 11);
        er1 er1Var13 = new er1("EVDO_B", 12);
        er1 er1Var14 = new er1("LTE", 13);
        er1 er1Var15 = new er1("EHRPD", 14);
        er1 er1Var16 = new er1("HSPAP", 15);
        er1 er1Var17 = new er1("GSM", 16);
        er1 er1Var18 = new er1("TD_SCDMA", 17);
        er1 er1Var19 = new er1("IWLAN", 18);
        er1 er1Var20 = new er1("LTE_CA", 19);
        f3637b = new er1[]{er1Var, er1Var2, er1Var3, er1Var4, er1Var5, er1Var6, er1Var7, er1Var8, er1Var9, er1Var10, er1Var11, er1Var12, er1Var13, er1Var14, er1Var15, er1Var16, er1Var17, er1Var18, er1Var19, er1Var20, new er1("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f3636a = sparseArray;
        sparseArray.put(0, er1Var);
        sparseArray.put(1, er1Var2);
        sparseArray.put(2, er1Var3);
        sparseArray.put(3, er1Var4);
        sparseArray.put(4, er1Var5);
        sparseArray.put(5, er1Var6);
        sparseArray.put(6, er1Var7);
        sparseArray.put(7, er1Var8);
        sparseArray.put(8, er1Var9);
        sparseArray.put(9, er1Var10);
        sparseArray.put(10, er1Var11);
        sparseArray.put(11, er1Var12);
        sparseArray.put(12, er1Var13);
        sparseArray.put(13, er1Var14);
        sparseArray.put(14, er1Var15);
        sparseArray.put(15, er1Var16);
        sparseArray.put(16, er1Var17);
        sparseArray.put(17, er1Var18);
        sparseArray.put(18, er1Var19);
        sparseArray.put(19, er1Var20);
    }

    public static er1 valueOf(String str) {
        return (er1) Enum.valueOf(er1.class, str);
    }

    public static er1[] values() {
        return (er1[]) f3637b.clone();
    }
}
