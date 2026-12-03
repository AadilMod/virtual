package p000;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: za */
/* JADX INFO: loaded from: classes.dex */
public final class C1090za extends b41 {

    /* JADX INFO: renamed from: a */
    public final Object[] f15328a;

    /* JADX INFO: renamed from: b */
    public final Object[] f15329b;

    /* JADX INFO: renamed from: c */
    public final Comparator f15330c;

    public C1090za(Comparator comparator) {
        this.f15328a = new Object[0];
        this.f15329b = new Object[0];
        this.f15330c = comparator;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: a */
    public final boolean mo907a(Object obj) {
        return m9092z(obj) != -1;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: d */
    public final Object mo908d(Comparable comparable) {
        int iM9092z = m9092z(comparable);
        if (iM9092z != -1) {
            return this.f15329b[iM9092z];
        }
        return null;
    }

    @Override // p000.b41
    public final boolean isEmpty() {
        return this.f15328a.length == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1053ya(this, 0, false);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: p */
    public final Iterator mo909p() {
        return new C1053ya(this, this.f15328a.length - 1, true);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: q */
    public final Comparator mo910q() {
        return this.f15330c;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: s */
    public final Object mo911s() {
        Object[] objArr = this.f15328a;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // p000.b41
    public final int size() {
        return this.f15328a.length;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: t */
    public final Object mo912t() {
        Object[] objArr = this.f15328a;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: u */
    public final Object mo913u(Object obj) {
        int iM9092z = m9092z(obj);
        if (iM9092z == -1) {
            pt1.m6581o("Can't find predecessor of nonexistent key");
            return null;
        }
        if (iM9092z <= 0) {
            return null;
        }
        return this.f15328a[iM9092z - 1];
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: v */
    public final void mo914v(xk1 xk1Var) {
        int i = 0;
        while (true) {
            Object[] objArr = this.f15328a;
            if (i >= objArr.length) {
                return;
            }
            xk1Var.mo590I(objArr[i], this.f15329b[i]);
            i++;
        }
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: w */
    public final b41 mo915w(Object obj, Object obj2) {
        int iM9092z = m9092z(obj);
        Comparator comparator = this.f15330c;
        Object[] objArr = this.f15329b;
        Object[] objArr2 = this.f15328a;
        if (iM9092z != -1) {
            if (objArr2[iM9092z] == obj && objArr[iM9092z] == obj2) {
                return this;
            }
            int length = objArr2.length;
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr3[iM9092z] = obj;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[length2];
            System.arraycopy(objArr, 0, objArr4, 0, length2);
            objArr4[iM9092z] = obj2;
            return new C1090za(comparator, objArr3, objArr4);
        }
        if (objArr2.length > 25) {
            HashMap map = new HashMap(objArr2.length + 1);
            for (int i = 0; i < objArr2.length; i++) {
                map.put(objArr2[i], objArr[i]);
            }
            map.put(obj, obj2);
            return if2.m4026o(new ArrayList(map.keySet()), map, comparator);
        }
        int i2 = 0;
        while (i2 < objArr2.length && comparator.compare(objArr2[i2], obj) < 0) {
            i2++;
        }
        int length3 = objArr2.length + 1;
        Object[] objArr5 = new Object[length3];
        System.arraycopy(objArr2, 0, objArr5, 0, i2);
        objArr5[i2] = obj;
        int i3 = i2 + 1;
        System.arraycopy(objArr2, i2, objArr5, i3, (length3 - i2) - 1);
        int length4 = objArr.length + 1;
        Object[] objArr6 = new Object[length4];
        System.arraycopy(objArr, 0, objArr6, 0, i2);
        objArr6[i2] = obj2;
        System.arraycopy(objArr, i2, objArr6, i3, (length4 - i2) - 1);
        return new C1090za(comparator, objArr5, objArr6);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: x */
    public final Iterator mo916x(Object obj) {
        int i = 0;
        while (true) {
            Object[] objArr = this.f15328a;
            if (i >= objArr.length || this.f15330c.compare(objArr[i], obj) >= 0) {
                break;
            }
            i++;
        }
        return new C1053ya(this, i, false);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: y */
    public final b41 mo917y(Object obj) {
        int iM9092z = m9092z(obj);
        if (iM9092z == -1) {
            return this;
        }
        Object[] objArr = this.f15328a;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, iM9092z);
        int i = iM9092z + 1;
        System.arraycopy(objArr, i, objArr2, iM9092z, length - iM9092z);
        Object[] objArr3 = this.f15329b;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, iM9092z);
        System.arraycopy(objArr3, i, objArr4, iM9092z, length2 - iM9092z);
        return new C1090za(this.f15330c, objArr2, objArr4);
    }

    /* JADX INFO: renamed from: z */
    public final int m9092z(Object obj) {
        int i = 0;
        for (Object obj2 : this.f15328a) {
            if (this.f15330c.compare(obj, obj2) == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public C1090za(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f15328a = objArr;
        this.f15329b = objArr2;
        this.f15330c = comparator;
    }
}
