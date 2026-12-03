package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: ua */
/* JADX INFO: loaded from: classes.dex */
public final class C0905ua implements Collection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0942va f12713a;

    public C0905ua(C0942va c0942va) {
        this.f12713a = c0942va;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f12713a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f12713a.m208b(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f12713a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0793ra(this.f12713a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C0942va c0942va = this.f12713a;
        int iM208b = c0942va.m208b(obj);
        if (iM208b < 0) {
            return false;
        }
        c0942va.mo215i(iM208b);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0942va c0942va = this.f12713a;
        int i = c0942va.f277c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(c0942va.m217k(i2))) {
                c0942va.mo215i(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0942va c0942va = this.f12713a;
        int i = c0942va.f277c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(c0942va.m217k(i2))) {
                c0942va.mo215i(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f12713a.f277c;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0942va c0942va = this.f12713a;
        int i = c0942va.f277c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0942va.m217k(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C0942va c0942va = this.f12713a;
        int i = c0942va.f277c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0942va.m217k(i2);
        }
        return objArr;
    }
}
