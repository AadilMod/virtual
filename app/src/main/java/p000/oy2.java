package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class oy2 {

    /* JADX INFO: renamed from: a */
    public final o22 f10023a;

    /* JADX INFO: renamed from: b */
    public int f10024b = 1;

    /* JADX INFO: renamed from: c */
    public boolean f10025c;

    /* JADX INFO: renamed from: d */
    public qb0 f10026d;

    /* JADX INFO: renamed from: e */
    public d41 f10027e;

    /* JADX INFO: renamed from: f */
    public d41 f10028f;

    /* JADX INFO: renamed from: g */
    public d41 f10029g;

    public oy2(o22 o22Var, d41 d41Var) {
        this.f10023a = o22Var;
        this.f10026d = qb0.m6720a(o22Var.m5758a());
        this.f10027e = d41Var;
        d41 d41Var2 = jb0.f6105c;
        this.f10028f = d41Var2;
        this.f10029g = d41Var2;
    }

    /* JADX INFO: renamed from: b */
    public static int m6365b(wb0 wb0Var) {
        int iOrdinal = wb0Var.f13806a.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2 && iOrdinal != 3) {
                pt1.m6580n(wb0Var.f13806a, "Unknown change type: ");
                return 0;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX INFO: renamed from: d */
    public static Long m6366d(o22 o22Var) {
        Integer numValueOf;
        cj2 cj2Var;
        o22Var.getClass();
        if (!(o22Var instanceof m22)) {
            return null;
        }
        List listM5542b = ((m22) o22Var).f7595a.m5542b();
        listM5542b.getClass();
        Iterator it = new yi1(listM5542b).iterator();
        do {
            ListIterator listIterator = ((fa2) it).f3856a;
            if (listIterator.hasPrevious()) {
                cj2Var = (cj2) listIterator.previous();
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            return Long.valueOf(numValueOf.intValue());
        } while (!(cj2Var instanceof qc1));
        numValueOf = Integer.valueOf(((qc1) cj2Var).f10846c);
        if (numValueOf == null) {
            return null;
        }
        return Long.valueOf(numValueOf.intValue());
    }

    /* JADX INFO: renamed from: a */
    public final sy2 m6367a(y90 y90Var, hp2 hp2Var, boolean z) {
        List list;
        kp1 kp1Var;
        g03 g03Var;
        int i = 0;
        iw2.m4271v(!y90Var.f14795b, "Cannot apply changes that need a refill", new Object[0]);
        qb0 qb0Var = this.f10026d;
        this.f10026d = (qb0) y90Var.f14796c;
        this.f10029g = (d41) y90Var.f14798e;
        xb0 xb0Var = (xb0) y90Var.f14797d;
        xb0Var.getClass();
        ArrayList arrayList = new ArrayList(xb0Var.f14317a.values());
        Collections.sort(arrayList, new pb0(this.f10023a.m5758a(), 2));
        if (hp2Var != null) {
            Iterator it = hp2Var.f5128c.iterator();
            while (true) {
                C0078bp c0078bp = (C0078bp) it;
                if (!((Iterator) c0078bp.f1368b).hasNext()) {
                    break;
                }
                this.f10027e = this.f10027e.m2183a((jb0) c0078bp.next());
            }
            Iterator it2 = hp2Var.f5129d.iterator();
            while (true) {
                C0078bp c0078bp2 = (C0078bp) it2;
                if (!((Iterator) c0078bp2.f1368b).hasNext()) {
                    break;
                }
                jb0 jb0Var = (jb0) c0078bp2.next();
                iw2.m4271v(this.f10027e.f2849a.mo907a(jb0Var), "Modified document %s not found in view.", jb0Var);
            }
            Iterator it3 = hp2Var.f5130e.iterator();
            while (true) {
                C0078bp c0078bp3 = (C0078bp) it3;
                if (!((Iterator) c0078bp3.f1368b).hasNext()) {
                    break;
                }
                this.f10027e = this.f10027e.m2185q((jb0) c0078bp3.next());
            }
            this.f10025c = hp2Var.f5127b;
        }
        if (!z && this.f10025c) {
            d41 d41Var = this.f10028f;
            this.f10028f = jb0.f6105c;
            Iterator it4 = this.f10026d.f10829b.iterator();
            while (true) {
                C0078bp c0078bp4 = (C0078bp) it4;
                if (!((Iterator) c0078bp4.f1368b).hasNext()) {
                    break;
                }
                kp1 kp1Var2 = (kp1) c0078bp4.next();
                jb0 jb0Var2 = kp1Var2.f6890a;
                if (!this.f10027e.f2849a.mo907a(jb0Var2) && (kp1Var = (kp1) this.f10026d.f10828a.mo908d(jb0Var2)) != null && !kp1Var.m4850c()) {
                    this.f10028f = this.f10028f.m2183a(kp1Var2.f6890a);
                }
            }
            ArrayList arrayList2 = new ArrayList(this.f10028f.f2849a.size() + d41Var.f2849a.size());
            Iterator it5 = d41Var.iterator();
            while (true) {
                C0078bp c0078bp5 = (C0078bp) it5;
                if (!((Iterator) c0078bp5.f1368b).hasNext()) {
                    break;
                }
                jb0 jb0Var3 = (jb0) c0078bp5.next();
                if (!this.f10028f.f2849a.mo907a(jb0Var3)) {
                    arrayList2.add(new oc1(nc1.f8363b, jb0Var3));
                }
            }
            Iterator it6 = this.f10028f.iterator();
            while (true) {
                C0078bp c0078bp6 = (C0078bp) it6;
                if (!((Iterator) c0078bp6.f1368b).hasNext()) {
                    break;
                }
                jb0 jb0Var4 = (jb0) c0078bp6.next();
                if (!d41Var.f2849a.mo907a(jb0Var4)) {
                    arrayList2.add(new oc1(nc1.f8362a, jb0Var4));
                }
            }
            list = arrayList2;
        } else {
            list = Collections.EMPTY_LIST;
        }
        int i2 = (this.f10028f.f2849a.size() == 0 && this.f10025c && !z) ? 3 : 2;
        boolean z2 = i2 != this.f10024b;
        this.f10024b = i2;
        if (arrayList.size() != 0 || z2) {
            g03Var = new g03(this.f10023a, (qb0) y90Var.f14796c, qb0Var, arrayList, i2 == 2, (d41) y90Var.f14798e, z2, false, (hp2Var == null || hp2Var.f5126a.isEmpty()) ? false : true);
        } else {
            g03Var = null;
        }
        return new sy2(i, g03Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198  */
    /* JADX INFO: renamed from: c */
    public final y90 m6368c(b41 b41Var, y90 y90Var) {
        ev1 ev1Var;
        long j;
        vb0 vb0Var;
        char c;
        long size;
        d41 d41Var;
        Object objMo912t;
        boolean z;
        boolean z2;
        boolean z3;
        d41 d41VarM2185q;
        oy2 oy2Var = this;
        xb0 xb0Var = y90Var != null ? (xb0) y90Var.f14797d : new xb0(0);
        qb0 qb0Var = y90Var != null ? (qb0) y90Var.f14796c : oy2Var.f10026d;
        d41 d41VarM2185q2 = y90Var != null ? (d41) y90Var.f14798e : oy2Var.f10029g;
        o22 o22Var = oy2Var.f10023a;
        Long lM6366d = m6366d(o22Var);
        int i = 27;
        Object obj = null;
        long j2 = 0;
        if (lM6366d == null) {
            ev1Var = new ev1(i, obj, obj);
        } else if (!(o22Var instanceof m22)) {
            if (qb0Var.f10828a.size() == -1) {
                ev1Var = new ev1(i, (kp1) qb0Var.f10829b.f2849a.mo911s(), obj);
            } else {
                ev1Var = new ev1(i, obj, obj);
            }
        } else if (lM6366d.longValue() > 0 && qb0Var.f10828a.size() == lM6366d.longValue()) {
            ev1Var = new ev1(i, (kp1) qb0Var.f10829b.f2849a.mo911s(), obj);
        } else if (lM6366d.longValue() >= 0 || qb0Var.f10828a.size() != (-lM6366d.longValue())) {
            ev1Var = new ev1(i, obj, obj);
        } else {
            ev1Var = new ev1(i, obj, (kp1) qb0Var.f10829b.f2849a.mo912t());
        }
        kp1 kp1Var = (kp1) ev1Var.f3682b;
        kp1 kp1Var2 = (kp1) ev1Var.f3683c;
        Iterator it = b41Var.iterator();
        boolean z4 = false;
        qb0 qb0VarM6721d = qb0Var;
        while (true) {
            boolean zHasNext = it.hasNext();
            j = j2;
            vb0Var = vb0.f13262a;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            jb0 jb0Var = (jb0) entry.getKey();
            kp1 kp1Var3 = (kp1) qb0Var.f10828a.mo908d(jb0Var);
            kp1 kp1Var4 = o22Var.m5759b((kp1) entry.getValue()) ? (kp1) entry.getValue() : null;
            if (kp1Var3 == null) {
                z = false;
            } else if (oy2Var.f10029g.f2849a.mo907a(kp1Var3.f6890a)) {
                z = true;
            } else {
                z = false;
            }
            if (kp1Var4 != null) {
                if (!kp1Var4.m4850c()) {
                    z2 = oy2Var.f10029g.f2849a.mo907a(kp1Var4.f6890a) && li2.m5061b(kp1Var4.f6895f, 2);
                }
            }
            if (kp1Var3 == null || kp1Var4 == null) {
                if (kp1Var3 == null && kp1Var4 != null) {
                    xb0Var.m8525a(new wb0(vb0.f13263b, kp1Var4));
                } else if (kp1Var3 == null || kp1Var4 != null) {
                    z3 = false;
                } else {
                    xb0Var.m8525a(new wb0(vb0Var, kp1Var3));
                    if (kp1Var != null || kp1Var2 != null) {
                        z3 = true;
                        z4 = true;
                    }
                }
                z3 = true;
            } else if (kp1Var3.f6894e.equals(kp1Var4.f6894e)) {
                if (z != z2) {
                    xb0Var.m8525a(new wb0(vb0.f13265d, kp1Var4));
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else if (kp1Var3.m4850c() && li2.m5061b(kp1Var4.f6895f, 2) && !kp1Var4.m4850c()) {
                z3 = false;
            } else {
                xb0Var.m8525a(new wb0(vb0.f13264c, kp1Var4));
                Comparator comparatorM5758a = o22Var.m5758a();
                if ((kp1Var != null && comparatorM5758a.compare(kp1Var4, kp1Var) > 0) || (kp1Var2 != null && comparatorM5758a.compare(kp1Var4, kp1Var2) < 0)) {
                    z4 = true;
                }
                z3 = true;
            }
            if (z3) {
                if (kp1Var4 != null) {
                    qb0VarM6721d.getClass();
                    jb0 jb0Var2 = kp1Var4.f6890a;
                    qb0 qb0VarM6721d2 = qb0VarM6721d.m6721d(jb0Var2);
                    qb0VarM6721d = new qb0(qb0VarM6721d2.f10828a.mo915w(jb0Var2, kp1Var4), qb0VarM6721d2.f10829b.m2183a(kp1Var4));
                    d41VarM2185q = kp1Var4.m4850c() ? d41VarM2185q2.m2183a(jb0Var2) : d41VarM2185q2.m2185q(jb0Var2);
                } else {
                    qb0VarM6721d = qb0VarM6721d.m6721d(jb0Var);
                    d41VarM2185q = d41VarM2185q2.m2185q(jb0Var);
                }
                d41VarM2185q2 = d41VarM2185q;
            }
            oy2Var = this;
            j2 = j;
        }
        Long lM6366d2 = m6366d(o22Var);
        if (lM6366d2 != null) {
            boolean z5 = o22Var instanceof m22;
            if (z5) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = qb0VarM6721d.f10829b.iterator();
                while (true) {
                    C0078bp c0078bp = (C0078bp) it2;
                    if (!((Iterator) c0078bp.f1368b).hasNext()) {
                        break;
                    }
                    arrayList.add((kp1) c0078bp.next());
                }
                List<kp1> listM5541a = ((m22) o22Var).f7595a.m5541a(arrayList);
                qb0 qb0VarM6720a = qb0.m6720a(o22Var.m5758a());
                for (kp1 kp1Var5 : listM5541a) {
                    qb0 qb0VarM6721d3 = qb0VarM6720a.m6721d(kp1Var5.f6890a);
                    qb0VarM6720a = new qb0(qb0VarM6721d3.f10828a.mo915w(kp1Var5.f6890a, kp1Var5), qb0VarM6721d3.f10829b.m2183a(kp1Var5));
                }
                Iterator it3 = qb0VarM6721d.f10829b.iterator();
                while (true) {
                    C0078bp c0078bp2 = (C0078bp) it3;
                    if (!((Iterator) c0078bp2.f1368b).hasNext()) {
                        break;
                    }
                    kp1 kp1Var6 = (kp1) c0078bp2.next();
                    if (!qb0VarM6720a.f10828a.mo907a(kp1Var6.f6890a)) {
                        d41 d41VarM2185q3 = d41VarM2185q2.m2185q(kp1Var6.f6890a);
                        xb0Var.m8525a(new wb0(vb0Var, kp1Var6));
                        d41VarM2185q2 = d41VarM2185q3;
                    }
                }
                qb0VarM6721d = qb0VarM6720a;
            } else {
                long jAbs = Math.abs(lM6366d2.longValue());
                if (z5) {
                    Long lM6366d3 = m6366d(o22Var);
                    c = (lM6366d3 == null || lM6366d3.longValue() <= j) ? (char) 2 : (char) 1;
                    for (size = ((long) qb0VarM6721d.f10828a.size()) - jAbs; size > j; size--) {
                        d41Var = qb0VarM6721d.f10829b;
                        if (c == 1) {
                            objMo912t = d41Var.f2849a.mo911s();
                        } else {
                            objMo912t = d41Var.f2849a.mo912t();
                        }
                        kp1 kp1Var7 = (kp1) objMo912t;
                        qb0VarM6721d = qb0VarM6721d.m6721d(kp1Var7.f6890a);
                        d41VarM2185q2 = d41VarM2185q2.m2185q(kp1Var7.f6890a);
                        xb0Var.m8525a(new wb0(vb0Var, kp1Var7));
                    }
                }
                while (size > j) {
                    d41Var = qb0VarM6721d.f10829b;
                    if (c == 1) {
                        objMo912t = d41Var.f2849a.mo911s();
                    } else {
                        objMo912t = d41Var.f2849a.mo912t();
                    }
                    kp1 kp1Var8 = (kp1) objMo912t;
                    qb0VarM6721d = qb0VarM6721d.m6721d(kp1Var8.f6890a);
                    d41VarM2185q2 = d41VarM2185q2.m2185q(kp1Var8.f6890a);
                    xb0Var.m8525a(new wb0(vb0Var, kp1Var8));
                }
            }
        }
        iw2.m4271v(!z4 || y90Var == null, "View was refilled using docs that themselves needed refilling.", new Object[0]);
        return new y90(qb0VarM6721d, xb0Var, d41VarM2185q2, z4);
    }
}
