package p000;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0663o0 extends AbstractC0708p0 implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final AbstractC0708p0 f8788a;

    /* JADX INFO: renamed from: b */
    public final int f8789b;

    /* JADX INFO: renamed from: c */
    public final int f8790c;

    public C0663o0(AbstractC0708p0 abstractC0708p0, int i, int i2) {
        this.f8788a = abstractC0708p0;
        this.f8789b = i;
        yx0.m8962c(i, i2, abstractC0708p0.mo3669d());
        this.f8790c = i2 - i;
    }

    @Override // p000.AbstractC0819s
    /* JADX INFO: renamed from: d */
    public final int mo3669d() {
        return this.f8790c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f8790c;
        if (i < 0 || i >= i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return null;
        }
        return this.f8788a.get(this.f8789b + i);
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public final List subList(int i, int i2) {
        yx0.m8962c(i, i2, this.f8790c);
        int i3 = this.f8789b;
        return new C0663o0(this.f8788a, i + i3, i3 + i2);
    }
}
