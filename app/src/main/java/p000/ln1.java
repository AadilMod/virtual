package p000;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class ln1 {

    /* JADX INFO: renamed from: a */
    public final SparseArray f7363a;

    /* JADX INFO: renamed from: b */
    public tt2 f7364b;

    public ln1(int i) {
        this.f7363a = new SparseArray(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m5113a(tt2 tt2Var, int i, int i2) {
        int iM7593a = tt2Var.m7593a(i);
        SparseArray sparseArray = this.f7363a;
        ln1 ln1Var = sparseArray == null ? null : (ln1) sparseArray.get(iM7593a);
        if (ln1Var == null) {
            ln1Var = new ln1(1);
            sparseArray.put(tt2Var.m7593a(i), ln1Var);
        }
        if (i2 > i) {
            ln1Var.m5113a(tt2Var, i + 1, i2);
        } else {
            ln1Var.f7364b = tt2Var;
        }
    }
}
