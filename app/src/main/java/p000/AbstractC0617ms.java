package p000;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: ms */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0617ms extends AbstractC0886ts {
    /* JADX INFO: renamed from: K */
    public static List m5425K(int i, List list) {
        if (i < 0) {
            C0933v1.m7864k(li2.m5066g("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return m5442b0(list);
        }
        int size = list.size() - i;
        if (size <= 0) {
            return hf0.f4949a;
        }
        if (size == 1) {
            return AbstractC0694on.m6243i(m5432R(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(list.get(i));
                i++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L */
    public static Object m5426L(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: M */
    public static Object m5427M(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: N */
    public static Object m5428N(int i, List list) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* JADX INFO: renamed from: O */
    public static final void m5429O(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, vt0 vt0Var) {
        iterable.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            r43.m6895c(sb, obj, vt0Var);
        }
        sb.append(charSequence3);
    }

    /* JADX INFO: renamed from: Q */
    public static String m5431Q(Iterable iterable, String str, String str2, String str3, vt0 vt0Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            vt0Var = null;
        }
        iterable.getClass();
        StringBuilder sb = new StringBuilder();
        m5429O(iterable, sb, str4, str5, str6, "...", vt0Var);
        return sb.toString();
    }

    /* JADX INFO: renamed from: R */
    public static Object m5432R(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: S */
    public static ArrayList m5433S(Collection collection, Iterable iterable) {
        collection.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC0886ts.m7591J(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: T */
    public static ArrayList m5434T(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: U */
    public static List m5435U(List list) {
        if (list.size() <= 1) {
            return m5442b0(list);
        }
        List listM5444d0 = m5444d0(list);
        Collections.reverse(listM5444d0);
        return listM5444d0;
    }

    /* JADX INFO: renamed from: V */
    public static List m5436V(ArrayList arrayList) {
        if (arrayList.size() <= 1) {
            return m5442b0(arrayList);
        }
        Object[] array = arrayList.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: W */
    public static List m5437W(Collection collection, Comparator comparator) {
        collection.getClass();
        if (collection.size() <= 1) {
            return m5442b0(collection);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: X */
    public static List m5438X(Iterable iterable, int i) {
        Object next;
        iterable.getClass();
        if (i < 0) {
            C0933v1.m7864k(li2.m5066g("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return hf0.f4949a;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return m5442b0(iterable);
            }
            if (i == 1) {
                if (iterable instanceof List) {
                    next = m5426L((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    next = it.next();
                }
                return AbstractC0694on.m6243i(next);
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it2 = iterable.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            arrayList.add(it2.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return AbstractC0654ns.m5683F(arrayList);
    }

    /* JADX INFO: renamed from: Y */
    public static byte[] m5439Y(List list) {
        byte[] bArr = new byte[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = ((Number) it.next()).byteValue();
            i++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: Z */
    public static final void m5440Z(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static int[] m5441a0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iArr[i] = ((Number) obj).intValue();
            i++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b0 */
    public static List m5442b0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return AbstractC0654ns.m5683F(m5444d0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return hf0.f4949a;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return AbstractC0694on.m6243i(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: c0 */
    public static long[] m5443c0(List list) {
        list.getClass();
        long[] jArr = new long[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: d0 */
    public static final List m5444d0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m5440Z(iterable, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e0 */
    public static Set m5445e0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(ui1.m7721R(collection.size()));
                    m5440Z(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                Set setSingleton = Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                setSingleton.getClass();
                return setSingleton;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m5440Z(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return linkedHashSet2;
                }
                Set setSingleton2 = Collections.singleton(linkedHashSet2.iterator().next());
                setSingleton2.getClass();
                return setSingleton2;
            }
        }
        return lf0.f7215a;
    }

    /* JADX INFO: renamed from: f0 */
    public static ArrayList m5446f0(List list, int i, int i2) {
        Iterator it;
        list.getClass();
        if (i <= 0 || i2 <= 0) {
            C0933v1.m7864k(i != i2 ? "Both size " + i + " and step " + i2 + " must be greater than zero." : li2.m5066g("size ", i, " must be greater than zero."));
            return null;
        }
        if (!(list instanceof RandomAccess)) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            it2.getClass();
            if (it2.hasNext()) {
                vh2 vh2Var = new vh2(i, i2, it2, null);
                re2 re2Var = new re2();
                re2Var.f11491c = xx0.m8676d(re2Var, re2Var, vh2Var);
                it = re2Var;
            } else {
                it = gf0.f4462a;
            }
            while (it.hasNext()) {
                arrayList.add((List) it.next());
            }
            return arrayList;
        }
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        int i3 = 0;
        while (i3 >= 0 && i3 < size) {
            int i4 = size - i3;
            if (i <= i4) {
                i4 = i;
            }
            ArrayList arrayList3 = new ArrayList(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                arrayList3.add(list.get(i5 + i3));
            }
            arrayList2.add(arrayList3);
            i3 += i2;
        }
        return arrayList2;
    }
}
