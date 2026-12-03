package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ls2 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final Iterator f7436a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ f70 f7437b;

    public ls2(f70 f70Var) {
        this.f7437b = f70Var;
        this.f7436a = ((qe2) f70Var.f3811b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7436a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((vt0) this.f7437b.f3812c).invoke(this.f7436a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
