package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class hg2 extends cn2 implements lu0 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ lg2 f4965a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ mp1 f4966b;

    @Override // p000.lu0
    /* JADX INFO: renamed from: a */
    public final Object mo2179a(Object obj, Object obj2, Object obj3) {
        hg2 hg2Var = new hg2(3, (InterfaceC0659nx) obj3);
        hg2Var.f4965a = (lg2) obj;
        hg2Var.f4966b = (mp1) obj2;
        return hg2Var.invokeSuspend(fu2.f4218a);
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        iw2.m4236H(obj);
        lg2 lg2Var = this.f4965a;
        mp1 mp1Var = this.f4966b;
        Set setKeySet = mp1Var.m5405a().keySet();
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((zy1) it.next()).f15782a);
        }
        Map<String, ?> all = lg2Var.f7233a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set set = lg2Var.f7234b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ui1.m7721R(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = AbstractC0617ms.m5445e0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        mp1 mp1Var2 = new mp1(new LinkedHashMap(mp1Var.m5405a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                mp1Var2.m5408d(new zy1(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                mp1Var2.m5408d(new zy1(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                mp1Var2.m5408d(new zy1(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                mp1Var2.m5408d(new zy1(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                mp1Var2.m5408d(new zy1(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                mp1Var2.m5408d(new zy1(str), (Set) value2);
            }
        }
        return new mp1(new LinkedHashMap(mp1Var2.m5405a()), true);
    }
}
