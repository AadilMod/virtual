package p000;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gi1 implements Map, Serializable, ga1 {

    /* JADX INFO: renamed from: t */
    public static final gi1 f4527t;

    /* JADX INFO: renamed from: a */
    public Object[] f4528a;

    /* JADX INFO: renamed from: b */
    public Object[] f4529b;

    /* JADX INFO: renamed from: c */
    public int[] f4530c;

    /* JADX INFO: renamed from: d */
    public int[] f4531d;

    /* JADX INFO: renamed from: e */
    public int f4532e;

    /* JADX INFO: renamed from: f */
    public int f4533f;

    /* JADX INFO: renamed from: m */
    public int f4534m;

    /* JADX INFO: renamed from: n */
    public int f4535n;

    /* JADX INFO: renamed from: o */
    public int f4536o;

    /* JADX INFO: renamed from: p */
    public hi1 f4537p;

    /* JADX INFO: renamed from: q */
    public ii1 f4538q;

    /* JADX INFO: renamed from: r */
    public hi1 f4539r;

    /* JADX INFO: renamed from: s */
    public boolean f4540s;

    static {
        gi1 gi1Var = new gi1(0);
        gi1Var.f4540s = true;
        f4527t = gi1Var;
    }

    public gi1(int i) {
        if (i < 0) {
            pt1.m6581o("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.f4528a = objArr;
        this.f4529b = null;
        this.f4530c = iArr;
        this.f4531d = new int[iHighestOneBit];
        this.f4532e = 2;
        this.f4533f = 0;
        this.f4534m = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    /* JADX INFO: renamed from: b */
    public final int m3394b(Object obj) {
        m3395c();
        while (true) {
            int iM3401i = m3401i(obj);
            int i = this.f4532e * 2;
            int length = this.f4531d.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.f4531d;
                int i3 = iArr[iM3401i];
                if (i3 == 0) {
                    int i4 = this.f4533f;
                    Object[] objArr = this.f4528a;
                    if (i4 >= objArr.length) {
                        m3398f(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.f4533f = i5;
                    objArr[i4] = obj;
                    this.f4530c[i4] = iM3401i;
                    iArr[iM3401i] = i5;
                    this.f4536o++;
                    this.f4535n++;
                    if (i2 > this.f4532e) {
                        this.f4532e = i2;
                    }
                    return i4;
                }
                if (mb1.m5298b(this.f4528a[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    m3402j(this.f4531d.length * 2);
                    break;
                }
                iM3401i = iM3401i == 0 ? this.f4531d.length - 1 : iM3401i - 1;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3395c() {
        if (this.f4540s) {
            pt1.m6570b();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        m3395c();
        int i = this.f4533f - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.f4530c;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.f4531d[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        iw2.m4233E(0, this.f4533f, this.f4528a);
        Object[] objArr = this.f4529b;
        if (objArr != null) {
            iw2.m4233E(0, this.f4533f, objArr);
        }
        this.f4536o = 0;
        this.f4533f = 0;
        this.f4535n++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m3399g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m3400h(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m3396d(boolean z) {
        int i;
        Object[] objArr = this.f4529b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f4533f;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.f4530c;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.f4528a;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.f4531d[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        iw2.m4233E(i3, i, this.f4528a);
        if (objArr != null) {
            iw2.m4233E(i3, this.f4533f, objArr);
        }
        this.f4533f = i3;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3397e(Collection collection) {
        boolean zM5298b;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iM3399g = m3399g(entry.getKey());
                    if (iM3399g < 0) {
                        zM5298b = false;
                    } else {
                        Object[] objArr = this.f4529b;
                        objArr.getClass();
                        zM5298b = mb1.m5298b(objArr[iM3399g], entry.getValue());
                    }
                    if (!zM5298b) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        hi1 hi1Var = this.f4539r;
        if (hi1Var != null) {
            return hi1Var;
        }
        hi1 hi1Var2 = new hi1(this, 0);
        this.f4539r = hi1Var2;
        return hi1Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f4536o == map.size() && m3397e(map.entrySet());
    }

    /* JADX INFO: renamed from: f */
    public final void m3398f(int i) {
        Object[] objArr = this.f4528a;
        int length = objArr.length;
        int i2 = this.f4533f;
        int i3 = length - i2;
        int i4 = i2 - this.f4536o;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            m3396d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.f4528a = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.f4529b;
            this.f4529b = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.f4530c = Arrays.copyOf(this.f4530c, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.f4531d.length) {
                m3402j(iHighestOneBit);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m3399g(Object obj) {
        int iM3401i = m3401i(obj);
        int i = this.f4532e;
        while (true) {
            int i2 = this.f4531d[iM3401i];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (mb1.m5298b(this.f4528a[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iM3401i = iM3401i == 0 ? this.f4531d.length - 1 : iM3401i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iM3399g = m3399g(obj);
        if (iM3399g < 0) {
            return null;
        }
        Object[] objArr = this.f4529b;
        objArr.getClass();
        return objArr[iM3399g];
    }

    /* JADX INFO: renamed from: h */
    public final int m3400h(Object obj) {
        int i = this.f4533f;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.f4530c[i] >= 0) {
                Object[] objArr = this.f4529b;
                objArr.getClass();
                if (mb1.m5298b(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        ei1 ei1Var = new ei1(this, 0);
        int i = 0;
        while (ei1Var.hasNext()) {
            int i2 = ei1Var.f946a;
            gi1 gi1Var = (gi1) ei1Var.f949d;
            if (i2 >= gi1Var.f4533f) {
                p41.m6411k();
                return 0;
            }
            ei1Var.f946a = i2 + 1;
            ei1Var.f947b = i2;
            Object obj = gi1Var.f4528a[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = gi1Var.f4529b;
            objArr.getClass();
            Object obj2 = objArr[ei1Var.f947b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            ei1Var.m633j();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    /* JADX INFO: renamed from: i */
    public final int m3401i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f4534m;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f4536o == 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m3402j(int i) {
        int[] iArr;
        this.f4535n++;
        int i2 = 0;
        if (this.f4533f > this.f4536o) {
            m3396d(false);
        }
        this.f4531d = new int[i];
        this.f4534m = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.f4533f) {
            int i3 = i2 + 1;
            int iM3401i = m3401i(this.f4528a[i2]);
            int i4 = this.f4532e;
            while (true) {
                iArr = this.f4531d;
                if (iArr[iM3401i] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    C0933v1.m7860g("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iM3401i = iM3401i == 0 ? iArr.length - 1 : iM3401i - 1;
            }
            iArr[iM3401i] = i3;
            this.f4530c[i2] = iM3401i;
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3403k(int i) {
        int i2;
        int i3;
        int iM3401i;
        int[] iArr;
        Object[] objArr = this.f4528a;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.f4529b;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.f4530c[i];
        loop0: while (true) {
            int i4 = length;
            int i5 = 0;
            do {
                length = length == 0 ? this.f4531d.length - 1 : length - 1;
                int[] iArr2 = this.f4531d;
                i2 = iArr2[length];
                i5++;
                if (i5 > this.f4532e) {
                    iArr2[i4] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i4] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    iM3401i = m3401i(this.f4528a[i3]) - length;
                    iArr = this.f4531d;
                }
            } while ((iM3401i & (iArr.length - 1)) < i5);
            iArr[i4] = i2;
            this.f4530c[i3] = i4;
        }
        this.f4530c[i] = -1;
        this.f4536o--;
        this.f4535n++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        hi1 hi1Var = this.f4537p;
        if (hi1Var != null) {
            return hi1Var;
        }
        hi1 hi1Var2 = new hi1(this, 1);
        this.f4537p = hi1Var2;
        return hi1Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m3395c();
        int iM3394b = m3394b(obj);
        Object[] objArr = this.f4529b;
        if (objArr == null) {
            int length = this.f4528a.length;
            if (length < 0) {
                pt1.m6581o("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.f4529b = objArr;
        }
        if (iM3394b >= 0) {
            objArr[iM3394b] = obj2;
            return null;
        }
        int i = (-iM3394b) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        m3395c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        m3398f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iM3394b = m3394b(entry.getKey());
            Object[] objArr = this.f4529b;
            if (objArr == null) {
                int length = this.f4528a.length;
                if (length < 0) {
                    pt1.m6581o("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.f4529b = objArr;
                }
            }
            if (iM3394b >= 0) {
                objArr[iM3394b] = entry.getValue();
            } else {
                int i = (-iM3394b) - 1;
                if (!mb1.m5298b(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m3395c();
        int iM3399g = m3399g(obj);
        if (iM3399g < 0) {
            return null;
        }
        Object[] objArr = this.f4529b;
        objArr.getClass();
        Object obj2 = objArr[iM3399g];
        m3403k(iM3399g);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f4536o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f4536o * 3) + 2);
        sb.append("{");
        int i = 0;
        ei1 ei1Var = new ei1(this, 0);
        while (ei1Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = ei1Var.f946a;
            gi1 gi1Var = (gi1) ei1Var.f949d;
            if (i2 >= gi1Var.f4533f) {
                p41.m6411k();
                return null;
            }
            ei1Var.f946a = i2 + 1;
            ei1Var.f947b = i2;
            Object obj = gi1Var.f4528a[i2];
            if (obj == gi1Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = gi1Var.f4529b;
            objArr.getClass();
            Object obj2 = objArr[ei1Var.f947b];
            if (obj2 == gi1Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            ei1Var.m633j();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        ii1 ii1Var = this.f4538q;
        if (ii1Var != null) {
            return ii1Var;
        }
        ii1 ii1Var2 = new ii1(this);
        this.f4538q = ii1Var2;
        return ii1Var2;
    }
}
