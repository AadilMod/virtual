package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pn2 {

    /* JADX INFO: renamed from: a */
    public final C1019xd f10399a;

    /* JADX INFO: renamed from: b */
    public final na0 f10400b;

    /* JADX INFO: renamed from: l */
    public vv2 f10410l;

    /* JADX INFO: renamed from: m */
    public rn1 f10411m;

    /* JADX INFO: renamed from: c */
    public final HashMap f10401c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f10402d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f10403e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final HashMap f10404f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final HashMap f10405g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final ev1 f10406h = new ev1(6);

    /* JADX INFO: renamed from: i */
    public final HashMap f10407i = new HashMap();

    /* JADX INFO: renamed from: k */
    public final dv1 f10409k = new dv1(1, 1);

    /* JADX INFO: renamed from: j */
    public final HashMap f10408j = new HashMap();

    public pn2(C1019xd c1019xd, na0 na0Var, vv2 vv2Var) {
        this.f10399a = c1019xd;
        this.f10400b = na0Var;
        this.f10410l = vv2Var;
    }

    /* JADX INFO: renamed from: e */
    public static void m6515e(ak2 ak2Var, String str, Object... objArr) {
        zj2 zj2Var = ak2Var.f312a;
        String str2 = ak2Var.f313b;
        if (str2 == null) {
            str2 = "";
        }
        if ((zj2Var == zj2.FAILED_PRECONDITION && str2.contains("requires an index")) || zj2Var == zj2.PERMISSION_DENIED) {
            xx0.m8677e(2, "Firestore", "%s: %s", String.format(str, objArr), ak2Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6516a(String str) {
        iw2.m4271v(this.f10411m != null, "Trying to call %s before setting callback", str);
    }

    /* JADX INFO: renamed from: b */
    public final void m6517b(b41 b41Var, ry0 ry0Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f10401c.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C1019xd c1019xd = this.f10399a;
            if (!zHasNext) {
                this.f10411m.m7064d(arrayList);
                ((ob2) c1019xd.f14349b).m5842i(new bo0(7, c1019xd, arrayList2), "notifyLocalViewChanges");
                return;
            }
            u22 u22Var = (u22) ((Map.Entry) it.next()).getValue();
            oy2 oy2Var = u22Var.f12623c;
            int i = u22Var.f12622b;
            y90 y90VarM6368c = oy2Var.m6368c(b41Var, null);
            int i2 = 0;
            if (y90VarM6368c.f14795b) {
                y90VarM6368c = oy2Var.m6368c((b41) c1019xd.m8535e(u22Var.f12621a, false).f3682b, y90VarM6368c);
            }
            sy2 sy2VarM6367a = u22Var.f12623c.m6367a(y90VarM6368c, ry0Var != null ? (hp2) ((Map) ry0Var.f11743c).get(Integer.valueOf(i)) : null, (ry0Var == null || ((Map) ry0Var.f11744d).get(Integer.valueOf(i)) == null) ? false : true);
            g03 g03Var = (g03) sy2VarM6367a.f12164b;
            m6526l(i, (List) sy2VarM6367a.f12165c);
            if (g03Var != null) {
                arrayList.add(g03Var);
                ArrayList arrayList3 = new ArrayList();
                ib0 ib0Var = jb0.f6104b;
                d41 d41Var = new d41(arrayList3, ib0Var);
                d41 d41Var2 = new d41(new ArrayList(), ib0Var);
                ArrayList arrayList4 = g03Var.f4318d;
                int size = arrayList4.size();
                while (i2 < size) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    wb0 wb0Var = (wb0) obj;
                    vb0 vb0Var = wb0Var.f13806a;
                    kp1 kp1Var = wb0Var.f13807b;
                    int iOrdinal = vb0Var.ordinal();
                    if (iOrdinal == 0) {
                        d41Var2 = d41Var2.m2183a(kp1Var.f6890a);
                    } else if (iOrdinal == 1) {
                        d41Var = d41Var.m2183a(kp1Var.f6890a);
                    }
                }
                arrayList2.add(new df1(i, g03Var.f4319e, d41Var, d41Var2));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6518c(ry0 ry0Var) {
        m6516a("handleRemoteEvent");
        for (Map.Entry entry : ((Map) ry0Var.f11743c).entrySet()) {
            Integer num = (Integer) entry.getKey();
            hp2 hp2Var = (hp2) entry.getValue();
            on2 on2Var = (on2) this.f10405g.get(num);
            if (on2Var != null) {
                d41 d41Var = hp2Var.f5128c;
                d41 d41Var2 = hp2Var.f5130e;
                d41 d41Var3 = hp2Var.f5129d;
                iw2.m4271v(d41Var2.f2849a.size() + (d41Var3.f2849a.size() + d41Var.f2849a.size()) <= 1, "Limbo resolution for single document contains multiple changes.", new Object[0]);
                if (hp2Var.f5128c.f2849a.size() > 0) {
                    on2Var.f9882b = true;
                } else if (d41Var3.f2849a.size() > 0) {
                    iw2.m4271v(on2Var.f9882b, "Received change for limbo target document without add.", new Object[0]);
                } else if (d41Var2.f2849a.size() > 0) {
                    iw2.m4271v(on2Var.f9882b, "Received remove for limbo target document without add.", new Object[0]);
                    on2Var.f9882b = false;
                }
            }
        }
        gi2 gi2Var = (gi2) ry0Var.f11742b;
        C1019xd c1019xd = this.f10399a;
        m6517b((b41) ((ob2) c1019xd.f14349b).m5841h("Apply remote event", new v00(c1019xd, ry0Var, gi2Var, 5)), ry0Var);
    }

    /* JADX INFO: renamed from: d */
    public final int m6519d(o22 o22Var, boolean z) {
        m6516a("listen");
        HashMap map = this.f10401c;
        iw2.m4271v(!map.containsKey(o22Var), "We already listen to query: %s", o22Var);
        iw2 iw2VarM5760c = o22Var.m5760c();
        C1019xd c1019xd = this.f10399a;
        ip2 ip2VarM8532b = c1019xd.m8532b(iw2VarM5760c);
        int i = ip2VarM8532b.f5714b;
        AbstractC0074bl abstractC0074bl = ip2VarM8532b.f5719g;
        ev1 ev1VarM8535e = c1019xd.m8535e(o22Var, true);
        Integer numValueOf = Integer.valueOf(i);
        HashMap map2 = this.f10402d;
        boolean z2 = (map2.get(numValueOf) != null ? ((u22) map.get((o22) ((List) map2.get(Integer.valueOf(i))).get(0))).f12623c.f10024b : 1) == 3;
        d41 d41Var = jb0.f6105c;
        hp2 hp2Var = new hp2(abstractC0074bl, z2, d41Var, d41Var, d41Var);
        oy2 oy2Var = new oy2(o22Var, (d41) ev1VarM8535e.f3683c);
        sy2 sy2VarM6367a = oy2Var.m6367a(oy2Var.m6368c((b41) ev1VarM8535e.f3682b, null), hp2Var, false);
        m6526l(i, (List) sy2VarM6367a.f12165c);
        map.put(o22Var, new u22(o22Var, i, oy2Var));
        if (!map2.containsKey(Integer.valueOf(i))) {
            map2.put(Integer.valueOf(i), new ArrayList(1));
        }
        ((List) map2.get(Integer.valueOf(i))).add(o22Var);
        this.f10411m.m7064d(Collections.singletonList((g03) sy2VarM6367a.f12164b));
        if (z) {
            this.f10400b.m5589e(ip2VarM8532b);
        }
        return ip2VarM8532b.f5714b;
    }

    /* JADX INFO: renamed from: f */
    public final void m6520f(int i, ak2 ak2Var) {
        Map map = (Map) this.f10407i.get(this.f10410l);
        if (map != null) {
            Integer numValueOf = Integer.valueOf(i);
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) map.get(numValueOf);
            if (taskCompletionSource != null) {
                if (ak2Var != null) {
                    taskCompletionSource.setException(jw2.m4608e(ak2Var));
                } else {
                    taskCompletionSource.setResult(null);
                }
                map.remove(numValueOf);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6521g() {
        while (true) {
            LinkedHashSet linkedHashSet = this.f10403e;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            HashMap map = this.f10404f;
            if (map.size() >= 100) {
                return;
            }
            Iterator it = linkedHashSet.iterator();
            jb0 jb0Var = (jb0) it.next();
            it.remove();
            dv1 dv1Var = this.f10409k;
            int i = dv1Var.f3199b;
            dv1Var.f3199b = i + 2;
            this.f10405g.put(Integer.valueOf(i), new on2(jb0Var));
            map.put(jb0Var, Integer.valueOf(i));
            this.f10400b.m5589e(new ip2(new kp2(new i22(jb0Var.f6106a, Collections.EMPTY_LIST).m3961f()), i, -1L, q22.f10642d));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6522h(int i, ak2 ak2Var) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.f10402d;
        for (o22 o22Var : (List) map.get(numValueOf)) {
            this.f10401c.remove(o22Var);
            if (!ak2Var.m240f()) {
                HashMap map2 = (HashMap) this.f10411m.f11608d;
                fh0 fh0Var = (fh0) map2.get(o22Var);
                if (fh0Var != null) {
                    ArrayList arrayList = fh0Var.f3949a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((l22) obj).f7038c.mo2572a(null, jw2.m4608e(ak2Var));
                    }
                }
                map2.remove(o22Var);
                m6515e(ak2Var, "Listen for %s failed", o22Var);
            }
        }
        map.remove(Integer.valueOf(i));
        ev1 ev1Var = this.f10406h;
        ev1Var.getClass();
        C0078bp c0078bpM2184d = ((d41) ev1Var.f3683c).m2184d(new mb0(jb0.m4435c(), i));
        d41 d41VarM2183a = jb0.f6105c;
        while (((Iterator) c0078bpM2184d.f1368b).hasNext()) {
            mb0 mb0Var = (mb0) c0078bpM2184d.next();
            if (mb0Var.f7697b != i) {
                break;
            } else {
                d41VarM2183a = d41VarM2183a.m2183a(mb0Var.f7696a);
            }
        }
        ev1Var.m2826J(i);
        Iterator it = d41VarM2183a.iterator();
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                return;
            }
            jb0 jb0Var = (jb0) c0078bp.next();
            if (!ev1Var.m2840m(jb0Var)) {
                m6523i(jb0Var);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6523i(jb0 jb0Var) {
        this.f10403e.remove(jb0Var);
        HashMap map = this.f10404f;
        Integer num = (Integer) map.get(jb0Var);
        if (num != null) {
            this.f10400b.m5599p(num.intValue());
            map.remove(jb0Var);
            this.f10405g.remove(num);
            m6521g();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6524j(int i) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.f10408j;
        if (map.containsKey(numValueOf)) {
            Iterator it = ((List) map.get(Integer.valueOf(i))).iterator();
            while (it.hasNext()) {
                ((TaskCompletionSource) it.next()).setResult(null);
            }
            map.remove(Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6525k(o22 o22Var, boolean z) {
        m6516a("stopListening");
        HashMap map = this.f10401c;
        u22 u22Var = (u22) map.get(o22Var);
        iw2.m4271v(u22Var != null, "Trying to stop listening to a query not found", new Object[0]);
        map.remove(o22Var);
        int i = u22Var.f12622b;
        List list = (List) this.f10402d.get(Integer.valueOf(i));
        list.remove(o22Var);
        if (list.isEmpty()) {
            C1019xd c1019xd = this.f10399a;
            ((ob2) c1019xd.f14349b).m5842i(new RunnableC0867t9(i, c1019xd, 2), "Release target");
            if (z) {
                this.f10400b.m5599p(i);
            }
            m6522h(i, ak2.f300e);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6526l(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oc1 oc1Var = (oc1) it.next();
            nc1 nc1Var = oc1Var.f8937a;
            jb0 jb0Var = oc1Var.f8938b;
            int iOrdinal = nc1Var.ordinal();
            ev1 ev1Var = this.f10406h;
            if (iOrdinal == 0) {
                ev1Var.getClass();
                mb0 mb0Var = new mb0(jb0Var, i);
                ev1Var.f3682b = ((d41) ev1Var.f3682b).m2183a(mb0Var);
                ev1Var.f3683c = ((d41) ev1Var.f3683c).m2183a(mb0Var);
                if (!this.f10404f.containsKey(jb0Var)) {
                    LinkedHashSet linkedHashSet = this.f10403e;
                    if (!linkedHashSet.contains(jb0Var)) {
                        xx0.m8677e(1, "pn2", "New document in limbo: %s", jb0Var);
                        linkedHashSet.add(jb0Var);
                        m6521g();
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    iw2.m4262l("Unknown limbo change type: %s", oc1Var.f8937a);
                    throw null;
                }
                xx0.m8677e(1, "pn2", "Document no longer in limbo: %s", jb0Var);
                ev1Var.getClass();
                mb0 mb0Var2 = new mb0(jb0Var, i);
                ev1Var.f3682b = ((d41) ev1Var.f3682b).m2185q(mb0Var2);
                ev1Var.f3683c = ((d41) ev1Var.f3683c).m2185q(mb0Var2);
                if (!ev1Var.m2840m(jb0Var)) {
                    m6523i(jb0Var);
                }
            }
        }
    }
}
