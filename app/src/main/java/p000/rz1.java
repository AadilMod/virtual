package p000;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class rz1 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f11753a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public static final HashMap f11754b;

    static {
        HashMap map = new HashMap();
        f11754b = map;
        map.put(nz1.f8776a, 0);
        map.put(nz1.f8777b, 1);
        map.put(nz1.f8778c, 2);
        for (nz1 nz1Var : map.keySet()) {
            f11753a.append(((Integer) f11754b.get(nz1Var)).intValue(), nz1Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m7151a(nz1 nz1Var) {
        Integer num = (Integer) f11754b.get(nz1Var);
        if (num != null) {
            return num.intValue();
        }
        qm0.m6794d(nz1Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static nz1 m7152b(int i) {
        nz1 nz1Var = (nz1) f11753a.get(i);
        if (nz1Var != null) {
            return nz1Var;
        }
        pt1.m6581o(hl0.m3740e(i, "Unknown Priority for value "));
        return null;
    }
}
