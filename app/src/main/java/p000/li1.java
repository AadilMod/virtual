package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class li1 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final li1 f7277b;

    /* JADX INFO: renamed from: a */
    public boolean f7278a = true;

    static {
        li1 li1Var = new li1();
        f7277b = li1Var;
        li1Var.f7278a = false;
    }

    /* JADX INFO: renamed from: b */
    public static int m5057b(Object obj) {
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof v61)) {
                return obj.hashCode();
            }
            pt1.m6570b();
            return 0;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM9078b = z61.m9078b(length, bArr, 0, length);
        if (iM9078b == 0) {
            return 1;
        }
        return iM9078b;
    }

    /* JADX INFO: renamed from: c */
    public final void m5058c() {
        if (this.f7278a) {
            return;
        }
        pt1.m6570b();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m5058c();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final li1 m5059d() {
        if (isEmpty()) {
            return new li1();
        }
        li1 li1Var = new li1(this);
        li1Var.f7278a = true;
        return li1Var;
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
        int iM5057b = 0;
        for (Map.Entry entry : entrySet()) {
            iM5057b += m5057b(entry.getValue()) ^ m5057b(entry.getKey());
        }
        return iM5057b;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m5058c();
        byte[] bArr = z61.f15270a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m5058c();
        for (Object obj : map.keySet()) {
            byte[] bArr = z61.f15270a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m5058c();
        return super.remove(obj);
    }
}
