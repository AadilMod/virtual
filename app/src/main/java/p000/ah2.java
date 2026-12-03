package p000;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ah2 {

    /* JADX INFO: renamed from: a */
    public int[] f275a;

    /* JADX INFO: renamed from: b */
    public Object[] f276b;

    /* JADX INFO: renamed from: c */
    public int f277c;

    public ah2(int i) {
        this.f275a = i == 0 ? v41.f13139b : new int[i];
        this.f276b = i == 0 ? v41.f13140c : new Object[i << 1];
    }

    /* JADX INFO: renamed from: b */
    public final int m208b(Object obj) {
        int i = this.f277c * 2;
        Object[] objArr = this.f276b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final void m209c(int i) {
        int i2 = this.f277c;
        int[] iArr = this.f275a;
        if (iArr.length < i) {
            this.f275a = Arrays.copyOf(iArr, i);
            this.f276b = Arrays.copyOf(this.f276b, i * 2);
        }
        if (this.f277c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f277c > 0) {
            this.f275a = v41.f13139b;
            this.f276b = v41.f13140c;
            this.f277c = 0;
        }
        if (this.f277c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m211e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m208b(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m210d(int i, Object obj) {
        int i2 = this.f277c;
        if (i2 == 0) {
            return -1;
        }
        int iM7885d = v41.m7885d(i2, i, this.f275a);
        if (iM7885d < 0 || mb1.m5298b(obj, this.f276b[iM7885d << 1])) {
            return iM7885d;
        }
        int i3 = iM7885d + 1;
        while (i3 < i2 && this.f275a[i3] == i) {
            if (mb1.m5298b(obj, this.f276b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM7885d - 1; i4 >= 0 && this.f275a[i4] == i; i4--) {
            if (mb1.m5298b(obj, this.f276b[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: e */
    public final int m211e(Object obj) {
        return obj == null ? m212f() : m210d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof ah2) {
                int i = this.f277c;
                if (i != ((ah2) obj).f277c) {
                    return false;
                }
                ah2 ah2Var = (ah2) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objM213g = m213g(i2);
                    Object objM217k = m217k(i2);
                    Object obj2 = ah2Var.get(objM213g);
                    if (objM217k == null) {
                        if (obj2 != null || !ah2Var.containsKey(objM213g)) {
                            return false;
                        }
                    } else if (!objM217k.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f277c != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.f277c;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objM213g2 = m213g(i4);
                Object objM217k2 = m217k(i4);
                Object obj3 = ((Map) obj).get(objM213g2);
                if (objM217k2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM213g2)) {
                        return false;
                    }
                } else if (!objM217k2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m212f() {
        int i = this.f277c;
        if (i == 0) {
            return -1;
        }
        int iM7885d = v41.m7885d(i, 0, this.f275a);
        if (iM7885d < 0 || this.f276b[iM7885d << 1] == null) {
            return iM7885d;
        }
        int i2 = iM7885d + 1;
        while (i2 < i && this.f275a[i2] == 0) {
            if (this.f276b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM7885d - 1; i3 >= 0 && this.f275a[i3] == 0; i3--) {
            if (this.f276b[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m213g(int i) {
        if (i >= 0 && i < this.f277c) {
            return this.f276b[i << 1];
        }
        C0933v1.m7864k(hl0.m3740e(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public Object get(Object obj) {
        int iM211e = m211e(obj);
        if (iM211e >= 0) {
            return this.f276b[(iM211e << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iM211e = m211e(obj);
        return iM211e >= 0 ? this.f276b[(iM211e << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public void mo214h(C0942va c0942va) {
        int i = c0942va.f277c;
        m209c(this.f277c + i);
        if (this.f277c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c0942va.m213g(i2), c0942va.m217k(i2));
            }
        } else if (i > 0) {
            AbstractC0380gb.m3309S(0, 0, i, c0942va.f275a, this.f275a);
            AbstractC0380gb.m3310T(0, 0, i << 1, c0942va.f276b, this.f276b);
            this.f277c = i;
        }
    }

    public int hashCode() {
        int[] iArr = this.f275a;
        Object[] objArr = this.f276b;
        int i = this.f277c;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public Object mo215i(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f277c)) {
            C0933v1.m7864k(hl0.m3740e(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.f276b;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.f275a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                AbstractC0380gb.m3309S(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.f276b;
                AbstractC0380gb.m3310T(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f276b;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.f275a = Arrays.copyOf(iArr, i7);
            this.f276b = Arrays.copyOf(this.f276b, i7 << 1);
            if (i2 != this.f277c) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                AbstractC0380gb.m3309S(0, 0, i, iArr, this.f275a);
                AbstractC0380gb.m3310T(0, 0, i3, objArr, this.f276b);
            }
            if (i < i4) {
                int i8 = i + 1;
                AbstractC0380gb.m3309S(i, i8, i2, iArr, this.f275a);
                AbstractC0380gb.m3310T(i3, i8 << 1, i2 << 1, objArr, this.f276b);
            }
        }
        if (i2 != this.f277c) {
            throw new ConcurrentModificationException();
        }
        this.f277c = i4;
        return obj;
    }

    public final boolean isEmpty() {
        return this.f277c <= 0;
    }

    /* JADX INFO: renamed from: j */
    public Object mo216j(int i, Object obj) {
        if (i < 0 || i >= this.f277c) {
            C0933v1.m7864k(hl0.m3740e(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f276b;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: k */
    public final Object m217k(int i) {
        if (i >= 0 && i < this.f277c) {
            return this.f276b[(i << 1) + 1];
        }
        C0933v1.m7864k(hl0.m3740e(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public Object put(Object obj, Object obj2) {
        int i = this.f277c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM210d = obj != null ? m210d(iHashCode, obj) : m212f();
        if (iM210d >= 0) {
            int i2 = (iM210d << 1) + 1;
            Object[] objArr = this.f276b;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iM210d;
        int[] iArr = this.f275a;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.f275a = Arrays.copyOf(iArr, i4);
            this.f276b = Arrays.copyOf(this.f276b, i4 << 1);
            if (i != this.f277c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.f275a;
            int i5 = i3 + 1;
            AbstractC0380gb.m3309S(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.f276b;
            AbstractC0380gb.m3310T(i5 << 1, i3 << 1, this.f277c << 1, objArr2, objArr2);
        }
        int i6 = this.f277c;
        if (i == i6) {
            int[] iArr3 = this.f275a;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.f276b;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.f277c = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iM211e = m211e(obj);
        if (iM211e < 0 || !mb1.m5298b(obj2, m217k(iM211e))) {
            return false;
        }
        mo215i(iM211e);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iM211e = m211e(obj);
        if (iM211e < 0 || !mb1.m5298b(obj2, m217k(iM211e))) {
            return false;
        }
        mo216j(iM211e, obj3);
        return true;
    }

    public final int size() {
        return this.f277c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f277c * 28);
        sb.append('{');
        int i = this.f277c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objM213g = m213g(i2);
            if (objM213g != sb) {
                sb.append(objM213g);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM217k = m217k(i2);
            if (objM217k != sb) {
                sb.append(objM217k);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iM211e = m211e(obj);
        if (iM211e >= 0) {
            return mo215i(iM211e);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iM211e = m211e(obj);
        if (iM211e >= 0) {
            return mo216j(iM211e, obj2);
        }
        return null;
    }
}
