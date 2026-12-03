package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x30 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14218a = 1;

    /* JADX INFO: renamed from: b */
    public final w30 f14219b;

    /* JADX INFO: renamed from: c */
    public final String f14220c;

    public x30(w30 w30Var) {
        this.f14219b = w30Var;
        this.f14220c = m8455n(w30Var).mo5642q();
    }

    /* JADX INFO: renamed from: a */
    public static ni0 m8447a(gx2 gx2Var) {
        int iM5079t = li2.m5079t(gx2Var.m3559T());
        if (iM5079t == 11) {
            return new ik0(nk0.m5641y(gx2Var.m3551L()));
        }
        if (iM5079t != 13) {
            return new mi0(gx2Var);
        }
        fu0 fu0VarM3552M = gx2Var.m3552M();
        String strM3156y = fu0VarM3552M.m3156y();
        ArrayList arrayList = new ArrayList();
        Iterator it = fu0VarM3552M.m3155w().iterator();
        while (it.hasNext()) {
            arrayList.add(m8447a((gx2) it.next()));
        }
        return new wu0(strM3156y, arrayList, m71.f7649a);
    }

    /* JADX INFO: renamed from: b */
    public static zl0 m8448b(am2 am2Var) {
        int iOrdinal = am2Var.m297z().ordinal();
        int i = 2;
        if (iOrdinal == 0) {
            rl2 rl2VarM295w = am2Var.m295w();
            ArrayList arrayList = new ArrayList();
            Iterator it = rl2VarM295w.m7047w().iterator();
            while (it.hasNext()) {
                arrayList.add(m8448b((am2) it.next()));
            }
            int iOrdinal2 = rl2VarM295w.m7048x().ordinal();
            if (iOrdinal2 == 1) {
                i = 1;
            } else if (iOrdinal2 != 2) {
                iw2.m4262l("Only AND and OR composite filter types are supported.", new Object[0]);
                throw null;
            }
            return new C1073yu(i, arrayList);
        }
        kk0 kk0Var = kk0.NOT_EQUAL;
        kk0 kk0Var2 = kk0.EQUAL;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                iw2.m4262l("Unrecognized Filter.filterType %d", am2Var.m297z());
                throw null;
            }
            gm2 gm2VarM294A = am2Var.m294A();
            nk0 nk0VarM5641y = nk0.m5641y(gm2VarM294A.m3429w().m8614v());
            int iOrdinal3 = gm2VarM294A.m3430x().ordinal();
            if (iOrdinal3 == 1) {
                return lk0.m5091e(nk0VarM5641y, kk0Var2, rx2.f11716b);
            }
            if (iOrdinal3 == 2) {
                return lk0.m5091e(nk0VarM5641y, kk0Var2, rx2.f11717c);
            }
            if (iOrdinal3 == 3) {
                return lk0.m5091e(nk0VarM5641y, kk0Var, rx2.f11716b);
            }
            if (iOrdinal3 == 4) {
                return lk0.m5091e(nk0VarM5641y, kk0Var, rx2.f11717c);
            }
            iw2.m4262l("Unrecognized UnaryFilter.operator %d", gm2VarM294A.m3430x());
            throw null;
        }
        vl2 vl2VarM296y = am2Var.m296y();
        nk0 nk0VarM5641y2 = nk0.m5641y(vl2VarM296y.m8004x().m8614v());
        ul2 ul2VarM8005y = vl2VarM296y.m8005y();
        switch (ul2VarM8005y.ordinal()) {
            case 1:
                kk0Var = kk0.LESS_THAN;
                break;
            case 2:
                kk0Var = kk0.LESS_THAN_OR_EQUAL;
                break;
            case 3:
                kk0Var = kk0.GREATER_THAN;
                break;
            case 4:
                kk0Var = kk0.GREATER_THAN_OR_EQUAL;
                break;
            case 5:
                kk0Var = kk0Var2;
                break;
            case 6:
                break;
            case 7:
                kk0Var = kk0.ARRAY_CONTAINS;
                break;
            case 8:
                kk0Var = kk0.IN;
                break;
            case 9:
                kk0Var = kk0.ARRAY_CONTAINS_ANY;
                break;
            case 10:
                kk0Var = kk0.NOT_IN;
                break;
            default:
                iw2.m4262l("Unhandled FieldFilter.operator %d", ul2VarM8005y);
                throw null;
        }
        return lk0.m5091e(nk0VarM5641y2, kk0Var, vl2VarM296y.m8006z());
    }

    /* JADX INFO: renamed from: e */
    public static v82 m8449e(String str) {
        v82 v82VarM7942z = v82.m7942z(str);
        boolean z = false;
        if (v82VarM7942z.f11958a.size() >= 4 && v82VarM7942z.m7282v(0).equals("projects") && v82VarM7942z.m7282v(2).equals("databases")) {
            z = true;
        }
        iw2.m4271v(z, "Tried to deserialize invalid key %s", v82VarM7942z);
        return v82VarM7942z;
    }

    /* JADX INFO: renamed from: f */
    public static gi2 m8450f(er2 er2Var) {
        if (er2Var.m2798x() == 0 && er2Var.m2797w() == 0) {
            return gi2.f4541b;
        }
        return new gi2(new fr2(er2Var.m2797w(), er2Var.m2798x()));
    }

    /* JADX INFO: renamed from: g */
    public static am2 m8451g(zl0 zl0Var) {
        ql2 ql2Var;
        ul2 ul2Var;
        if (!(zl0Var instanceof lk0)) {
            if (!(zl0Var instanceof C1073yu)) {
                iw2.m4262l("Unrecognized filter type %s", zl0Var.toString());
                throw null;
            }
            C1073yu c1073yu = (C1073yu) zl0Var;
            ArrayList arrayList = c1073yu.f15127a;
            ArrayList arrayList2 = new ArrayList(Collections.unmodifiableList(arrayList).size());
            Iterator it = Collections.unmodifiableList(arrayList).iterator();
            while (it.hasNext()) {
                arrayList2.add(m8451g((zl0) it.next()));
            }
            if (arrayList2.size() == 1) {
                return (am2) arrayList2.get(0);
            }
            pl2 pl2VarM7046y = rl2.m7046y();
            int iM5079t = li2.m5079t(c1073yu.f15128b);
            if (iM5079t == 0) {
                ql2Var = ql2.AND;
            } else {
                if (iM5079t != 1) {
                    iw2.m4262l("Unrecognized composite filter type.", new Object[0]);
                    throw null;
                }
                ql2Var = ql2.OR;
            }
            pl2VarM7046y.m3527d();
            rl2.m7043t((rl2) pl2VarM7046y.f4710b, ql2Var);
            pl2VarM7046y.m3527d();
            rl2.m7044u((rl2) pl2VarM7046y.f4710b, arrayList2);
            yl2 yl2VarM289B = am2.m289B();
            yl2VarM289B.m3527d();
            am2.m292v((am2) yl2VarM289B.f4710b, (rl2) pl2VarM7046y.m3525b());
            return (am2) yl2VarM289B.m3525b();
        }
        lk0 lk0Var = (lk0) zl0Var;
        kk0 kk0Var = lk0Var.f7316a;
        gx2 gx2Var = lk0Var.f7317b;
        nk0 nk0Var = lk0Var.f7318c;
        wl2 wl2VarM8613w = xl2.m8613w();
        String strMo5642q = nk0Var.mo5642q();
        wl2VarM8613w.m3527d();
        xl2.m8611t((xl2) wl2VarM8613w.f4710b, strMo5642q);
        xl2 xl2Var = (xl2) wl2VarM8613w.m3525b();
        if (kk0Var == kk0.EQUAL) {
            if (rx2.m7110G(gx2Var)) {
                return m8454m(xl2Var, fm2.IS_NAN);
            }
            if (gx2Var != null && gx2Var.m3564Y()) {
                return m8454m(xl2Var, fm2.IS_NULL);
            }
        } else if (kk0Var == kk0.NOT_EQUAL) {
            if (rx2.m7110G(gx2Var)) {
                return m8454m(xl2Var, fm2.IS_NOT_NAN);
            }
            if (gx2Var != null && gx2Var.m3564Y()) {
                return m8454m(xl2Var, fm2.IS_NOT_NULL);
            }
        }
        tl2 tl2VarM7999A = vl2.m7999A();
        tl2VarM7999A.m3527d();
        vl2.m8000t((vl2) tl2VarM7999A.f4710b, xl2Var);
        switch (kk0Var.ordinal()) {
            case 0:
                ul2Var = ul2.LESS_THAN;
                break;
            case 1:
                ul2Var = ul2.LESS_THAN_OR_EQUAL;
                break;
            case 2:
                ul2Var = ul2.EQUAL;
                break;
            case 3:
                ul2Var = ul2.NOT_EQUAL;
                break;
            case 4:
                ul2Var = ul2.GREATER_THAN;
                break;
            case 5:
                ul2Var = ul2.GREATER_THAN_OR_EQUAL;
                break;
            case 6:
                ul2Var = ul2.ARRAY_CONTAINS;
                break;
            case 7:
                ul2Var = ul2.ARRAY_CONTAINS_ANY;
                break;
            case 8:
                ul2Var = ul2.IN;
                break;
            case 9:
                ul2Var = ul2.NOT_IN;
                break;
            default:
                iw2.m4262l("Unknown operator %d", kk0Var);
                throw null;
        }
        tl2VarM7999A.m3527d();
        vl2.m8001u((vl2) tl2VarM7999A.f4710b, ul2Var);
        tl2VarM7999A.m3527d();
        vl2.m8002v((vl2) tl2VarM7999A.f4710b, gx2Var);
        yl2 yl2VarM289B2 = am2.m289B();
        yl2VarM289B2.m3527d();
        am2.m290t((am2) yl2VarM289B2.f4710b, (vl2) tl2VarM7999A.m3525b());
        return (am2) yl2VarM289B2.m3525b();
    }

    /* JADX INFO: renamed from: k */
    public static String m8452k(w30 w30Var, v82 v82Var) {
        return ((v82) ((v82) m8455n(w30Var).m7279d("documents")).m7278a(v82Var)).mo5642q();
    }

    /* JADX INFO: renamed from: l */
    public static er2 m8453l(fr2 fr2Var) {
        br2 br2VarM2796y = er2.m2796y();
        long j = fr2Var.f4184a;
        br2VarM2796y.m3527d();
        er2.m2793t((er2) br2VarM2796y.f4710b, j);
        int i = fr2Var.f4185b;
        br2VarM2796y.m3527d();
        er2.m2794u((er2) br2VarM2796y.f4710b, i);
        return (er2) br2VarM2796y.m3525b();
    }

    /* JADX INFO: renamed from: m */
    public static am2 m8454m(xl2 xl2Var, fm2 fm2Var) {
        em2 em2VarM3428y = gm2.m3428y();
        em2VarM3428y.m3527d();
        gm2.m3426u((gm2) em2VarM3428y.f4710b, xl2Var);
        em2VarM3428y.m3527d();
        gm2.m3425t((gm2) em2VarM3428y.f4710b, fm2Var);
        yl2 yl2VarM289B = am2.m289B();
        yl2VarM289B.m3527d();
        am2.m291u((am2) yl2VarM289B.f4710b, (gm2) em2VarM3428y.m3525b());
        return (am2) yl2VarM289B.m3525b();
    }

    /* JADX INFO: renamed from: n */
    public static v82 m8455n(w30 w30Var) {
        return v82.m7941y(Arrays.asList("projects", w30Var.f13703a, "databases", w30Var.f13704b));
    }

    /* JADX INFO: renamed from: o */
    public static v82 m8456o(v82 v82Var) {
        iw2.m4271v(v82Var.f11958a.size() > 4 && v82Var.m7282v(4).equals("documents"), "Tried to deserialize invalid key %s", v82Var);
        return (v82) v82Var.m7283w();
    }

    /* JADX INFO: renamed from: c */
    public jb0 m8457c(String str) {
        v82 v82VarM8449e = m8449e(str);
        String strM7282v = v82VarM8449e.m7282v(1);
        w30 w30Var = this.f14219b;
        iw2.m4271v(strM7282v.equals(w30Var.f13703a), "Tried to deserialize key from different project.", new Object[0]);
        iw2.m4271v(v82VarM8449e.m7282v(3).equals(w30Var.f13704b), "Tried to deserialize key from different database.", new Object[0]);
        return new jb0(m8456o(v82VarM8449e));
    }

    /* JADX INFO: renamed from: d */
    public np1 m8458d(a43 a43Var) {
        uy1 uy1Var;
        rk0 rk0Var;
        uy1 uy1Var2;
        if (a43Var.m81H()) {
            ty1 ty1VarM85z = a43Var.m85z();
            int iM5079t = li2.m5079t(ty1VarM85z.m7608v());
            if (iM5079t == 0) {
                uy1Var2 = new uy1(null, Boolean.valueOf(ty1VarM85z.m7609x()));
            } else if (iM5079t == 1) {
                uy1Var2 = new uy1(m8450f(ty1VarM85z.m7610y()), null);
            } else {
                if (iM5079t != 2) {
                    iw2.m4262l("Unknown precondition", new Object[0]);
                    throw null;
                }
                uy1Var = uy1.f13055c;
            }
            uy1Var = uy1Var2;
        } else {
            uy1Var = uy1.f13055c;
        }
        uy1 uy1Var3 = uy1Var;
        ArrayList arrayList = new ArrayList();
        for (tb0 tb0Var : a43Var.m79F()) {
            int iM5079t2 = li2.m5079t(tb0Var.m7487H());
            if (iM5079t2 == 0) {
                iw2.m4271v(tb0Var.m7486G() == sb0.REQUEST_TIME, "Unknown transform setToServerValue: %s", tb0Var.m7486G());
                rk0Var = new rk0(nk0.m5641y(tb0Var.m7481B()), bf2.f1264a);
            } else if (iM5079t2 == 1) {
                rk0Var = new rk0(nk0.m5641y(tb0Var.m7481B()), new qs1(tb0Var.m7482C()));
            } else if (iM5079t2 == 2) {
                rk0Var = new rk0(nk0.m5641y(tb0Var.m7481B()), new rs1(tb0Var.m7483D()));
            } else if (iM5079t2 == 3) {
                rk0Var = new rk0(nk0.m5641y(tb0Var.m7481B()), new ss1(tb0Var.m7484E()));
            } else if (iM5079t2 == 4) {
                rk0Var = new rk0(nk0.m5641y(tb0Var.m7481B()), new C0064bb((x61) tb0Var.m7480A().mo2206a()));
            } else {
                if (iM5079t2 != 5) {
                    iw2.m4262l("Unknown FieldTransform proto: %s", tb0Var);
                    throw null;
                }
                rk0Var = new rk0(nk0.m5641y(tb0Var.m7481B()), new C0012ab((x61) tb0Var.m7485F().mo2206a()));
            }
            arrayList.add(rk0Var);
        }
        int iOrdinal = a43Var.m75B().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return new d70(m8457c(a43Var.m74A()), uy1Var3);
            }
            if (iOrdinal == 2) {
                return new fy2(m8457c(a43Var.m80G()), uy1Var3);
            }
            iw2.m4262l("Unknown mutation operation: %d", a43Var.m75B());
            throw null;
        }
        if (!a43Var.m84K()) {
            return new jf2(m8457c(a43Var.m77D().m2213y()), new zs1(rx2.m7130p(a43Var.m77D().m2212x())), uy1Var3, arrayList);
        }
        jb0 jb0VarM8457c = m8457c(a43Var.m77D().m2213y());
        zs1 zs1Var = new zs1(rx2.m7130p(a43Var.m77D().m2212x()));
        lb0 lb0VarM78E = a43Var.m78E();
        int iM5010w = lb0VarM78E.m5010w();
        HashSet hashSet = new HashSet(iM5010w);
        for (int i = 0; i < iM5010w; i++) {
            hashSet.add(nk0.m5641y(lb0VarM78E.m5009v(i)));
        }
        return new fw1(jb0VarM8457c, zs1Var, new mk0(hashSet), uy1Var3, arrayList);
    }

    /* JADX INFO: renamed from: h */
    public String m8459h(jb0 jb0Var) {
        return m8452k(this.f14219b, jb0Var.f6106a);
    }

    /* JADX INFO: renamed from: i */
    public a43 m8460i(np1 np1Var) {
        ty1 ty1Var;
        kw0 kw0VarM3525b;
        y33 y33VarM65L = a43.m65L();
        if (np1Var instanceof jf2) {
            jb0 jb0Var = np1Var.f8636a;
            zs1 zs1Var = ((jf2) np1Var).f6171d;
            bb0 bb0VarM2207A = db0.m2207A();
            String strM8459h = m8459h(jb0Var);
            bb0VarM2207A.m3527d();
            db0.m2208t((db0) bb0VarM2207A.f4710b, strM8459h);
            Map mapM7004w = zs1Var.m9254b().m3555P().m7004w();
            bb0VarM2207A.m3527d();
            db0.m2209u((db0) bb0VarM2207A.f4710b).putAll(mapM7004w);
            db0 db0Var = (db0) bb0VarM2207A.m3525b();
            y33VarM65L.m3527d();
            a43.m70v((a43) y33VarM65L.f4710b, db0Var);
        } else if (np1Var instanceof fw1) {
            jb0 jb0Var2 = np1Var.f8636a;
            fw1 fw1Var = (fw1) np1Var;
            zs1 zs1Var2 = fw1Var.f4241d;
            bb0 bb0VarM2207A2 = db0.m2207A();
            String strM8459h2 = m8459h(jb0Var2);
            bb0VarM2207A2.m3527d();
            db0.m2208t((db0) bb0VarM2207A2.f4710b, strM8459h2);
            Map mapM7004w2 = zs1Var2.m9254b().m3555P().m7004w();
            bb0VarM2207A2.m3527d();
            db0.m2209u((db0) bb0VarM2207A2.f4710b).putAll(mapM7004w2);
            db0 db0Var2 = (db0) bb0VarM2207A2.m3525b();
            y33VarM65L.m3527d();
            a43.m70v((a43) y33VarM65L.f4710b, db0Var2);
            mk0 mk0Var = fw1Var.f4242e;
            kb0 kb0VarM5008x = lb0.m5008x();
            Iterator it = mk0Var.f7889a.iterator();
            while (it.hasNext()) {
                String strMo5642q = ((nk0) it.next()).mo5642q();
                kb0VarM5008x.m3527d();
                lb0.m5006t((lb0) kb0VarM5008x.f4710b, strMo5642q);
            }
            lb0 lb0Var = (lb0) kb0VarM5008x.m3525b();
            y33VarM65L.m3527d();
            a43.m68t((a43) y33VarM65L.f4710b, lb0Var);
        } else if (np1Var instanceof d70) {
            String strM8459h3 = m8459h(np1Var.f8636a);
            y33VarM65L.m3527d();
            a43.m72x((a43) y33VarM65L.f4710b, strM8459h3);
        } else {
            if (!(np1Var instanceof fy2)) {
                iw2.m4262l("unknown mutation type %s", np1Var.getClass());
                throw null;
            }
            String strM8459h4 = m8459h(np1Var.f8636a);
            y33VarM65L.m3527d();
            a43.m73y((a43) y33VarM65L.f4710b, strM8459h4);
        }
        List<rk0> list = np1Var.f8638c;
        uy1 uy1Var = np1Var.f8637b;
        for (rk0 rk0Var : list) {
            gs2 gs2Var = rk0Var.f11579b;
            nk0 nk0Var = rk0Var.f11578a;
            if (gs2Var instanceof bf2) {
                rb0 rb0VarM7472I = tb0.m7472I();
                rb0VarM7472I.m6937h(nk0Var.mo5642q());
                rb0VarM7472I.m3527d();
                tb0.m7478y((tb0) rb0VarM7472I.f4710b);
                kw0VarM3525b = rb0VarM7472I.m3525b();
            } else if (gs2Var instanceof C0064bb) {
                rb0 rb0VarM7472I2 = tb0.m7472I();
                rb0VarM7472I2.m6937h(nk0Var.mo5642q());
                C0270db c0270dbM2628A = C0306eb.m2628A();
                List list2 = ((C0064bb) gs2Var).f1637a;
                c0270dbM2628A.m3527d();
                C0306eb.m2630u((C0306eb) c0270dbM2628A.f4710b, list2);
                rb0VarM7472I2.m3527d();
                tb0.m7475v((tb0) rb0VarM7472I2.f4710b, (C0306eb) c0270dbM2628A.m3525b());
                kw0VarM3525b = rb0VarM7472I2.m3525b();
            } else if (gs2Var instanceof C0012ab) {
                rb0 rb0VarM7472I3 = tb0.m7472I();
                rb0VarM7472I3.m6937h(nk0Var.mo5642q());
                C0270db c0270dbM2628A2 = C0306eb.m2628A();
                List list3 = ((C0012ab) gs2Var).f1637a;
                c0270dbM2628A2.m3527d();
                C0306eb.m2630u((C0306eb) c0270dbM2628A2.f4710b, list3);
                rb0VarM7472I3.m3527d();
                tb0.m7477x((tb0) rb0VarM7472I3.f4710b, (C0306eb) c0270dbM2628A2.m3525b());
                kw0VarM3525b = rb0VarM7472I3.m3525b();
            } else if (gs2Var instanceof qs1) {
                rb0 rb0VarM7472I4 = tb0.m7472I();
                rb0VarM7472I4.m6937h(nk0Var.mo5642q());
                gx2 gx2Var = ((qs1) gs2Var).f12517a;
                rb0VarM7472I4.m3527d();
                tb0.m7479z((tb0) rb0VarM7472I4.f4710b, gx2Var);
                kw0VarM3525b = rb0VarM7472I4.m3525b();
            } else if (gs2Var instanceof ss1) {
                rb0 rb0VarM7472I5 = tb0.m7472I();
                rb0VarM7472I5.m6937h(nk0Var.mo5642q());
                gx2 gx2Var2 = ((ss1) gs2Var).f12517a;
                rb0VarM7472I5.m3527d();
                tb0.m7474u((tb0) rb0VarM7472I5.f4710b, gx2Var2);
                kw0VarM3525b = rb0VarM7472I5.m3525b();
            } else {
                if (!(gs2Var instanceof rs1)) {
                    iw2.m4262l("Unknown transform: %s", gs2Var);
                    throw null;
                }
                rb0 rb0VarM7472I6 = tb0.m7472I();
                rb0VarM7472I6.m6937h(nk0Var.mo5642q());
                gx2 gx2Var3 = ((rs1) gs2Var).f12517a;
                rb0VarM7472I6.m3527d();
                tb0.m7473t((tb0) rb0VarM7472I6.f4710b, gx2Var3);
                kw0VarM3525b = rb0VarM7472I6.m3525b();
            }
            y33VarM65L.m3527d();
            a43.m69u((a43) y33VarM65L.f4710b, (tb0) kw0VarM3525b);
        }
        gi2 gi2Var = uy1Var.f13056a;
        Boolean bool = uy1Var.f13057b;
        if (gi2Var != null || bool != null) {
            iw2.m4271v(!(gi2Var == null && bool == null), "Can't serialize an empty precondition", new Object[0]);
            sy1 sy1VarM7607z = ty1.m7607z();
            gi2 gi2Var2 = uy1Var.f13056a;
            if (gi2Var2 != null) {
                er2 er2VarM8453l = m8453l(gi2Var2.f4542a);
                sy1VarM7607z.m3527d();
                ty1.m7605u((ty1) sy1VarM7607z.f4710b, er2VarM8453l);
                ty1Var = (ty1) sy1VarM7607z.m3525b();
            } else {
                if (bool == null) {
                    iw2.m4262l("Unknown Precondition", new Object[0]);
                    throw null;
                }
                boolean zBooleanValue = bool.booleanValue();
                sy1VarM7607z.m3527d();
                ty1.m7604t((ty1) sy1VarM7607z.f4710b, zBooleanValue);
                ty1Var = (ty1) sy1VarM7607z.m3525b();
            }
            y33VarM65L.m3527d();
            a43.m71w((a43) y33VarM65L.f4710b, ty1Var);
        }
        return (a43) y33VarM65L.m3525b();
    }

    /* JADX INFO: renamed from: j */
    public yo2 m8461j(ap2 ap2Var) {
        xo2 xo2VarM8904y = yo2.m8904y();
        ml2 ml2VarM3770M = hm2.m3770M();
        v82 v82Var = ap2Var.f919d;
        long j = ap2Var.f921f;
        List list = ap2Var.f918c;
        C0645nj c0645nj = ap2Var.f923h;
        C0645nj c0645nj2 = ap2Var.f922g;
        String str = ap2Var.f920e;
        w30 w30Var = this.f14219b;
        if (str != null) {
            iw2.m4271v(v82Var.f11958a.size() % 2 == 0, "Collection Group queries should be within a document path or root.", new Object[0]);
            String strM8452k = m8452k(w30Var, v82Var);
            xo2VarM8904y.m3527d();
            yo2.m8902u((yo2) xo2VarM8904y.f4710b, strM8452k);
            nl2 nl2VarM6219x = ol2.m6219x();
            nl2VarM6219x.m3527d();
            ol2.m6217t((ol2) nl2VarM6219x.f4710b, str);
            nl2VarM6219x.m3527d();
            ol2.m6218u((ol2) nl2VarM6219x.f4710b);
            ml2VarM3770M.m3527d();
            hm2.m3771t((hm2) ml2VarM3770M.f4710b, (ol2) nl2VarM6219x.m3525b());
        } else {
            iw2.m4271v(v82Var.f11958a.size() % 2 != 0, "Document queries with filters are not supported.", new Object[0]);
            String strM8452k2 = m8452k(w30Var, (v82) v82Var.m7284x());
            xo2VarM8904y.m3527d();
            yo2.m8902u((yo2) xo2VarM8904y.f4710b, strM8452k2);
            nl2 nl2VarM6219x2 = ol2.m6219x();
            String strM7281u = v82Var.m7281u();
            nl2VarM6219x2.m3527d();
            ol2.m6217t((ol2) nl2VarM6219x2.f4710b, strM7281u);
            ml2VarM3770M.m3527d();
            hm2.m3771t((hm2) ml2VarM3770M.f4710b, (ol2) nl2VarM6219x2.m3525b());
        }
        if (list.size() > 0) {
            am2 am2VarM8451g = m8451g(new C1073yu(1, list));
            ml2VarM3770M.m3527d();
            hm2.m3772u((hm2) ml2VarM3770M.f4710b, am2VarM8451g);
        }
        for (yu1 yu1Var : ap2Var.f917b) {
            bm2 bm2VarM1453x = cm2.m1453x();
            if (li2.m5061b(yu1Var.f15130a, 1)) {
                bm2VarM1453x.m3527d();
                cm2.m1452u((cm2) bm2VarM1453x.f4710b, sl2.ASCENDING);
            } else {
                bm2VarM1453x.m3527d();
                cm2.m1452u((cm2) bm2VarM1453x.f4710b, sl2.DESCENDING);
            }
            nk0 nk0Var = yu1Var.f15131b;
            wl2 wl2VarM8613w = xl2.m8613w();
            String strMo5642q = nk0Var.mo5642q();
            wl2VarM8613w.m3527d();
            xl2.m8611t((xl2) wl2VarM8613w.f4710b, strMo5642q);
            xl2 xl2Var = (xl2) wl2VarM8613w.m3525b();
            bm2VarM1453x.m3527d();
            cm2.m1451t((cm2) bm2VarM1453x.f4710b, xl2Var);
            cm2 cm2Var = (cm2) bm2VarM1453x.m3525b();
            ml2VarM3770M.m3527d();
            hm2.m3773v((hm2) ml2VarM3770M.f4710b, cm2Var);
        }
        if (j != -1) {
            l61 l61VarM5257w = m61.m5257w();
            l61VarM5257w.m3527d();
            m61.m5255t((m61) l61VarM5257w.f4710b, (int) j);
            ml2VarM3770M.m3527d();
            hm2.m3776y((hm2) ml2VarM3770M.f4710b, (m61) l61VarM5257w.m3525b());
        }
        if (c0645nj2 != null) {
            z00 z00VarM3x = a10.m3x();
            List list2 = c0645nj2.f8494b;
            z00VarM3x.m3527d();
            a10.m0t((a10) z00VarM3x.f4710b, list2);
            boolean z = c0645nj2.f8493a;
            z00VarM3x.m3527d();
            a10.m1u((a10) z00VarM3x.f4710b, z);
            ml2VarM3770M.m3527d();
            hm2.m3774w((hm2) ml2VarM3770M.f4710b, (a10) z00VarM3x.m3525b());
        }
        if (c0645nj != null) {
            z00 z00VarM3x2 = a10.m3x();
            List list3 = c0645nj.f8494b;
            z00VarM3x2.m3527d();
            a10.m0t((a10) z00VarM3x2.f4710b, list3);
            boolean z2 = !c0645nj.f8493a;
            z00VarM3x2.m3527d();
            a10.m1u((a10) z00VarM3x2.f4710b, z2);
            ml2VarM3770M.m3527d();
            hm2.m3775x((hm2) ml2VarM3770M.f4710b, (a10) z00VarM3x2.m3525b());
        }
        xo2VarM8904y.m3527d();
        yo2.m8901t((yo2) xo2VarM8904y.f4710b, (hm2) ml2VarM3770M.m3525b());
        return (yo2) xo2VarM8904y.m3525b();
    }

    public String toString() {
        switch (this.f14218a) {
            case 0:
                return "DatabaseInfo(databaseId:" + this.f14219b + " host:firestore.googleapis.com)";
            default:
                return super.toString();
        }
    }

    public x30(w30 w30Var, String str) {
        this.f14219b = w30Var;
        this.f14220c = str;
    }
}
