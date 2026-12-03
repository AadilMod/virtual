package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xd3 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final xd3 f14361b;

    /* JADX INFO: renamed from: a */
    public boolean f14362a = true;

    static {
        xd3 xd3Var = new xd3();
        f14361b = xd3Var;
        xd3Var.f14362a = false;
    }

    /* JADX INFO: renamed from: c */
    public static int m8537c(Object obj) {
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof rd3)) {
                return obj.hashCode();
            }
            pt1.m6570b();
            return 0;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM7497a = td3.m7497a(length, bArr, 0, length);
        if (iM7497a == 0) {
            return 1;
        }
        return iM7497a;
    }

    /* JADX INFO: renamed from: b */
    public final xd3 m8538b() {
        if (isEmpty()) {
            return new xd3();
        }
        xd3 xd3Var = new xd3(this);
        xd3Var.f14362a = true;
        return xd3Var;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m8539d();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m8539d() {
        if (this.f14362a) {
            return;
        }
        pt1.m6570b();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM8537c = 0;
        for (Map.Entry entry : entrySet()) {
            iM8537c += m8537c(entry.getValue()) ^ m8537c(entry.getKey());
        }
        return iM8537c;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m8539d();
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m8539d();
        for (Object obj : map.keySet()) {
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m8539d();
        return super.remove(obj);
    }
}
