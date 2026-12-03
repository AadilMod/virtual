package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class kh3 extends ah3 {

    /* JADX INFO: renamed from: o */
    public static final kh3 f6791o;

    /* JADX INFO: renamed from: n */
    public final transient lg3 f6792n;

    static {
        tf3 tf3Var = lg3.f7235d;
        f6791o = new kh3(gh3.f4523m, dh3.f3000b);
    }

    public kh3(lg3 lg3Var, Comparator comparator) {
        super(comparator);
        this.f6792n = lg3Var;
    }

    /* JADX INFO: renamed from: C */
    public final int m4786C(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f6792n, obj, this.f278f);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: D */
    public final int m4787D(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f6792n, obj, this.f278f);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: E */
    public final kh3 m4788E(int i, int i2) {
        lg3 lg3Var = this.f6792n;
        if (i == 0) {
            if (i2 == lg3Var.size()) {
                return this;
            }
            i = 0;
        }
        Comparator comparator = this.f278f;
        return i < i2 ? new kh3(lg3Var.subList(i, i2), comparator) : ah3.m218B(comparator);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: a */
    public final int mo3390a(Object[] objArr) {
        return this.f6792n.mo3390a(objArr);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iM4787D = m4787D(obj, true);
        lg3 lg3Var = this.f6792n;
        if (iM4787D == lg3Var.size()) {
            return null;
        }
        return lg3Var.get(iM4787D);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f6792n, obj, this.f278f) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Comparator comparator = this.f278f;
        if (!zx0.m9285G(collection, comparator) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        tf3 tf3VarListIterator = this.f6792n.listIterator(0);
        Iterator it = collection.iterator();
        if (tf3VarListIterator.hasNext()) {
            Object next = it.next();
            Object next2 = tf3VarListIterator.next();
            while (true) {
                try {
                    int iCompare = comparator.compare(next2, next);
                    if (iCompare >= 0) {
                        if (iCompare != 0) {
                            break;
                        }
                        if (!it.hasNext()) {
                            return true;
                        }
                        next = it.next();
                    } else {
                        if (!tf3VarListIterator.hasNext()) {
                            break;
                        }
                        next2 = tf3VarListIterator.next();
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: d */
    public final int mo3391d() {
        return this.f6792n.mo3391d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f6792n.mo4475x().listIterator(0);
    }

    @Override // p000.qg3, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            lg3 lg3Var = this.f6792n;
            if (lg3Var.size() == set.size()) {
                if (isEmpty()) {
                    return true;
                }
                Comparator comparator = this.f278f;
                if (!zx0.m9285G(set, comparator)) {
                    return containsAll(set);
                }
                Iterator it = set.iterator();
                try {
                    tf3 tf3VarListIterator = lg3Var.listIterator(0);
                    while (tf3VarListIterator.hasNext()) {
                        Object next = tf3VarListIterator.next();
                        Object next2 = it.next();
                        if (next2 == null || comparator.compare(next, next2) != 0) {
                        }
                    }
                    return true;
                } catch (ClassCastException | NoSuchElementException unused) {
                }
            }
        }
        return false;
    }

    @Override // p000.ah3, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.f6792n.get(0);
        }
        p41.m6411k();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iM4786C = m4786C(obj, true) - 1;
        if (iM4786C == -1) {
            return null;
        }
        return this.f6792n.get(iM4786C);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iM4787D = m4787D(obj, false);
        lg3 lg3Var = this.f6792n;
        if (iM4787D == lg3Var.size()) {
            return null;
        }
        return lg3Var.get(iM4787D);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f6792n.listIterator(0);
    }

    @Override // p000.ah3, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            p41.m6411k();
            return null;
        }
        lg3 lg3Var = this.f6792n;
        return lg3Var.get(lg3Var.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iM4786C = m4786C(obj, false) - 1;
        if (iM4786C == -1) {
            return null;
        }
        return this.f6792n.get(iM4786C);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: s */
    public final int mo2219s() {
        return this.f6792n.mo2219s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6792n.size();
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: u */
    public final AbstractC0878tk mo4104u() {
        return this.f6792n.listIterator(0);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: v */
    public final Object[] mo3392v() {
        return this.f6792n.mo3392v();
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: x */
    public final lg3 mo4789x() {
        return this.f6792n;
    }
}
