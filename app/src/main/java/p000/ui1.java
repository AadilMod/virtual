package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ui1 extends lt2 {
    /* JADX INFO: renamed from: Q */
    public static HashMap m7720Q(wv1... wv1VarArr) {
        HashMap map = new HashMap(m7721R(wv1VarArr.length));
        m7723T(map, wv1VarArr);
        return map;
    }

    /* JADX INFO: renamed from: R */
    public static int m7721R(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: S */
    public static Map m7722S(wv1... wv1VarArr) {
        if (wv1VarArr.length <= 0) {
            return if0.f5496a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m7721R(wv1VarArr.length));
        m7723T(linkedHashMap, wv1VarArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: T */
    public static final void m7723T(HashMap map, wv1[] wv1VarArr) {
        for (wv1 wv1Var : wv1VarArr) {
            map.put(wv1Var.f14111a, wv1Var.f14112b);
        }
    }

    /* JADX INFO: renamed from: U */
    public static Map m7724U(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return if0.f5496a;
        }
        int i = 0;
        if (size == 1) {
            wv1 wv1Var = (wv1) arrayList.get(0);
            wv1Var.getClass();
            Map mapSingletonMap = Collections.singletonMap(wv1Var.f14111a, wv1Var.f14112b);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m7721R(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            wv1 wv1Var2 = (wv1) obj;
            linkedHashMap.put(wv1Var2.f14111a, wv1Var2.f14112b);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: V */
    public static Map m7725V(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return if0.f5496a;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
