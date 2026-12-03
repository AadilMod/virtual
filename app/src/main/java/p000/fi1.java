package p000;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fi1 implements Map.Entry, ga1 {

    /* JADX INFO: renamed from: a */
    public final gi1 f3989a;

    /* JADX INFO: renamed from: b */
    public final int f3990b;

    /* JADX INFO: renamed from: c */
    public final int f3991c;

    public fi1(gi1 gi1Var, int i) {
        gi1Var.getClass();
        this.f3989a = gi1Var;
        this.f3990b = i;
        this.f3991c = gi1Var.f4535n;
    }

    /* JADX INFO: renamed from: b */
    public final void m3085b() {
        if (this.f3989a.f4535n != this.f3991c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return mb1.m5298b(entry.getKey(), getKey()) && mb1.m5298b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m3085b();
        return this.f3989a.f4528a[this.f3990b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m3085b();
        Object[] objArr = this.f3989a.f4529b;
        objArr.getClass();
        return objArr[this.f3990b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m3085b();
        gi1 gi1Var = this.f3989a;
        gi1Var.m3395c();
        Object[] objArr = gi1Var.f4529b;
        if (objArr == null) {
            int length = gi1Var.f4528a.length;
            if (length < 0) {
                pt1.m6581o("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            gi1Var.f4529b = objArr;
        }
        int i = this.f3990b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
