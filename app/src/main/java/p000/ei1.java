package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ei1 extends AbstractC0044as implements Iterator, ga1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3504e;

    public ei1(gi1 gi1Var, int i) {
        this.f3504e = i;
        gi1Var.getClass();
        this.f949d = gi1Var;
        this.f947b = -1;
        this.f948c = gi1Var.f4535n;
        m633j();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3504e) {
            case 0:
                m628c();
                int i = this.f946a;
                gi1 gi1Var = (gi1) this.f949d;
                if (i >= gi1Var.f4533f) {
                    p41.m6411k();
                    return null;
                }
                this.f946a = i + 1;
                this.f947b = i;
                fi1 fi1Var = new fi1(gi1Var, i);
                m633j();
                return fi1Var;
            case 1:
                m628c();
                int i2 = this.f946a;
                gi1 gi1Var2 = (gi1) this.f949d;
                if (i2 >= gi1Var2.f4533f) {
                    p41.m6411k();
                    return null;
                }
                this.f946a = i2 + 1;
                this.f947b = i2;
                Object obj = gi1Var2.f4528a[i2];
                m633j();
                return obj;
            default:
                m628c();
                int i3 = this.f946a;
                gi1 gi1Var3 = (gi1) this.f949d;
                if (i3 >= gi1Var3.f4533f) {
                    p41.m6411k();
                    return null;
                }
                this.f946a = i3 + 1;
                this.f947b = i3;
                Object[] objArr = gi1Var3.f4529b;
                objArr.getClass();
                Object obj2 = objArr[this.f947b];
                m633j();
                return obj2;
        }
    }
}
