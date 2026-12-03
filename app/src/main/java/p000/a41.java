package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class a41 extends w31 implements Set {

    /* JADX INFO: renamed from: b */
    public transient y31 f55b;

    /* JADX INFO: renamed from: v */
    public static int m54v(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            wx0.m8383g("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: w */
    public static a41 m55w(int i, Object... objArr) {
        if (i == 0) {
            return u62.f12675o;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new qh2(obj);
        }
        int iM54v = m54v(i);
        Object[] objArr2 = new Object[iM54v];
        int i2 = iM54v - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                C0933v1.m7865l(hl0.m3740e(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iM5154J = lt2.m5154J(iHashCode);
            while (true) {
                int i6 = iM5154J & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM5154J++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new qh2(obj4);
        }
        if (m54v(i4) < iM54v / 2) {
            return m55w(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new u62(i3, i2, i4, objArr, objArr2);
    }

    /* JADX INFO: renamed from: x */
    public static a41 m56x(Collection collection) {
        if ((collection instanceof a41) && !(collection instanceof SortedSet)) {
            a41 a41Var = (a41) collection;
            if (!a41Var.mo5812u()) {
                return a41Var;
            }
        }
        Object[] array = collection.toArray();
        return m55w(array.length, array);
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: a */
    public y31 mo57a() {
        y31 y31Var = this.f55b;
        if (y31Var != null) {
            return y31Var;
        }
        y31 y31VarMo58y = mo58y();
        this.f55b = y31VarMo58y;
        return y31VarMo58y;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof a41) && (this instanceof u62) && (((a41) obj) instanceof u62) && hashCode() != obj.hashCode()) {
            return false;
        }
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (size() != set.size() || !containsAll(set)) {
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* JADX INFO: renamed from: y */
    public y31 mo58y() {
        Object[] array = toArray(w31.f13705a);
        zq0 zq0Var = y31.f14711b;
        return y31.m8728v(array.length, array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC0878tk iterator();
}
