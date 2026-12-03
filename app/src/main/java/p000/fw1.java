package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fw1 extends np1 {

    /* JADX INFO: renamed from: d */
    public final zs1 f4241d;

    /* JADX INFO: renamed from: e */
    public final mk0 f4242e;

    public fw1(jb0 jb0Var, zs1 zs1Var, mk0 mk0Var, uy1 uy1Var) {
        this(jb0Var, zs1Var, mk0Var, uy1Var, new ArrayList());
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: a */
    public final mk0 mo2191a(kp1 kp1Var, mk0 mk0Var, fr2 fr2Var) {
        m5673j(kp1Var);
        if (!this.f8637b.m7852a(kp1Var)) {
            return mk0Var;
        }
        HashMap mapM5671h = m5671h(fr2Var, kp1Var);
        HashMap mapM3172k = m3172k();
        zs1 zs1Var = kp1Var.f6894e;
        zs1Var.m9257g(mapM3172k);
        zs1Var.m9257g(mapM5671h);
        kp1Var.m4848a(kp1Var.f6892c, kp1Var.f6894e);
        kp1Var.f6895f = 1;
        kp1Var.f6892c = gi2.f4541b;
        if (mk0Var == null) {
            return null;
        }
        HashSet hashSet = new HashSet(mk0Var.f7889a);
        hashSet.addAll(this.f4242e.f7889a);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f8638c.iterator();
        while (it.hasNext()) {
            arrayList.add(((rk0) it.next()).f11578a);
        }
        hashSet.addAll(arrayList);
        return new mk0(hashSet);
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: b */
    public final void mo2192b(kp1 kp1Var, pp1 pp1Var) {
        m5673j(kp1Var);
        if (!this.f8637b.m7852a(kp1Var)) {
            kp1Var.f6892c = pp1Var.f10433a;
            kp1Var.f6891b = 4;
            kp1Var.f6894e = new zs1();
            kp1Var.f6895f = 2;
            return;
        }
        HashMap mapM5672i = m5672i(kp1Var, pp1Var.f10434b);
        zs1 zs1Var = kp1Var.f6894e;
        zs1Var.m9257g(m3172k());
        zs1Var.m9257g(mapM5672i);
        kp1Var.m4848a(pp1Var.f10433a, kp1Var.f6894e);
        kp1Var.f6895f = 2;
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: d */
    public final mk0 mo2193d() {
        return this.f4242e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fw1.class == obj.getClass()) {
            fw1 fw1Var = (fw1) obj;
            if (m5668e(fw1Var) && this.f4241d.equals(fw1Var.f4241d) && this.f8638c.equals(fw1Var.f8638c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4241d.hashCode() + (m5669f() * 31);
    }

    /* JADX INFO: renamed from: k */
    public final HashMap m3172k() {
        HashMap map = new HashMap();
        for (nk0 nk0Var : this.f4242e.f7889a) {
            if (!nk0Var.isEmpty()) {
                map.put(nk0Var, this.f4241d.m9255e(nk0Var));
            }
        }
        return map;
    }

    public final String toString() {
        return "PatchMutation{" + m5670g() + ", mask=" + this.f4242e + ", value=" + this.f4241d + "}";
    }

    public fw1(jb0 jb0Var, zs1 zs1Var, mk0 mk0Var, uy1 uy1Var, List list) {
        super(jb0Var, uy1Var, list);
        this.f4241d = zs1Var;
        this.f4242e = mk0Var;
    }
}
