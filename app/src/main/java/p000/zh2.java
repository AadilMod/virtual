package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zh2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f15545a = -1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bi2 f15546b;

    public zh2(bi2 bi2Var) {
        this.f15546b = bi2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = bi2.f1299f;
        bi2 bi2Var = this.f15546b;
        bi2Var.m1063e();
        return this.f15545a + 1 < bi2Var.f1301b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = bi2.f1299f;
        bi2 bi2Var = this.f15546b;
        bi2Var.m1063e();
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        Object[] objArr = bi2Var.f1300a;
        int i2 = this.f15545a + 1;
        this.f15545a = i2;
        if (objArr[i2] == null) {
            return null;
        }
        qm0.m6792b();
        return null;
    }
}
