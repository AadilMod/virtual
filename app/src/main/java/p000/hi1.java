package p000;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class hi1 extends AbstractSet implements Set, ga1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4993a;

    /* JADX INFO: renamed from: b */
    public final gi1 f4994b;

    public /* synthetic */ hi1(gi1 gi1Var, int i) {
        this.f4993a = i;
        this.f4994b = gi1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f4993a) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.f4993a;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f4993a) {
            case 0:
                this.f4994b.clear();
                break;
            default:
                this.f4994b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.f4993a;
        gi1 gi1Var = this.f4994b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                gi1Var.getClass();
                int iM3399g = gi1Var.m3399g(entry.getKey());
                if (iM3399g < 0) {
                    return false;
                }
                Object[] objArr = gi1Var.f4529b;
                objArr.getClass();
                return mb1.m5298b(objArr[iM3399g], entry.getValue());
            default:
                return gi1Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f4993a) {
            case 0:
                collection.getClass();
                return this.f4994b.m3397e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f4993a) {
            case 0:
                break;
        }
        return this.f4994b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.f4993a;
        gi1 gi1Var = this.f4994b;
        switch (i) {
            case 0:
                gi1Var.getClass();
                return new ei1(gi1Var, 0);
            default:
                gi1Var.getClass();
                return new ei1(gi1Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.f4993a;
        gi1 gi1Var = this.f4994b;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    gi1Var.getClass();
                    gi1Var.m3395c();
                    int iM3399g = gi1Var.m3399g(entry.getKey());
                    if (iM3399g >= 0) {
                        Object[] objArr = gi1Var.f4529b;
                        objArr.getClass();
                        if (mb1.m5298b(objArr[iM3399g], entry.getValue())) {
                            gi1Var.m3403k(iM3399g);
                            return true;
                        }
                    }
                }
                return false;
            default:
                gi1Var.m3395c();
                int iM3399g2 = gi1Var.m3399g(obj);
                if (iM3399g2 < 0) {
                    return false;
                }
                gi1Var.m3403k(iM3399g2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.f4993a;
        gi1 gi1Var = this.f4994b;
        collection.getClass();
        switch (i) {
            case 0:
                gi1Var.m3395c();
                break;
            default:
                gi1Var.m3395c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.f4993a;
        gi1 gi1Var = this.f4994b;
        collection.getClass();
        switch (i) {
            case 0:
                gi1Var.m3395c();
                break;
            default:
                gi1Var.m3395c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4993a) {
            case 0:
                break;
            default:
                break;
        }
        return this.f4994b.f4536o;
    }
}
