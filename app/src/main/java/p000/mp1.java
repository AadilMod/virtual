package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class mp1 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f7965a;

    /* JADX INFO: renamed from: b */
    public final ja2 f7966b;

    public mp1(LinkedHashMap linkedHashMap, boolean z) {
        this.f7965a = linkedHashMap;
        this.f7966b = new ja2(z);
    }

    /* JADX INFO: renamed from: a */
    public final Map m5405a() {
        wv1 wv1Var;
        Set<Map.Entry> setEntrySet = this.f7965a.entrySet();
        int iM7721R = ui1.m7721R(AbstractC0699os.m6302H(setEntrySet, 10));
        if (iM7721R < 16) {
            iM7721R = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM7721R);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                wv1Var = new wv1(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                wv1Var = new wv1(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(wv1Var.f14111a, wv1Var.f14112b);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m5406b() {
        if (((AtomicBoolean) this.f7966b.f6097b).get()) {
            C0933v1.m7860g("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5407c(zy1 zy1Var, Object obj) {
        zy1Var.getClass();
        m5408d(zy1Var, obj);
    }

    /* JADX INFO: renamed from: d */
    public final void m5408d(zy1 zy1Var, Object obj) {
        zy1Var.getClass();
        m5406b();
        LinkedHashMap linkedHashMap = this.f7965a;
        if (obj == null) {
            m5406b();
            linkedHashMap.remove(zy1Var);
        } else if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC0617ms.m5445e0((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(zy1Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(zy1Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(zy1Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zM5298b;
        if (obj instanceof mp1) {
            LinkedHashMap linkedHashMap = ((mp1) obj).f7965a;
            LinkedHashMap linkedHashMap2 = this.f7965a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zM5298b = mb1.m5298b(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zM5298b = true;
                                } else {
                                    zM5298b = false;
                                }
                            } else {
                                zM5298b = false;
                            }
                            if (!zM5298b) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.f7965a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return AbstractC0617ms.m5431Q(this.f7965a.entrySet(), ",\n", "{\n", "\n}", il0.f5652c, 24);
    }

    public /* synthetic */ mp1(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
