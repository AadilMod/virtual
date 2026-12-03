package p000;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class fa2 implements ListIterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final ListIterator f3856a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yi1 f3857b;

    public fa2(yi1 yi1Var, int i) {
        this.f3857b = yi1Var;
        List list = (List) yi1Var.f14986b;
        if (i >= 0 && i <= yi1Var.mo3669d()) {
            this.f3856a = list.listIterator(yi1Var.mo3669d() - i);
            return;
        }
        StringBuilder sbM5072m = li2.m5072m("Position index ", i, " must be in range [");
        sbM5072m.append(new t61(0, yi1Var.mo3669d(), 1));
        sbM5072m.append("].");
        throw new IndexOutOfBoundsException(sbM5072m.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3856a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3856a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f3856a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return (this.f3857b.size() - 1) - this.f3856a.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f3856a.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.f3857b.size() - 1) - this.f3856a.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
