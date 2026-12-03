package p000;

import android.database.Cursor;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class hb2 {

    /* JADX INFO: renamed from: k */
    public static final byte[] f4900k = new byte[0];

    /* JADX INFO: renamed from: a */
    public final ob2 f4901a;

    /* JADX INFO: renamed from: b */
    public final C0777qv f4902b;

    /* JADX INFO: renamed from: c */
    public final String f4903c;

    /* JADX INFO: renamed from: d */
    public final HashMap f4904d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final r91 f4905e = new r91(1);

    /* JADX INFO: renamed from: f */
    public final HashMap f4906f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final PriorityQueue f4907g = new PriorityQueue(10, new ib0(7));

    /* JADX INFO: renamed from: h */
    public boolean f4908h = false;

    /* JADX INFO: renamed from: i */
    public int f4909i = -1;

    /* JADX INFO: renamed from: j */
    public long f4910j = -1;

    public hb2(ob2 ob2Var, C0777qv c0777qv, vv2 vv2Var) {
        this.f4901a = ob2Var;
        this.f4902b = c0777qv;
        String str = vv2Var.f13561a;
        this.f4903c = str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m3673b(C0273de c0273de, ap2 ap2Var, Collection collection) {
        Iterator it;
        ArrayList arrayList;
        int i;
        if (collection == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h51());
        Iterator it2 = collection.iterator();
        ArrayList arrayListM2232b = c0273de.m2232b();
        int size = arrayListM2232b.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListM2232b.get(i2);
            i2++;
            C0383ge c0383ge = (C0383ge) obj;
            gx2 gx2Var = (gx2) it2.next();
            int size2 = arrayList2.size();
            ArrayList arrayList3 = arrayList2;
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                h51 h51Var = (h51) obj2;
                nk0 nk0Var = c0383ge.f4452a;
                int i4 = c0383ge.f4453b;
                Iterator it3 = ap2Var.f918c.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        zl0 zl0Var = (zl0) it3.next();
                        it = it2;
                        if (zl0Var instanceof lk0) {
                            lk0 lk0Var = (lk0) zl0Var;
                            if (lk0Var.f7318c.equals(nk0Var)) {
                                kk0 kk0Var = lk0Var.f7316a;
                                if (kk0Var.equals(kk0.IN) || kk0Var.equals(kk0.NOT_IN)) {
                                    if (rx2.m7139y(gx2Var)) {
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        arrayList3 = new ArrayList();
                                        Iterator it4 = gx2Var.m3547G().mo2206a().iterator();
                                        while (it4.hasNext()) {
                                            gx2 gx2Var2 = (gx2) it4.next();
                                            int size3 = arrayList4.size();
                                            int i5 = 0;
                                            while (i5 < size3) {
                                                Object obj3 = arrayList4.get(i5);
                                                i5++;
                                                ArrayList arrayList5 = arrayList4;
                                                h51 h51Var2 = (h51) obj3;
                                                ArrayList arrayList6 = arrayListM2232b;
                                                h51 h51Var3 = new h51();
                                                ug1 ug1Var = h51Var2.f4838a;
                                                int i6 = size;
                                                byte[] bArrCopyOf = Arrays.copyOf((byte[]) ug1Var.f12786c, ug1Var.f12785b);
                                                int length = bArrCopyOf.length;
                                                Iterator it5 = it4;
                                                ug1 ug1Var2 = h51Var3.f4838a;
                                                ug1Var2.m7694e(length);
                                                int length2 = bArrCopyOf.length;
                                                int i7 = 0;
                                                while (i7 < length2) {
                                                    byte b = bArrCopyOf[i7];
                                                    int i8 = i7;
                                                    byte[] bArr = (byte[]) ug1Var2.f12786c;
                                                    int i9 = ug1Var2.f12785b;
                                                    ug1Var2.f12785b = i9 + 1;
                                                    bArr[i9] = b;
                                                    i7 = i8 + 1;
                                                }
                                                f40 f40VarM3613a = h51Var3.m3613a(i4);
                                                AbstractC0694on.m6249q(gx2Var2, f40VarM3613a);
                                                f40VarM3613a.mo2962E();
                                                arrayList3.add(h51Var3);
                                                arrayListM2232b = arrayList6;
                                                arrayList4 = arrayList5;
                                                size = i6;
                                                it4 = it5;
                                            }
                                        }
                                        arrayList = arrayListM2232b;
                                        i = size;
                                    }
                                    it2 = it;
                                    arrayListM2232b = arrayList;
                                    size = i;
                                }
                            }
                        }
                        it2 = it;
                        arrayListM2232b = arrayListM2232b;
                        size = size;
                    } else {
                        it = it2;
                    }
                    arrayList = arrayListM2232b;
                    i = size;
                    f40 f40VarM3613a2 = h51Var.m3613a(i4);
                    AbstractC0694on.m6249q(gx2Var, f40VarM3613a2);
                    f40VarM3613a2.mo2962E();
                    it2 = it;
                    arrayListM2232b = arrayList;
                    size = i;
                }
            }
            arrayList2 = arrayList3;
        }
        Object[] objArr = new Object[arrayList2.size()];
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            ug1 ug1Var3 = ((h51) arrayList2.get(i10)).f4838a;
            objArr[i10] = Arrays.copyOf((byte[]) ug1Var3.f12786c, ug1Var3.f12785b);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: f */
    public static C0309ee m3674f(Collection collection) {
        iw2.m4271v(!collection.isEmpty(), "Found empty index group when looking for least recent index offset.", new Object[0]);
        Iterator it = collection.iterator();
        C0309ee c0309ee = ((C0273de) it.next()).f2957d.f3901b;
        int iMax = c0309ee.f3470c;
        while (it.hasNext()) {
            C0309ee c0309ee2 = ((C0273de) it.next()).f2957d.f3901b;
            if (c0309ee2.compareTo(c0309ee) < 0) {
                c0309ee = c0309ee2;
            }
            iMax = Math.max(c0309ee2.f3470c, iMax);
        }
        return new C0309ee(c0309ee.f3468a, c0309ee.f3469b, iMax);
    }

    /* JADX INFO: renamed from: a */
    public final void m3675a(v82 v82Var) {
        iw2.m4271v(this.f4908h, "IndexManager not started", new Object[0]);
        iw2.m4271v(v82Var.f11958a.size() % 2 == 1, "Expected a collection path.", new Object[0]);
        if (this.f4905e.m6928a(v82Var)) {
            this.f4901a.m5835b("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", v82Var.m7281u(), mb1.m5304h((v82) v82Var.m7284x()));
        }
    }

    /* JADX INFO: renamed from: c */
    public final List m3676c(String str) {
        iw2.m4271v(this.f4908h, "IndexManager not started", new Object[0]);
        ArrayList arrayList = new ArrayList();
        s31 s31VarM5840g = this.f4901a.m5840g("SELECT parent FROM collection_parents WHERE collection_id = ?");
        s31VarM5840g.m7203m(str);
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        while (cursorM7194V.moveToNext()) {
            try {
                arrayList.add(mb1.m5302f(cursorM7194V.getString(0)));
            } catch (Throwable th) {
                if (cursorM7194V != null) {
                    try {
                        cursorM7194V.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        cursorM7194V.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final C0273de m3677d(ap2 ap2Var) {
        Object obj;
        iw2.m4271v(this.f4908h, "IndexManager not started", new Object[0]);
        String strM7281u = ap2Var.f920e;
        v82 v82Var = ap2Var.f919d;
        if (strM7281u == null) {
            strM7281u = v82Var.m7281u();
        }
        List list = ap2Var.f917b;
        TreeSet treeSet = new TreeSet(new ib0(9));
        ArrayList arrayList = new ArrayList();
        Iterator it = ap2Var.f918c.iterator();
        while (it.hasNext()) {
            lk0 lk0Var = (lk0) ((zl0) it.next());
            if (lk0Var.m5095f()) {
                treeSet.add(lk0Var);
            } else {
                arrayList.add(lk0Var);
            }
        }
        String strM7281u2 = ap2Var.f920e;
        if (strM7281u2 == null) {
            strM7281u2 = v82Var.m7281u();
        }
        Collection<C0273de> collectionM3678e = m3678e(strM7281u2);
        C0273de c0273de = null;
        if (collectionM3678e.isEmpty()) {
            return null;
        }
        for (C0273de c0273de2 : collectionM3678e) {
            iw2.m4271v(c0273de2.f2955b.equals(strM7281u), "Collection IDs do not match", new Object[0]);
            if (treeSet.size() <= 1) {
                C0383ge c0383geM2231a = c0273de2.m2231a();
                if (c0383geM2231a != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            if (ho3.m3808l((lk0) obj2, c0383geM2231a)) {
                            }
                        }
                    }
                }
                Iterator it2 = list.iterator();
                ArrayList arrayListM2232b = c0273de2.m2232b();
                HashSet hashSet = new HashSet();
                int i2 = 0;
                while (i2 < arrayListM2232b.size()) {
                    C0383ge c0383ge = (C0383ge) arrayListM2232b.get(i2);
                    int size2 = arrayList.size();
                    int i3 = 0;
                    do {
                        if (i3 >= size2) {
                            break;
                        }
                        obj = arrayList.get(i3);
                        i3++;
                    } while (!ho3.m3808l((lk0) obj, c0383ge));
                    hashSet.add(((C0383ge) arrayListM2232b.get(i2)).f4452a.mo5642q());
                    i2++;
                }
                if (i2 != arrayListM2232b.size()) {
                    if (treeSet.size() > 0) {
                        lk0 lk0Var2 = (lk0) treeSet.first();
                        if (!hashSet.contains(lk0Var2.f7318c.mo5642q())) {
                            C0383ge c0383ge2 = (C0383ge) arrayListM2232b.get(i2);
                            if (!ho3.m3808l(lk0Var2, c0383ge2) || !ho3.m3809m((yu1) it2.next(), c0383ge2)) {
                            }
                        }
                        i2++;
                    }
                    while (true) {
                        if (i2 < arrayListM2232b.size()) {
                            C0383ge c0383ge3 = (C0383ge) arrayListM2232b.get(i2);
                            if (it2.hasNext() && ho3.m3809m((yu1) it2.next(), c0383ge3)) {
                                i2++;
                            }
                        }
                    }
                }
                if (c0273de == null || c0273de2.f2956c.size() > c0273de.f2956c.size()) {
                    c0273de = c0273de2;
                }
            }
        }
        return c0273de;
    }

    /* JADX INFO: renamed from: e */
    public final Collection m3678e(String str) {
        iw2.m4271v(this.f4908h, "IndexManager not started", new Object[0]);
        Map map = (Map) this.f4906f.get(str);
        return map == null ? Collections.EMPTY_LIST : map.values();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX INFO: renamed from: g */
    public final List m3679g(ap2 ap2Var) {
        List listSingletonList;
        HashMap map = this.f4904d;
        if (map.containsKey(ap2Var)) {
            return (List) map.get(ap2Var);
        }
        ArrayList arrayList = new ArrayList();
        if (ap2Var.f918c.isEmpty()) {
            arrayList.add(ap2Var);
        } else {
            C1073yu c1073yu = new C1073yu(1, ap2Var.f918c);
            if (Collections.unmodifiableList(c1073yu.f15127a).isEmpty()) {
                listSingletonList = Collections.EMPTY_LIST;
            } else {
                zl0 zl0VarM1244i = by0.m1244i(by0.m1245j(c1073yu));
                int i = 0;
                iw2.m4271v(by0.m1253r(zl0VarM1244i), "computeDistributedNormalForm did not result in disjunctive normal form", new Object[0]);
                if (zl0VarM1244i instanceof lk0) {
                    listSingletonList = Collections.singletonList(zl0VarM1244i);
                } else {
                    if (zl0VarM1244i instanceof C1073yu) {
                        C1073yu c1073yu2 = (C1073yu) zl0VarM1244i;
                        ArrayList arrayList2 = c1073yu2.f15127a;
                        int size = arrayList2.size();
                        while (true) {
                            if (i < size) {
                                Object obj = arrayList2.get(i);
                                i++;
                                if (((zl0) obj) instanceof C1073yu) {
                                }
                            } else if (c1073yu2.m8944e()) {
                                listSingletonList = Collections.singletonList(zl0VarM1244i);
                            }
                        }
                    }
                    listSingletonList = zl0VarM1244i.mo5093b();
                }
            }
            Iterator it = listSingletonList.iterator();
            while (it.hasNext()) {
                arrayList.add(new ap2(ap2Var.f919d, ap2Var.f920e, ((zl0) it.next()).mo5093b(), ap2Var.f917b, ap2Var.f921f, ap2Var.f922g, ap2Var.f923h));
            }
        }
        map.put(ap2Var, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final void m3680h(C0273de c0273de) {
        String str = c0273de.f2955b;
        int i = c0273de.f2954a;
        HashMap map = this.f4906f;
        Map map2 = (Map) map.get(str);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(str, map2);
        }
        C0273de c0273de2 = (C0273de) map2.get(Integer.valueOf(i));
        PriorityQueue priorityQueue = this.f4907g;
        if (c0273de2 != null) {
            priorityQueue.remove(c0273de2);
        }
        map2.put(Integer.valueOf(i), c0273de);
        priorityQueue.add(c0273de);
        this.f4909i = Math.max(this.f4909i, i);
        this.f4910j = Math.max(this.f4910j, c0273de.f2957d.f3900a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0190  */
    /* JADX WARN: Code duplicated, block: B:52:0x0193  */
    /* JADX INFO: renamed from: i */
    public final void m3681i(b41 b41Var) {
        Iterator it;
        byte[] bArrCopyOf;
        int i;
        int i2;
        int i3;
        hb2 hb2Var = this;
        int i4 = 0;
        iw2.m4271v(hb2Var.f4908h, "IndexManager not started", new Object[0]);
        Iterator it2 = b41Var.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            for (C0273de c0273de : hb2Var.m3678e(((jb0) entry.getKey()).m4439q())) {
                jb0 jb0Var = (jb0) entry.getKey();
                TreeSet treeSet = new TreeSet();
                ob2 ob2Var = hb2Var.f4901a;
                s31 s31VarM5840g = ob2Var.m5840g("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?");
                int i5 = c0273de.f2954a;
                Integer numValueOf = Integer.valueOf(i5);
                String strMo5642q = jb0Var.f6106a.mo5642q();
                String str = hb2Var.f4903c;
                s31VarM5840g.m7203m(numValueOf, strMo5642q, str);
                Cursor cursorM7194V = s31VarM5840g.m7194V();
                while (cursorM7194V.moveToNext()) {
                    try {
                        treeSet.add(new C0457ie(i5, jb0Var, cursorM7194V.getBlob(i4), cursorM7194V.getBlob(1)));
                    } catch (Throwable th) {
                        if (cursorM7194V == null) {
                            throw th;
                        }
                        try {
                            cursorM7194V.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                cursorM7194V.close();
                kp1 kp1Var = (kp1) entry.getValue();
                TreeSet treeSet2 = new TreeSet();
                h51 h51Var = new h51();
                ArrayList arrayListM2232b = c0273de.m2232b();
                int size = arrayListM2232b.size();
                while (true) {
                    if (i4 >= size) {
                        it = it2;
                        ug1 ug1Var = h51Var.f4838a;
                        bArrCopyOf = Arrays.copyOf((byte[]) ug1Var.f12786c, ug1Var.f12785b);
                        break;
                    }
                    Object obj = arrayListM2232b.get(i4);
                    i4++;
                    C0383ge c0383ge = (C0383ge) obj;
                    it = it2;
                    gx2 gx2VarM9255e = kp1Var.f6894e.m9255e(c0383ge.f4452a);
                    if (gx2VarM9255e == null) {
                        bArrCopyOf = null;
                        break;
                    }
                    f40 f40VarM3613a = h51Var.m3613a(c0383ge.f4453b);
                    AbstractC0694on.m6249q(gx2VarM9255e, f40VarM3613a);
                    f40VarM3613a.mo2962E();
                    it2 = it;
                }
                if (bArrCopyOf != null) {
                    C0383ge c0383geM2231a = c0273de.m2231a();
                    if (c0383geM2231a != null) {
                        gx2 gx2VarM9255e2 = kp1Var.f6894e.m9255e(c0383geM2231a.f4452a);
                        if (rx2.m7139y(gx2VarM9255e2)) {
                            for (gx2 gx2Var : gx2VarM9255e2.m3547G().mo2206a()) {
                                jb0 jb0Var2 = kp1Var.f6890a;
                                h51 h51Var2 = new h51();
                                f40 f40VarM3613a2 = h51Var2.m3613a(1);
                                AbstractC0694on.m6249q(gx2Var, f40VarM3613a2);
                                f40VarM3613a2.mo2962E();
                                ug1 ug1Var2 = h51Var2.f4838a;
                                treeSet2.add(new C0457ie(i5, jb0Var2, Arrays.copyOf((byte[]) ug1Var2.f12786c, ug1Var2.f12785b), bArrCopyOf));
                            }
                        }
                        i = 0;
                    } else {
                        i = 0;
                        treeSet2.add(new C0457ie(i5, kp1Var.f6890a, new byte[0], bArrCopyOf));
                    }
                } else {
                    i = 0;
                }
                if (!treeSet.equals(treeSet2)) {
                    kp1 kp1Var2 = (kp1) entry.getValue();
                    xx0.m8677e(1, "hb2", "Updating index entries for document '%s'", kp1Var2.f6890a);
                    SecureRandom secureRandom = jw2.f6436a;
                    Iterator it3 = treeSet.iterator();
                    Iterator it4 = treeSet2.iterator();
                    Comparator comparator = treeSet.comparator() != null ? treeSet.comparator() : new ib0(10);
                    Object objM4604a = jw2.m4604a(it3);
                    Object objM4604a2 = jw2.m4604a(it4);
                    while (true) {
                        if (objM4604a != null || objM4604a2 != null) {
                            if (objM4604a != null && objM4604a2 != null) {
                                int iCompare = comparator.compare(objM4604a, objM4604a2);
                                if (iCompare < 0) {
                                    i2 = 1;
                                    i3 = i;
                                } else if (iCompare > 0) {
                                    i3 = 1;
                                    i2 = i;
                                } else {
                                    i3 = i;
                                    i2 = i3;
                                }
                            } else if (objM4604a != null) {
                                i2 = 1;
                                i3 = i;
                            } else {
                                i3 = 1;
                                i2 = i;
                            }
                            if (i3 != 0) {
                                C0457ie c0457ie = (C0457ie) objM4604a2;
                                ob2Var.m5835b("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", Integer.valueOf(c0457ie.f5490a), str, c0457ie.f5492c, c0457ie.f5493d, kp1Var2.f6890a.f6106a.mo5642q());
                                objM4604a2 = jw2.m4604a(it4);
                            } else if (i2 != 0) {
                                C0457ie c0457ie2 = (C0457ie) objM4604a;
                                ob2Var.m5835b("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", Integer.valueOf(c0457ie2.f5490a), str, c0457ie2.f5492c, c0457ie2.f5493d, kp1Var2.f6890a.f6106a.mo5642q());
                                objM4604a = jw2.m4604a(it3);
                            } else {
                                objM4604a = jw2.m4604a(it3);
                                objM4604a2 = jw2.m4604a(it4);
                            }
                        }
                    }
                }
                hb2Var = this;
                i4 = i;
                it2 = it;
            }
            hb2Var = this;
        }
    }
}
