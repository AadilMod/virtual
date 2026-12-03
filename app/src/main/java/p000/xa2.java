package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class xa2 {

    /* JADX INFO: renamed from: a */
    public s13 f14310a;

    /* JADX INFO: renamed from: b */
    public ArrayList f14311b;

    /* JADX INFO: renamed from: a */
    public static long m8522a(k70 k70Var, long j) {
        s13 s13Var = k70Var.f6648d;
        ArrayList arrayList = k70Var.f6655k;
        if (s13Var instanceof j21) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            h70 h70Var = (h70) arrayList.get(i);
            if (h70Var instanceof k70) {
                k70 k70Var2 = (k70) h70Var;
                if (k70Var2.f6648d != s13Var) {
                    jMin = Math.min(jMin, m8522a(k70Var2, ((long) k70Var2.f6650f) + j));
                }
            }
        }
        k70 k70Var3 = s13Var.f11773i;
        k70 k70Var4 = s13Var.f11772h;
        if (k70Var != k70Var3) {
            return jMin;
        }
        long jMo1109j = j - s13Var.mo1109j();
        return Math.min(Math.min(jMin, m8522a(k70Var4, jMo1109j)), jMo1109j - ((long) k70Var4.f6650f));
    }

    /* JADX INFO: renamed from: b */
    public static long m8523b(k70 k70Var, long j) {
        s13 s13Var = k70Var.f6648d;
        ArrayList arrayList = k70Var.f6655k;
        if (s13Var instanceof j21) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            h70 h70Var = (h70) arrayList.get(i);
            if (h70Var instanceof k70) {
                k70 k70Var2 = (k70) h70Var;
                if (k70Var2.f6648d != s13Var) {
                    jMax = Math.max(jMax, m8523b(k70Var2, ((long) k70Var2.f6650f) + j));
                }
            }
        }
        k70 k70Var3 = s13Var.f11772h;
        k70 k70Var4 = s13Var.f11773i;
        if (k70Var != k70Var3) {
            return jMax;
        }
        long jMo1109j = s13Var.mo1109j() + j;
        return Math.max(Math.max(jMax, m8523b(k70Var4, jMo1109j)), jMo1109j - ((long) k70Var4.f6650f));
    }
}
