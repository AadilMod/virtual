package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class je1 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final ArrayList f6163a;

    /* JADX INFO: renamed from: b */
    public final xv2 f6164b;

    public je1(ArrayList arrayList, xv2 xv2Var) {
        this.f6163a = arrayList;
        this.f6164b = xv2Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object obj = this.f6163a.get(i);
        this.f6164b.getClass();
        return ((ox1) obj).f10015a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f6163a.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new ie1(this, this.f6163a.listIterator(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object objRemove = this.f6163a.remove(i);
        this.f6164b.getClass();
        return ((ox1) objRemove).f10015a;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        this.f6163a.subList(i, i2).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6163a.size();
    }
}
