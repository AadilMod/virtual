package p000;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes.dex */
public abstract class u93 extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final Object[] f12710b = new Object[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f12711c = new Object[0];

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12712a;

    /* JADX INFO: renamed from: a */
    public int mo3390a(Object[] objArr) {
        AbstractC0878tk abstractC0878tkMo4104u = mo4104u();
        int i = 0;
        while (abstractC0878tkMo4104u.hasNext()) {
            objArr[i] = abstractC0878tkMo4104u.next();
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public int mo3391d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: q */
    public Object[] mo2218q() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: s */
    public int mo2219s() {
        switch (this.f12712a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        switch (this.f12712a) {
            case 0:
                break;
        }
        return Spliterators.spliterator(this, 1296);
    }

    /* JADX INFO: renamed from: t */
    public int mo2220t() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f12712a) {
            case 0:
                objArr.getClass();
                int size = size();
                int length = objArr.length;
                if (length < size) {
                    Object[] objArrMo2218q = mo2218q();
                    if (objArrMo2218q != null) {
                        return Arrays.copyOfRange(objArrMo2218q, mo2219s(), mo2220t(), objArr.getClass());
                    }
                    if (length != 0) {
                        objArr = Arrays.copyOf(objArr, 0);
                    }
                    objArr = Arrays.copyOf(objArr, size);
                } else if (length > size) {
                    objArr[size] = null;
                }
                mo2221w(objArr);
                return objArr;
            default:
                objArr.getClass();
                int size2 = size();
                int length2 = objArr.length;
                if (length2 < size2) {
                    Object[] objArrMo3392v = mo3392v();
                    if (objArrMo3392v != null) {
                        return Arrays.copyOfRange(objArrMo3392v, mo2219s(), mo3391d(), objArr.getClass());
                    }
                    if (length2 != 0) {
                        objArr = Arrays.copyOf(objArr, 0);
                    }
                    objArr = Arrays.copyOf(objArr, size2);
                } else if (length2 > size2) {
                    objArr[size2] = null;
                }
                mo3390a(objArr);
                return objArr;
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract AbstractC0878tk mo4104u();

    /* JADX INFO: renamed from: v */
    public Object[] mo3392v() {
        return null;
    }

    /* JADX INFO: renamed from: w */
    public abstract int mo2221w(Object[] objArr);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        switch (this.f12712a) {
            case 0:
                return toArray(f12710b);
            default:
                return toArray(f12711c);
        }
    }
}
