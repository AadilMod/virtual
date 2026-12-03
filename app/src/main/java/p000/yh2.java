package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class yh2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f14979a;

    /* JADX INFO: renamed from: b */
    public Object f14980b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wh2 f14981c;

    public yh2(wh2 wh2Var, Comparable comparable, Object obj) {
        this.f14981c = wh2Var;
        this.f14979a = comparable;
        this.f14980b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f14979a.compareTo(((yh2) obj).f14979a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f14979a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f14980b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f14979a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f14980b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f14979a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f14980b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f14981c.m8265c();
        Object obj2 = this.f14980b;
        this.f14980b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f14979a + "=" + this.f14980b;
    }
}
