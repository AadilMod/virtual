package p000;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class wh2 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f13890f = 0;

    /* JADX INFO: renamed from: a */
    public List f13891a;

    /* JADX INFO: renamed from: b */
    public Map f13892b;

    /* JADX INFO: renamed from: c */
    public boolean f13893c;

    /* JADX INFO: renamed from: d */
    public volatile C0756qa f13894d;

    /* JADX INFO: renamed from: e */
    public Map f13895e;

    /* JADX INFO: renamed from: g */
    public static wh2 m8263g() {
        wh2 wh2Var = new wh2();
        wh2Var.f13891a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        wh2Var.f13892b = map;
        wh2Var.f13895e = map;
        return wh2Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final int m8264b(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.f13891a.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((yh2) this.f13891a.get(i3)).f14979a);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((yh2) this.f13891a.get(i4)).f14979a);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((yh2) this.f13891a.get(i3)).f14979a);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    /* JADX INFO: renamed from: c */
    public final void m8265c() {
        if (this.f13893c) {
            pt1.m6570b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m8265c();
        if (!this.f13891a.isEmpty()) {
            this.f13891a.clear();
        }
        if (this.f13892b.isEmpty()) {
            return;
        }
        this.f13892b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m8264b(comparable) >= 0 || this.f13892b.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Map.Entry m8266d(int i) {
        return (Map.Entry) this.f13891a.get(i);
    }

    /* JADX INFO: renamed from: e */
    public final Set m8267e() {
        return this.f13892b.isEmpty() ? Collections.EMPTY_SET : this.f13892b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f13894d == null) {
            this.f13894d = new C0756qa(this, 2);
        }
        return this.f13894d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh2)) {
            return super.equals(obj);
        }
        wh2 wh2Var = (wh2) obj;
        int size = size();
        if (size == wh2Var.size()) {
            int size2 = this.f13891a.size();
            if (size2 != wh2Var.f13891a.size()) {
                return ((AbstractSet) entrySet()).equals(wh2Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (m8266d(i).equals(wh2Var.m8266d(i))) {
                }
            }
            if (size2 != size) {
                return this.f13892b.equals(wh2Var.f13892b);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final SortedMap m8268f() {
        m8265c();
        if (this.f13892b.isEmpty() && !(this.f13892b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f13892b = treeMap;
            this.f13895e = treeMap.descendingMap();
        }
        return (SortedMap) this.f13892b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM8264b = m8264b(comparable);
        return iM8264b >= 0 ? ((yh2) this.f13891a.get(iM8264b)).f14980b : this.f13892b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m8265c();
        int iM8264b = m8264b(comparable);
        if (iM8264b >= 0) {
            return ((yh2) this.f13891a.get(iM8264b)).setValue(obj);
        }
        m8265c();
        if (this.f13891a.isEmpty() && !(this.f13891a instanceof ArrayList)) {
            this.f13891a = new ArrayList(16);
        }
        int i = -(iM8264b + 1);
        if (i >= 16) {
            return m8268f().put(comparable, obj);
        }
        if (this.f13891a.size() == 16) {
            yh2 yh2Var = (yh2) this.f13891a.remove(15);
            m8268f().put(yh2Var.f14979a, yh2Var.f14980b);
        }
        this.f13891a.add(i, new yh2(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f13891a.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((yh2) this.f13891a.get(i)).hashCode();
        }
        return this.f13892b.size() > 0 ? this.f13892b.hashCode() + iHashCode : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m8270i(int i) {
        m8265c();
        Object obj = ((yh2) this.f13891a.remove(i)).f14980b;
        if (!this.f13892b.isEmpty()) {
            Iterator it = m8268f().entrySet().iterator();
            List list = this.f13891a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new yh2(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m8265c();
        Comparable comparable = (Comparable) obj;
        int iM8264b = m8264b(comparable);
        if (iM8264b >= 0) {
            return m8270i(iM8264b);
        }
        if (this.f13892b.isEmpty()) {
            return null;
        }
        return this.f13892b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f13892b.size() + this.f13891a.size();
    }
}
