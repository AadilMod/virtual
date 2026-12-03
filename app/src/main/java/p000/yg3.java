package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class yg3 extends ng3 implements NavigableMap {

    /* JADX INFO: renamed from: f */
    public static final yg3 f14965f;

    /* JADX INFO: renamed from: c */
    public final transient kh3 f14966c;

    /* JADX INFO: renamed from: d */
    public final transient lg3 f14967d;

    /* JADX INFO: renamed from: e */
    public final transient yg3 f14968e;

    static {
        kh3 kh3VarM218B = ah3.m218B(dh3.f3000b);
        tf3 tf3Var = lg3.f7235d;
        f14965f = new yg3(kh3VarM218B, gh3.f4523m, null);
    }

    public yg3(kh3 kh3Var, lg3 lg3Var, yg3 yg3Var) {
        this.f14966c = kh3Var;
        this.f14967d = lg3Var;
        this.f14968e = yg3Var;
    }

    /* JADX INFO: renamed from: c */
    public static yg3 m8856c(TreeMap treeMap) {
        dh3 dh3Var = dh3.f3000b;
        Comparator comparator = treeMap.comparator();
        int i = 1;
        int i2 = 0;
        boolean z = comparator == null || dh3Var == comparator;
        Collection collectionEntrySet = treeMap.entrySet();
        if (collectionEntrySet == null) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr = (Map.Entry[]) collectionEntrySet.toArray(ng3.f8465b);
        int length = entryArr.length;
        if (length == 0) {
            return m8857d(dh3Var);
        }
        if (length == 1) {
            Map.Entry entry = entryArr[0];
            Objects.requireNonNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object[] objArr = {key};
            for (int i3 = 0; i3 < 1; i3++) {
                if (objArr[i3] == null) {
                    C0933v1.m7865l(hl0.m3740e(i3, "at index "));
                    return null;
                }
            }
            kh3 kh3Var = new kh3(lg3.m5042z(1, objArr), dh3Var);
            Object[] objArr2 = {value};
            while (i2 < 1) {
                if (objArr2[i2] == null) {
                    C0933v1.m7865l(hl0.m3740e(i2, "at index "));
                    return null;
                }
                i2++;
            }
            return new yg3(kh3Var, lg3.m5042z(1, objArr2), null);
        }
        Object[] objArr3 = new Object[length];
        Object[] objArr4 = new Object[length];
        if (z) {
            while (i2 < length) {
                Map.Entry entry2 = entryArr[i2];
                Objects.requireNonNull(entry2);
                Object key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                do0.m2296J(key2, value2);
                objArr3[i2] = key2;
                objArr4[i2] = value2;
                i2++;
            }
        } else {
            Arrays.sort(entryArr, 0, length, new kj2(22));
            Map.Entry entry3 = entryArr[0];
            Objects.requireNonNull(entry3);
            Object key3 = entry3.getKey();
            objArr3[0] = key3;
            Object value3 = entry3.getValue();
            objArr4[0] = value3;
            do0.m2296J(objArr3[0], value3);
            while (i < length) {
                Map.Entry entry4 = entryArr[i - 1];
                Objects.requireNonNull(entry4);
                Map.Entry entry5 = entryArr[i];
                Objects.requireNonNull(entry5);
                Object key4 = entry5.getKey();
                Object value4 = entry5.getValue();
                do0.m2296J(key4, value4);
                objArr3[i] = key4;
                objArr4[i] = value4;
                if (dh3Var.compare(key3, key4) == 0) {
                    pt1.m6581o(hl0.m3743h("Multiple entries with same key: ", String.valueOf(entry4), " and ", String.valueOf(entry5)));
                    return null;
                }
                i++;
                key3 = key4;
            }
        }
        return new yg3(new kh3(lg3.m5042z(length, objArr3), dh3Var), lg3.m5042z(length, objArr4), null);
    }

    /* JADX INFO: renamed from: d */
    public static yg3 m8857d(Comparator comparator) {
        if (dh3.f3000b == comparator) {
            return f14965f;
        }
        kh3 kh3VarM218B = ah3.m218B(comparator);
        tf3 tf3Var = lg3.f7235d;
        return new yg3(kh3VarM218B, gh3.f4523m, null);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        Map.Entry entryCeilingEntry = ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return entryCeilingEntry.getKey();
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f14966c.f278f;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.f14966c.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        yg3 yg3Var = this.f14968e;
        if (yg3Var != null) {
            return yg3Var;
        }
        boolean zIsEmpty = isEmpty();
        kh3 kh3Var = this.f14966c;
        if (!zIsEmpty) {
            return new yg3((kh3) kh3Var.descendingSet(), this.f14967d.mo4475x(), this);
        }
        Comparator comparator = kh3Var.f278f;
        return m8857d((comparator instanceof fh3 ? (fh3) comparator : new rf3(comparator)).mo2246a());
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final yg3 headMap(Object obj, boolean z) {
        obj.getClass();
        return m8861h(0, this.f14966c.m4786C(obj, z));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final yg3 subMap(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.f14966c.f278f.compare(obj, obj2) <= 0) {
            return headMap(obj2, z2).tailMap(obj, z);
        }
        pt1.m6581o(e20.m2542e0("expected fromKey <= toKey but %s > %s", obj, obj2));
        return null;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().mo4789x().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f14966c.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        Map.Entry entryFloorEntry = floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getKey();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final yg3 tailMap(Object obj, boolean z) {
        obj.getClass();
        return m8861h(this.f14966c.m4787D(obj, z), this.f14967d.size());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // p000.ng3, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        kh3 kh3Var = this.f14966c;
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(kh3Var.f6792n, obj, kh3Var.f278f);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.f14967d.get(iBinarySearch);
    }

    /* JADX INFO: renamed from: h */
    public final yg3 m8861h(int i, int i2) {
        lg3 lg3Var = this.f14967d;
        if (i == 0) {
            if (i2 == lg3Var.size()) {
                return this;
            }
            i = 0;
        }
        kh3 kh3Var = this.f14966c;
        return i == i2 ? m8857d(kh3Var.f278f) : new yg3(kh3Var.m4788E(i, i2), lg3Var.subList(i, i2), null);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        Map.Entry entryHigherEntry = higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return entryHigherEntry.getKey();
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Set keySet() {
        return this.f14966c;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().mo4789x().get(this.f14967d.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f14966c.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        Map.Entry entryLowerEntry = lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return entryLowerEntry.getKey();
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.f14966c;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f14967d.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Collection values() {
        return this.f14967d;
    }
}
