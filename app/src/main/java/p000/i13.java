package p000;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class i13 extends AbstractC0709p1 {

    /* JADX INFO: renamed from: n */
    public static final C1100zk f5334n = AbstractC0074bl.f1327b;

    /* JADX INFO: renamed from: m */
    public final x30 f5335m;

    public i13(ao0 ao0Var, C0980wb c0980wb, x30 x30Var, c72 c72Var) {
        pn1 pn1Var = do0.f3082b;
        if (pn1Var == null) {
            synchronized (do0.class) {
                try {
                    pn1Var = do0.f3082b;
                    if (pn1Var == null) {
                        on1 on1Var = on1.f9879c;
                        String strM6512a = pn1.m6512a("google.firestore.v1.Firestore", "Listen");
                        ee1 ee1VarM2686x = ee1.m2686x();
                        qi0 qi0Var = p02.f10050a;
                        pn1 pn1Var2 = new pn1(on1Var, strM6512a, new o02(ee1VarM2686x), new o02(fe1.m3045t()), true);
                        do0.f3082b = pn1Var2;
                        pn1Var = pn1Var2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        super(ao0Var, pn1Var, c0980wb, EnumC0943vb.f13253b, EnumC0943vb.f13252a, c72Var);
        this.f5335m = x30Var;
    }

    @Override // p000.AbstractC0709p1
    /* JADX INFO: renamed from: e */
    public final void mo3946e(Object obj) {
        mo3947f((fe1) obj);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0363  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    @Override // p000.AbstractC0709p1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void mo3947f(fe1 fe1Var) {
        h13 h13Var;
        ak2 ak2VarM242h;
        k61 g13Var;
        C0640ne c0640ne;
        C0876ti c0876tiM7543a;
        Iterator it;
        String str;
        C0876ti c0876ti;
        int i;
        gi2 gi2Var;
        kp1 kp1Var;
        jb0 jb0Var;
        k61 e13Var;
        this.f10061k.f5580d = 0L;
        x30 x30Var = this.f5335m;
        x30Var.getClass();
        int iM5079t = li2.m5079t(fe1Var.m3050y());
        h13 h13Var2 = h13.f4782c;
        int i2 = 2;
        if (iM5079t == 0) {
            gp2 gp2VarM3051z = fe1Var.m3051z();
            int iOrdinal = gp2VarM3051z.m3456x().ordinal();
            if (iOrdinal == 0) {
                h13Var = h13.f4780a;
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    bk2 bk2VarM3453t = gp2VarM3051z.m3453t();
                    ak2VarM242h = ak2.m236d(bk2VarM3453t.m1071t()).m242h(bk2VarM3453t.m1072v());
                    h13Var = h13Var2;
                } else if (iOrdinal == 3) {
                    h13Var = h13.f4783d;
                } else {
                    if (iOrdinal != 4) {
                        pt1.m6581o("Unknown target change type");
                        return;
                    }
                    h13Var = h13.f4784e;
                }
                g13Var = new g13(h13Var, gp2VarM3051z.m3458z(), gp2VarM3051z.m3455w(), ak2VarM242h);
            } else {
                h13Var = h13.f4781b;
            }
            ak2VarM242h = null;
            g13Var = new g13(h13Var, gp2VarM3051z.m3458z(), gp2VarM3051z.m3455w(), ak2VarM242h);
        } else if (iM5079t != 1) {
            if (iM5079t == 2) {
                gb0 gb0VarM3047v = fe1Var.m3047v();
                w61 w61VarM3327w = gb0VarM3047v.m3327w();
                kp1 kp1VarM4847g = kp1.m4847g(x30Var.m8457c(gb0VarM3047v.m3325u()), x30.m8450f(gb0VarM3047v.m3326v()));
                e13Var = new e13(Collections.EMPTY_LIST, w61VarM3327w, kp1VarM4847g.f6890a, kp1VarM4847g);
            } else if (iM5079t == 3) {
                ob0 ob0VarM3048w = fe1Var.m3048w();
                e13Var = new e13(Collections.EMPTY_LIST, ob0VarM3048w.m5833v(), x30Var.m8457c(ob0VarM3048w.m5832u()), null);
            } else if (iM5079t != 4) {
                pt1.m6581o("Unknown change type set");
                return;
            } else {
                ei0 ei0VarM3049x = fe1Var.m3049x();
                g13Var = new f13(ei0VarM3049x.m2734v(), new ug1(ei0VarM3049x.m2733t(), ei0VarM3049x.m2735w()));
            }
            g13Var = e13Var;
        } else {
            eb0 eb0VarM3046u = fe1Var.m3046u();
            w61 w61VarM2639w = eb0VarM3046u.m2639w();
            w61 w61VarM2638v = eb0VarM3046u.m2638v();
            jb0 jb0VarM8457c = x30Var.m8457c(eb0VarM3046u.m2637u().m2213y());
            gi2 gi2VarM8450f = x30.m8450f(eb0VarM3046u.m2637u().m2214z());
            iw2.m4271v(!gi2VarM8450f.equals(gi2.f4541b), "Got a document change without an update time", new Object[0]);
            zs1 zs1Var = new zs1(rx2.m7130p(eb0VarM3046u.m2637u().m2212x()));
            kp1 kp1Var2 = new kp1(jb0VarM8457c);
            kp1Var2.m4848a(gi2VarM8450f, zs1Var);
            g13Var = new e13(w61VarM2639w, w61VarM2638v, jb0VarM8457c, kp1Var2);
        }
        gi2 gi2VarM8450f2 = (fe1Var.m3050y() == 1 && fe1Var.m3051z().m3457y() == 0) ? x30.m8450f(fe1Var.m3051z().m3454v()) : gi2.f4541b;
        na0 na0Var = ((c72) this.f10062l).f1591a;
        C0640ne c0640ne2 = (C0640ne) ((ja2) na0Var.f8321c).f6097b;
        HashMap map = (HashMap) na0Var.f8323e;
        ((ru1) na0Var.f8324f).m7091c(2);
        iw2.m4271v((((i13) na0Var.f8325g) == null || ((C0865t7) na0Var.f8327i) == null) ? false : true, "WatchStream and WatchStreamAggregator should both be non-null", new Object[0]);
        boolean z = g13Var instanceof g13;
        g13 g13Var2 = z ? (g13) g13Var : null;
        if (g13Var2 != null) {
            ak2 ak2Var = g13Var2.f4334H;
            if (g13Var2.f4331E.equals(h13Var2) && ak2Var != null) {
                for (Integer num : g13Var2.f4332F) {
                    if (map.containsKey(num)) {
                        map.remove(num);
                        C0865t7 c0865t7 = (C0865t7) na0Var.f8327i;
                        num.getClass();
                        ((HashMap) c0865t7.f12273b).remove(num);
                        int iIntValue = num.intValue();
                        pn2 pn2VarM5608b = c0640ne2.m5608b();
                        pn2VarM5608b.m6516a("handleRejectedListen");
                        HashMap map2 = pn2VarM5608b.f10405g;
                        on2 on2Var = (on2) map2.get(Integer.valueOf(iIntValue));
                        jb0 jb0Var2 = on2Var != null ? on2Var.f9881a : null;
                        if (jb0Var2 != null) {
                            pn2VarM5608b.f10404f.remove(jb0Var2);
                            map2.remove(Integer.valueOf(iIntValue));
                            pn2VarM5608b.m6521g();
                            gi2 gi2Var2 = gi2.f4541b;
                            Map mapSingletonMap = Collections.singletonMap(jb0Var2, kp1.m4847g(jb0Var2, gi2Var2));
                            Set setSingleton = Collections.singleton(jb0Var2);
                            Map map3 = Collections.EMPTY_MAP;
                            pn2VarM5608b.m6518c(new ry0(gi2Var2, map3, map3, mapSingletonMap, setSingleton, 4));
                        } else {
                            C1019xd c1019xd = pn2VarM5608b.f10399a;
                            ((ob2) c1019xd.f14349b).m5842i(new RunnableC0867t9(iIntValue, c1019xd, 2), "Release target");
                            pn2VarM5608b.m6522h(iIntValue, ak2Var);
                        }
                    }
                }
                return;
            }
        }
        if (!(g13Var instanceof e13)) {
            if (g13Var instanceof f13) {
                C0865t7 c0865t8 = (C0865t7) na0Var.f8327i;
                f13 f13Var = (f13) g13Var;
                w30 w30Var = (w30) c0865t8.f12277f;
                na0 na0Var2 = (na0) c0865t8.f12272a;
                ug1 ug1Var = f13Var.f3744F;
                int i3 = ug1Var.f12785b;
                C0838si c0838si = (C0838si) ug1Var.f12786c;
                int i4 = f13Var.f3743E;
                ip2 ip2VarM7435q = c0865t8.m7435q(i4);
                if (ip2VarM7435q != null) {
                    v82 v82VarM4277s = ip2VarM7435q.f5713a.m4277s();
                    if (v82VarM4277s == null) {
                        hp2 hp2VarM5123a = c0865t8.m7431k(i4).m5123a();
                        int size = (hp2VarM5123a.f5128c.f2849a.size() + ((ja2) na0Var2.f8321c).m4433y(i4).f2849a.size()) - hp2VarM5123a.f5130e.f2849a.size();
                        if (size != i3) {
                            if (c0838si == null || !c0838si.m7291w()) {
                                c0876tiM7543a = null;
                            } else {
                                try {
                                    c0876tiM7543a = C0876ti.m7543a(c0838si.m7289t().m2730t(), c0838si.m7289t().m2731v(), c0838si.m7290v());
                                    if (c0876tiM7543a.f12394b == 0) {
                                        c0876tiM7543a = null;
                                    }
                                } catch (C0801ri e) {
                                    xx0.m8677e(2, "WatchChangeAggregator", "Applying bloom filter failed: (" + e.getMessage() + "); ignoring the bloom filter and falling back to full re-query.", new Object[0]);
                                }
                            }
                            if (c0876tiM7543a != null) {
                                d41 d41VarM4433y = ((ja2) na0Var2.f8321c).m4433y(i4);
                                StringBuilder sb = new StringBuilder("projects/");
                                sb.append(w30Var.f13703a);
                                sb.append("/databases/");
                                String strM5071l = li2.m5071l(sb, w30Var.f13704b, "/documents/");
                                Iterator it2 = d41VarM4433y.iterator();
                                int i5 = 0;
                                while (true) {
                                    C0078bp c0078bp = (C0078bp) it2;
                                    if (!((Iterator) c0078bp.f1368b).hasNext()) {
                                        c0640ne = c0640ne2;
                                        if (i3 == size - i5) {
                                            i2 = 1;
                                            break;
                                        } else {
                                            i2 = 3;
                                            break;
                                        }
                                    }
                                    jb0 jb0Var3 = (jb0) c0078bp.next();
                                    String strConcat = strM5071l.concat(jb0Var3.f6106a.mo5642q());
                                    C0640ne c0640ne3 = c0640ne2;
                                    int i6 = c0876tiM7543a.f12394b;
                                    if (i6 == 0) {
                                        c0876ti = c0876tiM7543a;
                                        it = it2;
                                        str = strM5071l;
                                        i = i5;
                                    } else {
                                        it = it2;
                                        str = strM5071l;
                                        byte[] bArrDigest = ((MessageDigest) c0876tiM7543a.f12397e).digest(strConcat.getBytes(StandardCharsets.UTF_8));
                                        if (bArrDigest.length != 16) {
                                            pt1.m6575i(li2.m5070k(new StringBuilder("Invalid md5 hash array length: "), bArrDigest.length, " (expected 16)"));
                                            return;
                                        }
                                        long jM7544b = C0876ti.m7544b(bArrDigest, 0);
                                        char c = '\b';
                                        long jM7544b2 = C0876ti.m7544b(bArrDigest, 8);
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 < c0876tiM7543a.f12395c) {
                                                char c2 = c;
                                                i = i5;
                                                long j = (((long) i7) * jM7544b2) + jM7544b;
                                                long j2 = i6;
                                                long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
                                                if (j3 < j2) {
                                                    j2 = 0;
                                                }
                                                int i8 = (int) (j3 - j2);
                                                c0876ti = c0876tiM7543a;
                                                if ((((AbstractC0074bl) c0876tiM7543a.f12396d).mo1090s(i8 / 8) & (1 << (i8 % 8))) != 0) {
                                                    i7++;
                                                    i5 = i;
                                                    c = c2;
                                                    c0876tiM7543a = c0876ti;
                                                }
                                            } else {
                                                c0876ti = c0876tiM7543a;
                                            }
                                            c0640ne2 = c0640ne3;
                                            it2 = it;
                                            strM5071l = str;
                                            c0876tiM7543a = c0876ti;
                                        }
                                    }
                                    c0865t8.m7436r(i4, jb0Var3, null);
                                    i5 = i + 1;
                                    c0640ne2 = c0640ne3;
                                    it2 = it;
                                    strM5071l = str;
                                    c0876tiM7543a = c0876ti;
                                }
                            } else {
                                c0640ne = c0640ne2;
                            }
                            if (i2 != 1) {
                                c0865t8.m7437s(i4);
                                ((HashMap) c0865t8.f12276e).put(Integer.valueOf(i4), i2 == 3 ? q22.f10641c : q22.f10640b);
                            }
                            tp2 tp2Var = tp2.f12487b;
                            String str2 = w30Var.f13703a;
                            String str3 = w30Var.f13704b;
                            if (c0838si != null) {
                                c0838si.m7289t().m2730t().size();
                                c0838si.m7289t().getClass();
                            }
                            if (str2 == null) {
                                C0933v1.m7865l("Null projectId");
                                return;
                            }
                            if (str3 == null) {
                                C0933v1.m7865l("Null databaseId");
                                return;
                            }
                            Iterator it3 = tp2Var.f12488a.iterator();
                            while (it3.hasNext()) {
                                if (((AtomicReference) it3.next()).get() != null) {
                                    qm0.m6792b();
                                    return;
                                }
                            }
                        }
                    } else if (i3 == 0) {
                        jb0 jb0Var4 = new jb0(v82VarM4277s);
                        c0865t8.m7436r(i4, jb0Var4, kp1.m4847g(jb0Var4, gi2.f4541b));
                    } else {
                        iw2.m4271v(i3 == 1, "Single document existence filter with count: %d", Integer.valueOf(i3));
                    }
                }
            } else {
                c0640ne = c0640ne2;
                iw2.m4271v(z, "Expected watchChange to be an instance of WatchTargetChange", new Object[0]);
                C0865t7 c0865t9 = (C0865t7) na0Var.f8327i;
                g13 g13Var3 = (g13) g13Var;
                c0865t9.getClass();
                HashMap map4 = (HashMap) c0865t9.f12273b;
                ?? arrayList = g13Var3.f4332F;
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                    for (Integer num2 : map4.keySet()) {
                        if (c0865t9.m7433o(num2.intValue())) {
                            arrayList.add(num2);
                        }
                    }
                }
                for (Integer num3 : arrayList) {
                    int iIntValue2 = num3.intValue();
                    lp2 lp2VarM7431k = c0865t9.m7431k(iIntValue2);
                    h13 h13Var3 = g13Var3.f4331E;
                    int iOrdinal2 = h13Var3.ordinal();
                    AbstractC0074bl abstractC0074bl = g13Var3.f4333G;
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1) {
                            int i9 = lp2VarM7431k.f7399a - 1;
                            lp2VarM7431k.f7399a = i9;
                            if (i9 == 0) {
                                lp2VarM7431k.f7401c = false;
                                lp2VarM7431k.f7400b.clear();
                            }
                            if (!abstractC0074bl.isEmpty()) {
                                lp2VarM7431k.f7401c = true;
                                lp2VarM7431k.f7402d = abstractC0074bl;
                            }
                        } else if (iOrdinal2 == i2) {
                            int i10 = lp2VarM7431k.f7399a - 1;
                            lp2VarM7431k.f7399a = i10;
                            if (i10 == 0) {
                                map4.remove(num3);
                            }
                            iw2.m4271v(g13Var3.f4334H == null, "WatchChangeAggregator does not handle errored targets", new Object[0]);
                        } else if (iOrdinal2 != 3) {
                            if (iOrdinal2 != 4) {
                                iw2.m4262l("Unknown target watch change state: %s", h13Var3);
                                throw null;
                            }
                            if (c0865t9.m7433o(iIntValue2)) {
                                c0865t9.m7437s(iIntValue2);
                                if (!abstractC0074bl.isEmpty()) {
                                    lp2VarM7431k.f7401c = true;
                                    lp2VarM7431k.f7402d = abstractC0074bl;
                                }
                            }
                        } else if (c0865t9.m7433o(iIntValue2)) {
                            lp2VarM7431k.f7401c = true;
                            lp2VarM7431k.f7403e = true;
                            if (!abstractC0074bl.isEmpty()) {
                                lp2VarM7431k.f7401c = true;
                                lp2VarM7431k.f7402d = abstractC0074bl;
                            }
                        }
                    } else if (c0865t9.m7433o(iIntValue2) && !abstractC0074bl.isEmpty()) {
                        lp2VarM7431k.f7401c = true;
                        lp2VarM7431k.f7402d = abstractC0074bl;
                    }
                    i2 = 2;
                }
            }
            gi2Var = gi2.f4541b;
            if (!gi2VarM8450f2.equals(gi2Var) || gi2VarM8450f2.compareTo(((ub2) ((C1019xd) na0Var.f8322d).f14357j).m7677b()) < 0) {
            }
            iw2.m4271v(!gi2VarM8450f2.equals(gi2Var), "Can't raise event for unknown SnapshotVersion", new Object[0]);
            C0865t7 c0865t10 = (C0865t7) na0Var.f8327i;
            c0865t10.getClass();
            HashMap map5 = new HashMap();
            for (Map.Entry entry : ((HashMap) c0865t10.f12273b).entrySet()) {
                Integer num4 = (Integer) entry.getKey();
                int iIntValue3 = num4.intValue();
                lp2 lp2Var = (lp2) entry.getValue();
                ip2 ip2VarM7435q2 = c0865t10.m7435q(iIntValue3);
                if (ip2VarM7435q2 != null) {
                    v82 v82VarM4277s2 = ip2VarM7435q2.f5713a.m4277s();
                    if (lp2Var.f7403e && v82VarM4277s2 != null) {
                        jb0 jb0Var5 = new jb0(v82VarM4277s2);
                        if (((HashMap) c0865t10.f12274c).get(jb0Var5) == null && !((ja2) ((na0) c0865t10.f12272a).f8321c).m4433y(iIntValue3).f2849a.mo907a(jb0Var5)) {
                            c0865t10.m7436r(iIntValue3, jb0Var5, kp1.m4847g(jb0Var5, gi2VarM8450f2));
                        }
                    }
                    if (lp2Var.f7401c) {
                        map5.put(num4, lp2Var.m5123a());
                        lp2Var.f7401c = false;
                        lp2Var.f7400b.clear();
                    }
                }
            }
            HashSet hashSet = new HashSet();
            for (Map.Entry entry2 : ((HashMap) c0865t10.f12275d).entrySet()) {
                jb0 jb0Var6 = (jb0) entry2.getKey();
                Iterator it4 = ((Set) entry2.getValue()).iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        hashSet.add(jb0Var6);
                        break;
                    }
                    ip2 ip2VarM7435q3 = c0865t10.m7435q(((Integer) it4.next()).intValue());
                    if (ip2VarM7435q3 != null && !ip2VarM7435q3.f5716d.equals(q22.f10642d)) {
                        break;
                    }
                }
            }
            Iterator it5 = ((HashMap) c0865t10.f12274c).values().iterator();
            while (it5.hasNext()) {
                ((kp1) it5.next()).f6893d = gi2VarM8450f2;
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(map5);
            ry0 ry0Var = new ry0(gi2VarM8450f2, mapUnmodifiableMap, Collections.unmodifiableMap((HashMap) c0865t10.f12276e), Collections.unmodifiableMap((HashMap) c0865t10.f12274c), Collections.unmodifiableSet(hashSet), 4);
            c0865t10.f12274c = new HashMap();
            c0865t10.f12275d = new HashMap();
            c0865t10.f12276e = new HashMap();
            for (Map.Entry entry3 : mapUnmodifiableMap.entrySet()) {
                hp2 hp2Var = (hp2) entry3.getValue();
                if (!hp2Var.f5126a.isEmpty()) {
                    Integer num5 = (Integer) entry3.getKey();
                    num5.getClass();
                    ip2 ip2Var = (ip2) map.get(num5);
                    if (ip2Var != null) {
                        map.put(num5, ip2Var.m4190a(hp2Var.f5126a, gi2VarM8450f2));
                    }
                }
            }
            for (Map.Entry entry4 : ((Map) ry0Var.f11744d).entrySet()) {
                Integer num6 = (Integer) entry4.getKey();
                int iIntValue4 = num6.intValue();
                ip2 ip2Var2 = (ip2) map.get(num6);
                if (ip2Var2 != null) {
                    map.put(num6, ip2Var2.m4190a(AbstractC0074bl.f1327b, ip2Var2.f5717e));
                    na0Var.m5594k(iIntValue4);
                    na0Var.m5595l(new ip2(ip2Var2.f5713a, iIntValue4, ip2Var2.f5715c, (q22) entry4.getValue()));
                }
            }
            c0640ne.m5608b().m6518c(ry0Var);
            return;
        }
        C0865t7 c0865t11 = (C0865t7) na0Var.f8327i;
        e13 e13Var2 = (e13) g13Var;
        c0865t11.getClass();
        Iterator it6 = e13Var2.f3279E.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            kp1Var = e13Var2.f3282H;
            jb0Var = e13Var2.f3281G;
            if (!zHasNext) {
                break;
            }
            Integer num7 = (Integer) it6.next();
            int iIntValue5 = num7.intValue();
            if (kp1Var == null || !kp1Var.m4851d()) {
                c0865t11.m7436r(iIntValue5, jb0Var, kp1Var);
            } else if (c0865t11.m7433o(iIntValue5)) {
                jb0 jb0Var7 = kp1Var.f6890a;
                vb0 vb0Var = ((ja2) ((na0) c0865t11.f12272a).f8321c).m4433y(iIntValue5).f2849a.mo907a(jb0Var7) ? vb0.f13264c : vb0.f13263b;
                lp2 lp2VarM7431k2 = c0865t11.m7431k(iIntValue5);
                lp2VarM7431k2.f7401c = true;
                lp2VarM7431k2.f7400b.put(jb0Var7, vb0Var);
                ((HashMap) c0865t11.f12274c).put(jb0Var7, kp1Var);
                Set hashSet2 = (Set) ((HashMap) c0865t11.f12275d).get(jb0Var7);
                if (hashSet2 == null) {
                    hashSet2 = new HashSet();
                    ((HashMap) c0865t11.f12275d).put(jb0Var7, hashSet2);
                }
                hashSet2.add(num7);
            }
        }
        Iterator it7 = e13Var2.f3280F.iterator();
        while (it7.hasNext()) {
            c0865t11.m7436r(((Integer) it7.next()).intValue(), jb0Var, kp1Var);
        }
        c0640ne = c0640ne2;
        gi2Var = gi2.f4541b;
        if (gi2VarM8450f2.equals(gi2Var)) {
        }
    }
}
