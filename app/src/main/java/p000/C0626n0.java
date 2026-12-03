package p000;

import java.util.ListIterator;

/* JADX INFO: renamed from: n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0626n0 extends C0589m0 implements ListIterator {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0708p0 f8115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0626n0(AbstractC0708p0 abstractC0708p0, int i) {
        super(abstractC0708p0);
        this.f8115d = abstractC0708p0;
        int iMo3669d = abstractC0708p0.mo3669d();
        if (i < 0 || i > iMo3669d) {
            p41.m6406e(li2.m5065f("index: ", i, iMo3669d, ", size: "));
            throw null;
        }
        this.f7568b = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7568b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7568b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            p41.m6411k();
            return null;
        }
        int i = this.f7568b - 1;
        this.f7568b = i;
        return this.f8115d.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7568b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
