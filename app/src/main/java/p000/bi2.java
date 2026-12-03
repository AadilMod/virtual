package p000;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bi2 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f1299f = 0;

    /* JADX INFO: renamed from: d */
    public volatile C0756qa f1303d;

    /* JADX INFO: renamed from: c */
    public boolean f1302c = false;

    /* JADX INFO: renamed from: a */
    public Object[] f1300a = null;

    /* JADX INFO: renamed from: b */
    public int f1301b = 0;

    /* JADX INFO: renamed from: e */
    public volatile boolean f1304e = true;

    /* JADX INFO: renamed from: b */
    public final void m1060b() {
        int i = this.f1301b - 1;
        if (i < 0) {
            return;
        }
        li2.m5077r(this.f1300a[i >>> 1]);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m1061c() {
        if (this.f1302c) {
            pt1.m6570b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m1061c();
        if (this.f1301b != 0) {
            this.f1300a = null;
            this.f1301b = 0;
            this.f1304e = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null) {
            qm0.m6792b();
            return false;
        }
        m1063e();
        m1060b();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m1062d(int i) {
        Object[] objArr = this.f1300a;
        if (objArr == null || objArr.length == 0) {
            this.f1300a = new Object[Math.max(16, i)];
            return;
        }
        if (i > objArr.length) {
            if (!this.f1304e) {
                m1063e();
                if (i <= this.f1300a.length) {
                    return;
                }
            }
            Object[] objArr2 = this.f1300a;
            int length = objArr2.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i - 2147483639 > 0) {
                i = 2147483639;
            }
            this.f1300a = Arrays.copyOf(objArr2, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1063e() {
        if (this.f1302c || this.f1304e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f1304e) {
                    return;
                }
                int i = this.f1301b;
                if (i <= 1) {
                    return;
                }
                int i2 = 0;
                Arrays.sort(this.f1300a, 0, i);
                int i3 = 0;
                while (true) {
                    int i4 = this.f1301b;
                    if (i2 >= i4) {
                        if (i3 < i4) {
                            this.f1301b = i3;
                            Object[] objArr = this.f1300a;
                            Arrays.fill(objArr, i3, objArr.length, (Object) null);
                        }
                        this.f1304e = true;
                        return;
                    }
                    Object[] objArr2 = this.f1300a;
                    li2.m5077r(objArr2[i2]);
                    if (i3 > 0) {
                        li2.m5077r(objArr2[i3 - 1]);
                        throw null;
                    }
                    objArr2[i3] = null;
                    i3++;
                    i2++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        m1063e();
        if (this.f1303d == null) {
            this.f1303d = new C0756qa(this, 1);
        }
        return this.f1303d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi2)) {
            return super.equals(obj);
        }
        bi2 bi2Var = (bi2) obj;
        m1063e();
        int i = this.f1301b;
        bi2Var.m1063e();
        if (i != bi2Var.f1301b) {
            return false;
        }
        Object[] objArr = this.f1300a;
        Object[] objArr2 = bi2Var.f1300a;
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final xh2 m1064f() {
        m1063e();
        if (this.f1301b <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        li2.m5077r(this.f1300a[0]);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj != null) {
            qm0.m6792b();
            return null;
        }
        m1063e();
        m1060b();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        m1063e();
        int i = this.f1301b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f1300a[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f1301b == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        m1061c();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m1061c();
        boolean z = map instanceof bi2;
        int i = this.f1301b;
        if (z) {
            bi2 bi2Var = (bi2) map;
            m1062d(i + bi2Var.f1301b);
            int i2 = this.f1301b;
            if (i2 < bi2Var.f1301b + i2) {
                throw li2.m5064e(bi2Var.f1300a[0]);
            }
            return;
        }
        m1062d(map.size() + i);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                qm0.m6792b();
            } else {
                entry.getValue();
                m1061c();
                throw null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m1061c();
        m1063e();
        if (obj == null) {
            m1060b();
            return null;
        }
        qm0.m6792b();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        m1063e();
        return this.f1301b;
    }
}
