package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class ie1 implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a */
    public final ListIterator f5494a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ je1 f5495b;

    public ie1(je1 je1Var, ListIterator listIterator) {
        this.f5495b = je1Var;
        listIterator.getClass();
        this.f5494a = listIterator;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4012a(Object obj) {
        this.f5495b.f6164b.getClass();
        return ((ox1) obj).f10015a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5494a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5494a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return m4012a(this.f5494a.next());
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5494a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return m4012a(this.f5494a.previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5494a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f5494a.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
