package p000;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ha */
/* JADX INFO: loaded from: classes.dex */
public final class C0416ha extends AbstractC0858t0 {

    /* JADX INFO: renamed from: d */
    public static final Object[] f4883d = new Object[0];

    /* JADX INFO: renamed from: a */
    public int f4884a;

    /* JADX INFO: renamed from: b */
    public Object[] f4885b = f4883d;

    /* JADX INFO: renamed from: c */
    public int f4886c;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.f4886c;
        if (i < 0 || i > i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        m3664y();
        m3659t(this.f4886c + 1);
        int iM3663x = m3663x(this.f4884a + i);
        int i3 = this.f4886c;
        if (i < ((i3 + 1) >> 1)) {
            if (iM3663x == 0) {
                Object[] objArr = this.f4885b;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iM3663x - 1;
            }
            int length2 = this.f4884a;
            if (length2 == 0) {
                Object[] objArr2 = this.f4885b;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.f4884a;
            Object[] objArr3 = this.f4885b;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                AbstractC0380gb.m3310T(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                AbstractC0380gb.m3310T(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.f4885b;
                objArr4[objArr4.length - 1] = objArr4[0];
                AbstractC0380gb.m3310T(0, 1, length + 1, objArr4, objArr4);
            }
            this.f4885b[length] = obj;
            this.f4884a = i4;
        } else {
            int iM3663x2 = m3663x(i3 + this.f4884a);
            Object[] objArr5 = this.f4885b;
            if (iM3663x < iM3663x2) {
                AbstractC0380gb.m3310T(iM3663x + 1, iM3663x, iM3663x2, objArr5, objArr5);
            } else {
                AbstractC0380gb.m3310T(1, 0, iM3663x2, objArr5, objArr5);
                Object[] objArr6 = this.f4885b;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC0380gb.m3310T(iM3663x + 1, iM3663x, objArr6.length - 1, objArr6, objArr6);
            }
            this.f4885b[iM3663x] = obj;
        }
        this.f4886c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.f4886c;
        if (i < 0 || i > i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.f4886c) {
            return addAll(collection);
        }
        m3664y();
        m3659t(collection.size() + this.f4886c);
        int iM3663x = m3663x(this.f4886c + this.f4884a);
        int iM3663x2 = m3663x(this.f4884a + i);
        int size = collection.size();
        if (i >= ((this.f4886c + 1) >> 1)) {
            int i3 = iM3663x2 + size;
            Object[] objArr = this.f4885b;
            if (iM3663x2 < iM3663x) {
                int i4 = size + iM3663x;
                if (i4 <= objArr.length) {
                    AbstractC0380gb.m3310T(i3, iM3663x2, iM3663x, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    AbstractC0380gb.m3310T(i3 - objArr.length, iM3663x2, iM3663x, objArr, objArr);
                } else {
                    int length = iM3663x - (i4 - objArr.length);
                    AbstractC0380gb.m3310T(0, length, iM3663x, objArr, objArr);
                    Object[] objArr2 = this.f4885b;
                    AbstractC0380gb.m3310T(i3, iM3663x2, length, objArr2, objArr2);
                }
            } else {
                AbstractC0380gb.m3310T(size, 0, iM3663x, objArr, objArr);
                Object[] objArr3 = this.f4885b;
                if (i3 >= objArr3.length) {
                    AbstractC0380gb.m3310T(i3 - objArr3.length, iM3663x2, objArr3.length, objArr3, objArr3);
                } else {
                    AbstractC0380gb.m3310T(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.f4885b;
                    AbstractC0380gb.m3310T(i3, iM3663x2, objArr4.length - size, objArr4, objArr4);
                }
            }
            m3658s(iM3663x2, collection);
            return true;
        }
        int i5 = this.f4884a;
        int length2 = i5 - size;
        Object[] objArr5 = this.f4885b;
        if (iM3663x2 < i5) {
            AbstractC0380gb.m3310T(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.f4885b;
            if (size >= iM3663x2) {
                AbstractC0380gb.m3310T(objArr6.length - size, 0, iM3663x2, objArr6, objArr6);
            } else {
                AbstractC0380gb.m3310T(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.f4885b;
                AbstractC0380gb.m3310T(0, size, iM3663x2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            AbstractC0380gb.m3310T(length2, i5, iM3663x2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iM3663x2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                AbstractC0380gb.m3310T(length2, i5, iM3663x2, objArr5, objArr5);
            } else {
                AbstractC0380gb.m3310T(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.f4885b;
                AbstractC0380gb.m3310T(0, this.f4884a + length3, iM3663x2, objArr8, objArr8);
            }
        }
        this.f4884a = length2;
        m3658s(m3661v(iM3663x2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m3664y();
        m3659t(this.f4886c + 1);
        int length = this.f4884a;
        if (length == 0) {
            Object[] objArr = this.f4885b;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.f4884a = i;
        this.f4885b[i] = obj;
        this.f4886c++;
    }

    public final void addLast(Object obj) {
        m3664y();
        m3659t(mo3656d() + 1);
        this.f4885b[m3663x(mo3656d() + this.f4884a)] = obj;
        this.f4886c = mo3656d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m3664y();
            m3662w(this.f4884a, m3663x(mo3656d() + this.f4884a));
        }
        this.f4884a = 0;
        this.f4886c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p000.AbstractC0858t0
    /* JADX INFO: renamed from: d */
    public final int mo3656d() {
        return this.f4886c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iMo3656d = mo3656d();
        if (i >= 0 && i < iMo3656d) {
            return this.f4885b[m3663x(this.f4884a + i)];
        }
        p41.m6406e(li2.m5065f("index: ", i, iMo3656d, ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iM3663x = m3663x(mo3656d() + this.f4884a);
        int length = this.f4884a;
        if (length < iM3663x) {
            while (length < iM3663x) {
                if (mb1.m5298b(obj, this.f4885b[length])) {
                    i = this.f4884a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f4884a) < iM3663x) {
            return -1;
        }
        int length2 = this.f4885b.length;
        while (length < length2) {
            if (mb1.m5298b(obj, this.f4885b[length])) {
                i = this.f4884a;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iM3663x; i2++) {
            if (mb1.m5298b(obj, this.f4885b[i2])) {
                length = i2 + this.f4885b.length;
                i = this.f4884a;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo3656d() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iM3663x = m3663x(this.f4886c + this.f4884a);
        int i2 = this.f4884a;
        if (i2 < iM3663x) {
            length = iM3663x - 1;
            if (i2 <= length) {
                while (!mb1.m5298b(obj, this.f4885b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.f4884a;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.f4884a >= iM3663x) {
            do {
                iM3663x--;
                objArr = this.f4885b;
                if (-1 >= iM3663x) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.f4884a;
                    if (i3 <= length) {
                        while (!mb1.m5298b(obj, this.f4885b[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.f4884a;
                    }
                }
                return length - i;
            } while (!mb1.m5298b(obj, objArr[iM3663x]));
            length = iM3663x + this.f4885b.length;
            i = this.f4884a;
            return length - i;
        }
        return -1;
    }

    @Override // p000.AbstractC0858t0
    /* JADX INFO: renamed from: q */
    public final Object mo3657q(int i) {
        int i2 = this.f4886c;
        if (i < 0 || i >= i2) {
            p41.m6406e(li2.m5065f("index: ", i, i2, ", size: "));
            return null;
        }
        if (i == mo3656d() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        m3664y();
        int iM3663x = m3663x(this.f4884a + i);
        Object[] objArr = this.f4885b;
        Object obj = objArr[iM3663x];
        int i3 = this.f4886c >> 1;
        int i4 = this.f4884a;
        if (i < i3) {
            if (iM3663x >= i4) {
                AbstractC0380gb.m3310T(i4 + 1, i4, iM3663x, objArr, objArr);
            } else {
                AbstractC0380gb.m3310T(1, 0, iM3663x, objArr, objArr);
                Object[] objArr2 = this.f4885b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.f4884a;
                AbstractC0380gb.m3310T(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f4885b;
            int i6 = this.f4884a;
            objArr3[i6] = null;
            this.f4884a = m3660u(i6);
        } else {
            int iM3663x2 = m3663x((mo3656d() - 1) + i4);
            Object[] objArr4 = this.f4885b;
            if (iM3663x <= iM3663x2) {
                AbstractC0380gb.m3310T(iM3663x, iM3663x + 1, iM3663x2 + 1, objArr4, objArr4);
            } else {
                AbstractC0380gb.m3310T(iM3663x, iM3663x + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f4885b;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC0380gb.m3310T(0, 1, iM3663x2 + 1, objArr5, objArr5);
            }
            this.f4885b[iM3663x2] = null;
        }
        this.f4886c--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo3657q(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM3663x;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f4885b.length != 0) {
            int iM3663x2 = m3663x(this.f4886c + this.f4884a);
            int i = this.f4884a;
            if (i < iM3663x2) {
                iM3663x = i;
                while (true) {
                    objArr = this.f4885b;
                    if (i >= iM3663x2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f4885b[iM3663x] = obj;
                        iM3663x++;
                    }
                    i++;
                }
                AbstractC0380gb.m3314X(iM3663x, iM3663x2, objArr);
            } else {
                int length = this.f4885b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f4885b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f4885b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iM3663x = m3663x(i2);
                for (int i3 = 0; i3 < iM3663x2; i3++) {
                    Object[] objArr3 = this.f4885b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f4885b[iM3663x] = obj3;
                        iM3663x = m3660u(iM3663x);
                    }
                }
                z = z2;
            }
            if (z) {
                m3664y();
                this.f4886c = m3661v(iM3663x - this.f4884a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m3664y();
        Object[] objArr = this.f4885b;
        int i = this.f4884a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f4884a = m3660u(i);
        this.f4886c = mo3656d() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m3664y();
        int iM3663x = m3663x((size() - 1) + this.f4884a);
        Object[] objArr = this.f4885b;
        Object obj = objArr[iM3663x];
        objArr[iM3663x] = null;
        this.f4886c = mo3656d() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        yx0.m8962c(i, i2, this.f4886c);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.f4886c) {
            clear();
            return;
        }
        if (i3 == 1) {
            mo3657q(i);
            return;
        }
        m3664y();
        int i4 = this.f4886c - i2;
        int i5 = this.f4884a;
        if (i < i4) {
            int iM3663x = m3663x((i - 1) + i5);
            int iM3663x2 = m3663x(this.f4884a + (i2 - 1));
            while (i > 0) {
                int i6 = iM3663x + 1;
                int iMin = Math.min(i, Math.min(i6, iM3663x2 + 1));
                Object[] objArr = this.f4885b;
                int i7 = iM3663x2 - iMin;
                int i8 = iM3663x - iMin;
                AbstractC0380gb.m3310T(i7 + 1, i8 + 1, i6, objArr, objArr);
                iM3663x = m3661v(i8);
                iM3663x2 = m3661v(i7);
                i -= iMin;
            }
            int iM3663x3 = m3663x(this.f4884a + i3);
            m3662w(this.f4884a, iM3663x3);
            this.f4884a = iM3663x3;
        } else {
            int iM3663x4 = m3663x(i5 + i2);
            int iM3663x5 = m3663x(this.f4884a + i);
            int i9 = this.f4886c;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f4885b;
                i2 = Math.min(i9, Math.min(objArr2.length - iM3663x4, objArr2.length - iM3663x5));
                Object[] objArr3 = this.f4885b;
                int i10 = iM3663x4 + i2;
                AbstractC0380gb.m3310T(iM3663x5, iM3663x4, i10, objArr3, objArr3);
                iM3663x4 = m3663x(i10);
                iM3663x5 = m3663x(iM3663x5 + i2);
            }
            int iM3663x6 = m3663x(this.f4886c + this.f4884a);
            m3662w(m3661v(iM3663x6 - i3), iM3663x6);
        }
        this.f4886c -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM3663x;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f4885b.length != 0) {
            int iM3663x2 = m3663x(this.f4886c + this.f4884a);
            int i = this.f4884a;
            if (i < iM3663x2) {
                iM3663x = i;
                while (true) {
                    objArr = this.f4885b;
                    if (i >= iM3663x2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.f4885b[iM3663x] = obj;
                        iM3663x++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                AbstractC0380gb.m3314X(iM3663x, iM3663x2, objArr);
            } else {
                int length = this.f4885b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f4885b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.f4885b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM3663x = m3663x(i2);
                for (int i3 = 0; i3 < iM3663x2; i3++) {
                    Object[] objArr3 = this.f4885b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.f4885b[iM3663x] = obj3;
                        iM3663x = m3660u(iM3663x);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m3664y();
                this.f4886c = m3661v(iM3663x - this.f4884a);
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: s */
    public final void m3658s(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f4885b.length;
        while (i < length && it.hasNext()) {
            this.f4885b[i] = it.next();
            i++;
        }
        int i2 = this.f4884a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f4885b[i3] = it.next();
        }
        this.f4886c = collection.size() + this.f4886c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iMo3656d = mo3656d();
        if (i < 0 || i >= iMo3656d) {
            p41.m6406e(li2.m5065f("index: ", i, iMo3656d, ", size: "));
            return null;
        }
        int iM3663x = m3663x(this.f4884a + i);
        Object[] objArr = this.f4885b;
        Object obj2 = objArr[iM3663x];
        objArr[iM3663x] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: t */
    public final void m3659t(int i) {
        if (i < 0) {
            C0933v1.m7860g("Deque is too big.");
            return;
        }
        Object[] objArr = this.f4885b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f4883d) {
            if (i < 10) {
                i = 10;
            }
            this.f4885b = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        AbstractC0380gb.m3310T(0, this.f4884a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f4885b;
        int length2 = objArr3.length;
        int i3 = this.f4884a;
        AbstractC0380gb.m3310T(length2 - i3, 0, i3, objArr3, objArr2);
        this.f4884a = 0;
        this.f4885b = objArr2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.f4886c;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iM3663x = m3663x(this.f4886c + this.f4884a);
        int i2 = this.f4884a;
        if (i2 < iM3663x) {
            AbstractC0380gb.m3311U(i2, iM3663x, 2, this.f4885b, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f4885b;
            AbstractC0380gb.m3310T(0, this.f4884a, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f4885b;
            AbstractC0380gb.m3310T(objArr3.length - this.f4884a, 0, iM3663x, objArr3, objArr);
        }
        int i3 = this.f4886c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: u */
    public final int m3660u(int i) {
        Object[] objArr = this.f4885b;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    /* JADX INFO: renamed from: v */
    public final int m3661v(int i) {
        return i < 0 ? i + this.f4885b.length : i;
    }

    /* JADX INFO: renamed from: w */
    public final void m3662w(int i, int i2) {
        Object[] objArr = this.f4885b;
        if (i < i2) {
            AbstractC0380gb.m3314X(i, i2, objArr);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            AbstractC0380gb.m3314X(0, i2, this.f4885b);
        }
    }

    /* JADX INFO: renamed from: x */
    public final int m3663x(int i) {
        Object[] objArr = this.f4885b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    /* JADX INFO: renamed from: y */
    public final void m3664y() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo3656d()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        m3664y();
        m3659t(collection.size() + mo3656d());
        m3658s(m3663x(mo3656d() + this.f4884a), collection);
        return true;
    }
}
