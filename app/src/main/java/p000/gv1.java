package p000;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gv1 implements Map {

    /* JADX INFO: renamed from: a */
    public final HashMap f4705a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final double m3522b() {
        HashMap map = this.f4705a;
        if (map.isEmpty()) {
            return 0.0d;
        }
        Iterator it = map.values().iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            if (((fv1) it.next()).m3169d()) {
                i++;
            }
        }
        return (((double) i) / ((double) i2)) * 100.0d;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f4705a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f4705a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f4705a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f4705a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj == this || this.f4705a.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f4705a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f4705a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f4705a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f4705a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f4705a.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f4705a.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f4705a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f4705a.size();
    }

    public final String toString() {
        return this.f4705a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f4705a.values();
    }
}
