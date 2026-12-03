package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: sa */
/* JADX INFO: loaded from: classes.dex */
public final class C0830sa implements Set {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0942va f11881a;

    public C0830sa(C0942va c0942va) {
        this.f11881a = c0942va;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f11881a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11881a.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f11881a.m7958l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C0942va c0942va = this.f11881a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return c0942va.f277c == set.size() && c0942va.m7958l(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C0942va c0942va = this.f11881a;
        int iHashCode = 0;
        for (int i = c0942va.f277c - 1; i >= 0; i--) {
            Object objM213g = c0942va.m213g(i);
            iHashCode += objM213g == null ? 0 : objM213g.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f11881a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0793ra(this.f11881a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C0942va c0942va = this.f11881a;
        int iM211e = c0942va.m211e(obj);
        if (iM211e < 0) {
            return false;
        }
        c0942va.mo215i(iM211e);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f11881a.m7959m(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0942va c0942va = this.f11881a;
        int i = c0942va.f277c;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(c0942va.m213g(i2))) {
                c0942va.mo215i(i2);
            }
        }
        return i != c0942va.f277c;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f11881a.f277c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0942va c0942va = this.f11881a;
        int i = c0942va.f277c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0942va.m213g(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C0942va c0942va = this.f11881a;
        int i = c0942va.f277c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0942va.m213g(i2);
        }
        return objArr;
    }
}
