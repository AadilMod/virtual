package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fr1 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f4182a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ fr1[] f4183b;

    /* JADX INFO: Fake field, exist only in values array */
    fr1 EF1;

    static {
        fr1 fr1Var = new fr1("MOBILE", 0);
        fr1 fr1Var2 = new fr1("WIFI", 1);
        fr1 fr1Var3 = new fr1("MOBILE_MMS", 2);
        fr1 fr1Var4 = new fr1("MOBILE_SUPL", 3);
        fr1 fr1Var5 = new fr1("MOBILE_DUN", 4);
        fr1 fr1Var6 = new fr1("MOBILE_HIPRI", 5);
        fr1 fr1Var7 = new fr1("WIMAX", 6);
        fr1 fr1Var8 = new fr1("BLUETOOTH", 7);
        fr1 fr1Var9 = new fr1("DUMMY", 8);
        fr1 fr1Var10 = new fr1("ETHERNET", 9);
        fr1 fr1Var11 = new fr1("MOBILE_FOTA", 10);
        fr1 fr1Var12 = new fr1("MOBILE_IMS", 11);
        fr1 fr1Var13 = new fr1("MOBILE_CBS", 12);
        fr1 fr1Var14 = new fr1("WIFI_P2P", 13);
        fr1 fr1Var15 = new fr1("MOBILE_IA", 14);
        fr1 fr1Var16 = new fr1("MOBILE_EMERGENCY", 15);
        fr1 fr1Var17 = new fr1("PROXY", 16);
        fr1 fr1Var18 = new fr1("VPN", 17);
        fr1 fr1Var19 = new fr1("NONE", 18);
        f4183b = new fr1[]{fr1Var, fr1Var2, fr1Var3, fr1Var4, fr1Var5, fr1Var6, fr1Var7, fr1Var8, fr1Var9, fr1Var10, fr1Var11, fr1Var12, fr1Var13, fr1Var14, fr1Var15, fr1Var16, fr1Var17, fr1Var18, fr1Var19};
        SparseArray sparseArray = new SparseArray();
        f4182a = sparseArray;
        sparseArray.put(0, fr1Var);
        sparseArray.put(1, fr1Var2);
        sparseArray.put(2, fr1Var3);
        sparseArray.put(3, fr1Var4);
        sparseArray.put(4, fr1Var5);
        sparseArray.put(5, fr1Var6);
        sparseArray.put(6, fr1Var7);
        sparseArray.put(7, fr1Var8);
        sparseArray.put(8, fr1Var9);
        sparseArray.put(9, fr1Var10);
        sparseArray.put(10, fr1Var11);
        sparseArray.put(11, fr1Var12);
        sparseArray.put(12, fr1Var13);
        sparseArray.put(13, fr1Var14);
        sparseArray.put(14, fr1Var15);
        sparseArray.put(15, fr1Var16);
        sparseArray.put(16, fr1Var17);
        sparseArray.put(17, fr1Var18);
        sparseArray.put(-1, fr1Var19);
    }

    public static fr1 valueOf(String str) {
        return (fr1) Enum.valueOf(fr1.class, str);
    }

    public static fr1[] values() {
        return (fr1[]) f4183b.clone();
    }
}
