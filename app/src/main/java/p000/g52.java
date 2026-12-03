package p000;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class g52 {

    /* JADX INFO: renamed from: a */
    public SparseArray f4372a;

    /* JADX INFO: renamed from: b */
    public int f4373b;

    /* JADX INFO: renamed from: a */
    public final f52 m3274a(int i) {
        SparseArray sparseArray = this.f4372a;
        f52 f52Var = (f52) sparseArray.get(i);
        if (f52Var != null) {
            return f52Var;
        }
        f52 f52Var2 = new f52();
        sparseArray.put(i, f52Var2);
        return f52Var2;
    }
}
