package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qn2 {

    /* JADX INFO: renamed from: a */
    public final HashMap f11066a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final yr1 f11067b;

    public qn2(yr1 yr1Var) {
        this.f11067b = yr1Var;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m6821a(ge0 ge0Var, sy2 sy2Var, rr1 rr1Var) {
        p22 p22Var = ((su1) ge0Var.f4455b).f12115b;
        HashMap map = this.f11066a;
        if (p22Var != null) {
            py2 py2Var = (py2) map.get(p22Var);
            mb1.m5311s(py2Var != null);
            return m6822b(py2Var, ge0Var, sy2Var, rr1Var);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(m6822b((py2) ((Map.Entry) it.next()).getValue(), ge0Var, sy2Var, rr1Var));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0235  */
    /* JADX INFO: renamed from: b */
    public final ArrayList m6822b(py2 py2Var, ge0 ge0Var, sy2 sy2Var, rr1 rr1Var) {
        ev1 ev1Var;
        ev1 ev1VarM8158m;
        ev1 ev1Var2;
        i51 i51VarMo4068k;
        rr1 rr1VarM5794p;
        ev1 ev1Var3;
        String str;
        sy2 sy2Var2 = sy2Var;
        iw1 iw1Var = (iw1) sy2Var2.f12164b;
        o51 o51Var = (o51) sy2Var2.f12165c;
        py2Var.getClass();
        t22 t22Var = py2Var.f10589a;
        int i = ge0Var.f4454a;
        if (i == 2 && ((su1) ge0Var.f4455b).f12115b != null) {
            mb1.m5310r("We should always have a full cache before handling merges", py2Var.f10591c.m2845r() != null);
            mb1.m5310r("Missing event cache, even though we have a server cache", py2Var.f10591c.m2844q() != null);
        }
        ev1 ev1VarM8157j = py2Var.f10591c;
        w73 w73Var = py2Var.f10590b;
        w73Var.getClass();
        tr1 tr1Var = (tr1) w73Var.f13766a;
        C0844so c0844so = new C0844so(0);
        int iM5079t = li2.m5079t(i);
        if (iM5079t == 0) {
            ev1Var = ev1VarM8157j;
            sv1 sv1Var = (sv1) ge0Var;
            su1 su1Var = (su1) sv1Var.f4455b;
            int i2 = su1Var.f12114a;
            if (i2 == 1) {
                ev1VarM8158m = w73Var.m8159n(ev1Var, (iw1) sv1Var.f4456c, sv1Var.f12126d, sy2Var, rr1Var, c0844so);
            } else {
                mb1.m5311s(i2 == 2);
                ev1VarM8158m = w73Var.m8158m(ev1Var, (iw1) sv1Var.f4456c, sv1Var.f12126d, sy2Var, rr1Var, su1Var.f12116c || (((C0316el) ev1Var.f3683c).f3543c && !((iw1) sv1Var.f4456c).isEmpty()), c0844so);
            }
        } else if (iM5079t == 1) {
            ev1Var2 = ev1VarM8157j;
            C0844so c0844so2 = c0844so;
            wl1 wl1Var = (wl1) ge0Var;
            su1 su1Var2 = (su1) wl1Var.f4455b;
            int i3 = su1Var2.f12114a;
            if (i3 == 1) {
                iw1 iw1Var2 = (iw1) wl1Var.f4456c;
                f41<Map.Entry> f41Var = wl1Var.f13960d.f4220a;
                mb1.m5310r("Can't have a merge that is an overwrite", ((rr1) f41Var.f3778a) == null);
                ev1 ev1VarM8159n = ev1Var2;
                for (Map.Entry entry : f41Var) {
                    iw1 iw1VarM4222q = iw1Var2.m4222q((iw1) entry.getKey());
                    if (((C0316el) ev1Var2.f3682b).m2751a(iw1VarM4222q.m4226v())) {
                        ev1VarM8159n = w73Var.m8159n(ev1VarM8159n, iw1VarM4222q, (rr1) entry.getValue(), sy2Var2, rr1Var, c0844so2);
                    }
                    sy2Var2 = sy2Var;
                    c0844so2 = c0844so2;
                }
                c0844so = c0844so2;
                for (Map.Entry entry2 : f41Var) {
                    iw1 iw1VarM4222q2 = iw1Var2.m4222q((iw1) entry2.getKey());
                    if (!((C0316el) ev1Var2.f3682b).m2751a(iw1VarM4222q2.m4226v())) {
                        ev1VarM8159n = w73Var.m8159n(ev1VarM8159n, iw1VarM4222q2, (rr1) entry2.getValue(), sy2Var, rr1Var, c0844so);
                    }
                }
                ev1VarM8158m = ev1VarM8159n;
                ev1Var = ev1Var2;
                c0844so = c0844so;
            } else {
                mb1.m5311s(i3 == 2);
                boolean z = su1Var2.f12116c || ((C0316el) ev1Var2.f3683c).f3543c;
                iw1 iw1Var3 = (iw1) wl1Var.f4456c;
                C0363fv c0363fv = wl1Var.f13960d;
                ev1Var = ev1Var2;
                c0844so = c0844so2;
                ev1VarM8158m = w73Var.m8157j(ev1Var, iw1Var3, c0363fv, sy2Var, rr1Var, z, c0844so);
            }
        } else if (iM5079t == 2) {
            C0971w2 c0971w2 = (C0971w2) ge0Var;
            boolean z2 = c0971w2.f13690d;
            iw1 iw1Var4 = (iw1) c0971w2.f4456c;
            if (z2) {
                C0844so c0844so3 = c0844so;
                if (sy2Var2.m7392s(iw1Var4) != null) {
                    ev1VarM8158m = ev1VarM8157j;
                    c0844so3 = c0844so3;
                } else {
                    s31 s31Var = new s31(sy2Var2, ev1VarM8157j, rr1Var, 26);
                    C0316el c0316el = (C0316el) ev1VarM8157j.f3682b;
                    C0316el c0316el2 = (C0316el) ev1VarM8157j.f3683c;
                    boolean z3 = c0316el2.f3542b;
                    i51 i51Var = c0316el.f3541a;
                    if (iw1Var4.isEmpty() || iw1Var4.m4226v().equals(C1067yo.f15062d)) {
                        z3 = z3;
                        c0844so3 = c0844so3;
                        i51VarMo4068k = tr1Var.mo4068k(i51Var, new i51(z3 ? o51Var.m5794p(iw1Var, ev1VarM8157j.m2845r(), Collections.EMPTY_LIST, false) : sy2Var2.m7385f(c0316el2.f3541a.f5391a), tr1Var.getIndex()), c0844so3);
                    } else {
                        C1067yo c1067yoM4226v = iw1Var4.m4226v();
                        rr1 rr1VarM7384e = sy2Var2.m7384e(c1067yoM4226v, c0316el2);
                        if (rr1VarM7384e == null && c0316el2.m2751a(c1067yoM4226v)) {
                            rr1VarM7384e = i51Var.f5391a.mo1768e(c1067yoM4226v);
                        }
                        if (rr1VarM7384e != null) {
                            i51VarMo4068k = tr1Var.mo4078q(i51Var, c1067yoM4226v, rr1VarM7384e, iw1Var4.m4228y(), s31Var, c0844so3);
                        } else {
                            if (rr1VarM7384e == null && ((C0316el) ev1VarM8157j.f3682b).f3541a.f5391a.mo1775l(c1067yoM4226v)) {
                                i51VarMo4068k = tr1Var.mo4078q(i51Var, c1067yoM4226v, jf0.f6169e, iw1Var4.m4228y(), s31Var, c0844so3);
                            } else {
                                i51VarMo4068k = i51Var;
                            }
                            if (i51VarMo4068k.f5391a.isEmpty() && z3 != 0) {
                                rr1VarM5794p = o51Var.m5794p(iw1Var, ev1VarM8157j.m2845r(), Collections.EMPTY_LIST, false);
                                if (rr1VarM5794p.mo1773j()) {
                                    i51VarMo4068k = tr1Var.mo4068k(i51VarMo4068k, new i51(rr1VarM5794p, tr1Var.getIndex()), c0844so3);
                                }
                            }
                        }
                        if (i51VarMo4068k.f5391a.isEmpty()) {
                            rr1VarM5794p = o51Var.m5794p(iw1Var, ev1VarM8157j.m2845r(), Collections.EMPTY_LIST, false);
                            if (rr1VarM5794p.mo1773j()) {
                                i51VarMo4068k = tr1Var.mo4068k(i51VarMo4068k, new i51(rr1VarM5794p, tr1Var.getIndex()), c0844so3);
                            }
                        }
                    }
                    ev1VarM8158m = ev1VarM8157j.m2831O(i51VarMo4068k, z3 || sy2Var2.m7392s(iw1.f5843d) != null, tr1Var.mo4072m());
                }
                ev1Var = ev1VarM8157j;
                c0844so = c0844so3;
            } else {
                f41 f41Var2 = c0971w2.f13691e;
                if (sy2Var2.m7392s(iw1Var4) != null) {
                    ev1Var2 = ev1VarM8157j;
                } else {
                    C0316el c0316el3 = (C0316el) ev1VarM8157j.f3683c;
                    boolean z4 = c0316el3.f3543c;
                    i51 i51Var2 = c0316el3.f3541a;
                    if (f41Var2.f3778a == null) {
                        C0363fv c0363fvM3160a = C0363fv.f4219b;
                        Iterator it = f41Var2.iterator();
                        while (it.hasNext()) {
                            iw1 iw1Var5 = (iw1) ((Map.Entry) it.next()).getKey();
                            iw1 iw1VarM4222q3 = iw1Var4.m4222q(iw1Var5);
                            if (c0316el3.m2752b(iw1VarM4222q3)) {
                                c0363fvM3160a = c0363fvM3160a.m3160a(iw1Var5, i51Var2.f5391a.mo1771h(iw1VarM4222q3));
                            }
                        }
                        ev1Var3 = ev1VarM8157j;
                        ev1VarM8157j = w73Var.m8157j(ev1Var3, iw1Var4, c0363fvM3160a, sy2Var, rr1Var, z4, c0844so);
                    } else if ((iw1Var4.isEmpty() && c0316el3.f3542b) || c0316el3.m2752b(iw1Var4)) {
                        ev1Var3 = ev1VarM8157j;
                        ev1VarM8157j = w73Var.m8158m(ev1Var3, iw1Var4, i51Var2.f5391a.mo1771h(iw1Var4), sy2Var2, rr1Var, z4, c0844so);
                    } else {
                        ev1Var3 = ev1VarM8157j;
                        if (iw1Var4.isEmpty()) {
                            C0363fv c0363fvM3160a2 = C0363fv.f4219b;
                            for (zp1 zp1Var : i51Var2.f5391a) {
                                C1067yo c1067yo = zp1Var.f15691a;
                                rr1 rr1Var2 = zp1Var.f15692b;
                                c0363fvM3160a2.getClass();
                                c0363fvM3160a2 = c0363fvM3160a2.m3160a(new iw1(c1067yo), rr1Var2);
                            }
                            ev1VarM8157j = w73Var.m8157j(ev1Var3, iw1Var4, c0363fvM3160a2, sy2Var, rr1Var, z4, c0844so);
                        } else {
                            ev1VarM8157j = ev1Var3;
                            ev1Var2 = ev1VarM8157j;
                        }
                    }
                    ev1Var2 = ev1Var3;
                }
                ev1VarM8158m = ev1VarM8157j;
                ev1Var = ev1Var2;
                c0844so = c0844so;
            }
        } else {
            if (iM5079t != 3) {
                if (i == 1) {
                    str = "Overwrite";
                } else if (i == 2) {
                    str = "Merge";
                } else if (i != 3) {
                    str = i != 4 ? "null" : "ListenComplete";
                } else {
                    str = "AckUserWrite";
                }
                C0933v1.m7857d("Unknown operation: ".concat(str));
                return null;
            }
            iw1 iw1Var6 = (iw1) ge0Var.f4456c;
            C0316el c0316el4 = (C0316el) ev1VarM8157j.f3683c;
            i51 i51Var3 = c0316el4.f3541a;
            boolean z5 = c0316el4.f3542b || iw1Var6.isEmpty();
            ev1VarM8158m = w73Var.m8163r(new ev1(29, (C0316el) ev1VarM8157j.f3682b, new C0316el(i51Var3, z5, c0316el4.f3543c)), iw1Var6, sy2Var, w73.f13765d, c0844so);
            ev1Var = ev1VarM8157j;
        }
        ArrayList arrayList = new ArrayList(new ArrayList(c0844so.f12075a.values()));
        C0316el c0316el5 = (C0316el) ev1VarM8158m.f3682b;
        boolean z6 = c0316el5.f3542b;
        i51 i51Var4 = c0316el5.f3541a;
        if (z6) {
            rr1 rr1Var3 = i51Var4.f5391a;
            boolean z7 = rr1Var3.mo1773j() || rr1Var3.isEmpty();
            if (!arrayList.isEmpty() || !((C0316el) ev1Var.f3682b).f3542b || ((z7 && !rr1Var3.equals(ev1Var.m2844q())) || !rr1Var3.mo1769f().equals(ev1Var.m2844q().mo1769f()))) {
                arrayList.add(new C0112cn(5, i51Var4, null, null));
            }
        }
        mb1.m5310r("Once a server snap is complete, it should never go back", ((C0316el) ev1VarM8158m.f3683c).f3542b || !((C0316el) ev1Var.f3683c).f3542b);
        py2Var.f10591c = ev1VarM8158m;
        ArrayList arrayListM6608a = py2Var.m6608a(arrayList, ((C0316el) ev1VarM8158m.f3682b).f3541a, null);
        if (!t22Var.f12213b.m6395d()) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                C0112cn c0112cn = (C0112cn) obj;
                int i5 = c0112cn.f1761a;
                C1067yo c1067yo2 = c0112cn.f1764d;
                if (i5 == 2) {
                    hashSet2.add(c1067yo2);
                } else if (i5 == 1) {
                    hashSet.add(c1067yo2);
                }
            }
            if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                this.f11067b.m8928g();
            }
        }
        return arrayListM6608a;
    }

    /* JADX INFO: renamed from: c */
    public final rr1 m6823c(iw1 iw1Var) {
        rr1 rr1VarMo1771h;
        Iterator it = this.f11066a.values().iterator();
        do {
            rr1VarMo1771h = null;
            if (!it.hasNext()) {
                break;
            }
            py2 py2Var = (py2) it.next();
            rr1 rr1VarM2845r = py2Var.f10591c.m2845r();
            if (rr1VarM2845r != null && (py2Var.f10589a.f12213b.m6395d() || (!iw1Var.isEmpty() && !rr1VarM2845r.mo1768e(iw1Var.m4226v()).isEmpty()))) {
                rr1VarMo1771h = rr1VarM2845r.mo1771h(iw1Var);
            }
        } while (rr1VarMo1771h == null);
        return rr1VarMo1771h;
    }

    /* JADX INFO: renamed from: d */
    public final py2 m6824d() {
        Iterator it = this.f11066a.entrySet().iterator();
        while (it.hasNext()) {
            py2 py2Var = (py2) ((Map.Entry) it.next()).getValue();
            if (py2Var.f10589a.f12213b.m6395d()) {
                return py2Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m6825e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f11066a.entrySet().iterator();
        while (it.hasNext()) {
            py2 py2Var = (py2) ((Map.Entry) it.next()).getValue();
            if (!py2Var.f10589a.f12213b.m6395d()) {
                arrayList.add(py2Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final py2 m6826f(t22 t22Var, sy2 sy2Var, C0316el c0316el) {
        boolean z;
        py2 py2Var = (py2) this.f11066a.get(t22Var.f12213b);
        if (py2Var != null) {
            return py2Var;
        }
        boolean z2 = c0316el.f3542b;
        i51 i51Var = c0316el.f3541a;
        rr1 rr1VarM5794p = ((o51) sy2Var.f12165c).m5794p((iw1) sy2Var.f12164b, z2 ? i51Var.f5391a : null, Collections.EMPTY_LIST, false);
        if (rr1VarM5794p != null) {
            z = true;
        } else {
            rr1 rr1Var = i51Var.f5391a;
            if (rr1Var == null) {
                rr1Var = jf0.f6169e;
            }
            rr1VarM5794p = sy2Var.m7385f(rr1Var);
            z = false;
        }
        return new py2(t22Var, new ev1(29, new C0316el(new i51(rr1VarM5794p, t22Var.f12213b.f10097e), z, false), c0316el));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6827g() {
        return m6824d() != null;
    }

    /* JADX INFO: renamed from: h */
    public final py2 m6828h(t22 t22Var) {
        return t22Var.f12213b.m6395d() ? m6824d() : (py2) this.f11066a.get(t22Var.f12213b);
    }
}
