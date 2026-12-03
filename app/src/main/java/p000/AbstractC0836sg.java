package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: sg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0836sg implements Comparable, Iterable {

    /* JADX INFO: renamed from: a */
    public final List f11958a;

    public AbstractC0836sg(List list) {
        this.f11958a = list;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0836sg m7278a(AbstractC0836sg abstractC0836sg) {
        ArrayList arrayList = new ArrayList(this.f11958a);
        arrayList.addAll(abstractC0836sg.f11958a);
        return mo5643t(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0836sg m7279d(String str) {
        ArrayList arrayList = new ArrayList(this.f11958a);
        arrayList.add(str);
        return mo5643t(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC0836sg) && compareTo((AbstractC0836sg) obj) == 0;
    }

    public final int hashCode() {
        return this.f11958a.hashCode() + ((getClass().hashCode() + 37) * 37);
    }

    public final boolean isEmpty() {
        return this.f11958a.size() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f11958a.iterator();
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo5642q();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC0836sg abstractC0836sg) {
        int size = this.f11958a.size();
        int size2 = abstractC0836sg.f11958a.size();
        for (int i = 0; i < size && i < size2; i++) {
            String strM7282v = m7282v(i);
            String strM7282v2 = abstractC0836sg.m7282v(i);
            int iCompare = 1;
            boolean z = strM7282v.startsWith("__id") && strM7282v.endsWith("__");
            boolean z2 = strM7282v2.startsWith("__id") && strM7282v2.endsWith("__");
            if (z && !z2) {
                iCompare = -1;
            } else if (z || !z2) {
                iCompare = (z && z2) ? Long.compare(Long.parseLong(strM7282v.substring(4, strM7282v.length() - 2)), Long.parseLong(strM7282v2.substring(4, strM7282v2.length() - 2))) : jw2.m4607d(strM7282v, strM7282v2);
            }
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(size, size2);
    }

    /* JADX INFO: renamed from: t */
    public abstract AbstractC0836sg mo5643t(List list);

    public final String toString() {
        return mo5642q();
    }

    /* JADX INFO: renamed from: u */
    public final String m7281u() {
        List list = this.f11958a;
        return (String) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: v */
    public final String m7282v(int i) {
        return (String) this.f11958a.get(i);
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC0836sg m7283w() {
        List list = this.f11958a;
        int size = list.size();
        iw2.m4271v(size >= 5, "Can't call popFirst with count > length() (%d > %d)", 5, Integer.valueOf(size));
        return new v82(list.subList(5, size));
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC0836sg m7284x() {
        List list = this.f11958a;
        return mo5643t(list.subList(0, list.size() - 1));
    }
}
