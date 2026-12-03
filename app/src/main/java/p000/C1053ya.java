package p000;

import java.util.AbstractMap;
import java.util.Iterator;

/* JADX INFO: renamed from: ya */
/* JADX INFO: loaded from: classes.dex */
public final class C1053ya implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f14804a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f14805b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1090za f14806c;

    public C1053ya(C1090za c1090za, int i, boolean z) {
        this.f14806c = c1090za;
        this.f14805b = z;
        this.f14804a = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f14804a;
        if (this.f14805b) {
            return i >= 0;
        }
        return i < this.f14806c.f15328a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1090za c1090za = this.f14806c;
        Object[] objArr = c1090za.f15328a;
        int i = this.f14804a;
        Object obj = objArr[i];
        Object obj2 = c1090za.f15329b[i];
        this.f14804a = this.f14805b ? i - 1 : i + 1;
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
    }
}
