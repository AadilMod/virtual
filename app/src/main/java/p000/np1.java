package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class np1 {

    /* JADX INFO: renamed from: a */
    public final jb0 f8636a;

    /* JADX INFO: renamed from: b */
    public final uy1 f8637b;

    /* JADX INFO: renamed from: c */
    public final List f8638c;

    public np1(jb0 jb0Var, uy1 uy1Var, List list) {
        this.f8636a = jb0Var;
        this.f8637b = uy1Var;
        this.f8638c = list;
    }

    /* JADX INFO: renamed from: c */
    public static np1 m5667c(kp1 kp1Var, mk0 mk0Var) {
        boolean zM4850c = kp1Var.m4850c();
        jb0 jb0Var = kp1Var.f6890a;
        if (!zM4850c) {
            return null;
        }
        if (mk0Var != null && mk0Var.f7889a.isEmpty()) {
            return null;
        }
        if (mk0Var == null) {
            return li2.m5061b(kp1Var.f6891b, 3) ? new d70(jb0Var, uy1.f13055c) : new jf2(jb0Var, kp1Var.f6894e, uy1.f13055c, new ArrayList());
        }
        zs1 zs1Var = kp1Var.f6894e;
        zs1 zs1Var2 = new zs1();
        HashSet hashSet = new HashSet();
        for (nk0 nk0Var : mk0Var.f7889a) {
            if (!hashSet.contains(nk0Var)) {
                if (zs1Var.m9255e(nk0Var) == null && nk0Var.f11958a.size() > 1) {
                    nk0Var = (nk0) nk0Var.m7284x();
                }
                zs1Var2.m9256f(nk0Var, zs1Var.m9255e(nk0Var));
                hashSet.add(nk0Var);
            }
        }
        return new fw1(jb0Var, zs1Var2, new mk0(hashSet), uy1.f13055c);
    }

    /* JADX INFO: renamed from: a */
    public abstract mk0 mo2191a(kp1 kp1Var, mk0 mk0Var, fr2 fr2Var);

    /* JADX INFO: renamed from: b */
    public abstract void mo2192b(kp1 kp1Var, pp1 pp1Var);

    /* JADX INFO: renamed from: d */
    public abstract mk0 mo2193d();

    /* JADX INFO: renamed from: e */
    public final boolean m5668e(np1 np1Var) {
        return this.f8636a.equals(np1Var.f8636a) && this.f8637b.equals(np1Var.f8637b);
    }

    /* JADX INFO: renamed from: f */
    public final int m5669f() {
        return this.f8637b.hashCode() + (this.f8636a.f6106a.hashCode() * 31);
    }

    /* JADX INFO: renamed from: g */
    public final String m5670g() {
        return "key=" + this.f8636a + ", precondition=" + this.f8637b;
    }

    /* JADX INFO: renamed from: h */
    public final HashMap m5671h(fr2 fr2Var, kp1 kp1Var) {
        List<rk0> list = this.f8638c;
        HashMap map = new HashMap(list.size());
        for (rk0 rk0Var : list) {
            gs2 gs2Var = rk0Var.f11579b;
            nk0 nk0Var = rk0Var.f11578a;
            map.put(nk0Var, gs2Var.mo1033b(kp1Var.f6894e.m9255e(nk0Var), fr2Var));
        }
        return map;
    }

    /* JADX INFO: renamed from: i */
    public final HashMap m5672i(kp1 kp1Var, ArrayList arrayList) {
        List list = this.f8638c;
        HashMap map = new HashMap(list.size());
        iw2.m4271v(list.size() == arrayList.size(), "server transform count (%d) should match field transform count (%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(list.size()));
        for (int i = 0; i < arrayList.size(); i++) {
            rk0 rk0Var = (rk0) list.get(i);
            gs2 gs2Var = rk0Var.f11579b;
            nk0 nk0Var = rk0Var.f11578a;
            map.put(nk0Var, gs2Var.mo1032a(kp1Var.f6894e.m9255e(nk0Var), (gx2) arrayList.get(i)));
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public final void m5673j(kp1 kp1Var) {
        iw2.m4271v(kp1Var.f6890a.equals(this.f8636a), "Can only apply a mutation to a document with the same key", new Object[0]);
    }

    public np1(jb0 jb0Var, uy1 uy1Var) {
        this(jb0Var, uy1Var, new ArrayList());
    }
}
