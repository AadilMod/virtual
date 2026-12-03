package p000;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: fv */
/* JADX INFO: loaded from: classes.dex */
public final class C0363fv implements Iterable {

    /* JADX INFO: renamed from: b */
    public static final C0363fv f4219b = new C0363fv(new f41(null));

    /* JADX INFO: renamed from: a */
    public final f41 f4220a;

    public C0363fv(f41 f41Var) {
        this.f4220a = f41Var;
    }

    /* JADX INFO: renamed from: s */
    public static rr1 m3158s(iw1 iw1Var, f41 f41Var, rr1 rr1Var) {
        C1067yo c1067yo;
        Object obj = f41Var.f3778a;
        if (obj != null) {
            return rr1Var.mo1778o(iw1Var, (rr1) obj);
        }
        Iterator it = f41Var.f3779b.iterator();
        rr1 rr1Var2 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            c1067yo = C1067yo.f15062d;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            f41 f41Var2 = (f41) entry.getValue();
            C1067yo c1067yo2 = (C1067yo) entry.getKey();
            if (c1067yo2.equals(c1067yo)) {
                mb1.m5310r("Priority writes must always be leaf nodes", f41Var2.f3778a != null);
                rr1Var2 = (rr1) f41Var2.f3778a;
            } else {
                rr1Var = m3158s(iw1Var.m4221d(c1067yo2), f41Var2, rr1Var);
            }
        }
        return (rr1Var.mo1771h(iw1Var).isEmpty() || rr1Var2 == null) ? rr1Var : rr1Var.mo1778o(iw1Var.m4221d(c1067yo), rr1Var2);
    }

    /* JADX INFO: renamed from: u */
    public static C0363fv m3159u(AbstractMap abstractMap) {
        f41 f41VarM2980v = f41.f3777d;
        for (Map.Entry entry : abstractMap.entrySet()) {
            f41VarM2980v = f41VarM2980v.m2980v((iw1) entry.getKey(), new f41((rr1) entry.getValue()));
        }
        return new C0363fv(f41VarM2980v);
    }

    /* JADX INFO: renamed from: a */
    public final C0363fv m3160a(iw1 iw1Var, rr1 rr1Var) {
        if (iw1Var.isEmpty()) {
            return new C0363fv(new f41(rr1Var));
        }
        vh1 vh1Var = wy1.f14151j;
        f41 f41Var = this.f4220a;
        iw1 iw1VarM2974a = f41Var.m2974a(iw1Var, vh1Var);
        if (iw1VarM2974a == null) {
            return new C0363fv(f41Var.m2980v(iw1Var, new f41(rr1Var)));
        }
        iw1 iw1VarM4219x = iw1.m4219x(iw1VarM2974a, iw1Var);
        rr1 rr1Var2 = (rr1) f41Var.m2976q(iw1VarM2974a);
        C1067yo c1067yoM4225u = iw1VarM4219x.m4225u();
        return (c1067yoM4225u != null && c1067yoM4225u.equals(C1067yo.f15062d) && rr1Var2.mo1771h(iw1VarM4219x.m4227w()).isEmpty()) ? this : new C0363fv(f41Var.m2979u(iw1VarM2974a, rr1Var2.mo1778o(iw1VarM4219x, rr1Var)));
    }

    /* JADX INFO: renamed from: d */
    public final C0363fv m3161d(iw1 iw1Var, C0363fv c0363fv) {
        f41 f41Var = c0363fv.f4220a;
        C0777qv c0777qv = new C0777qv(iw1Var, 13);
        f41Var.getClass();
        return (C0363fv) f41Var.m2975d(iw1.f5843d, c0777qv, this);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C0363fv.class) {
            return false;
        }
        return ((C0363fv) obj).m3165w().equals(m3165w());
    }

    public final int hashCode() {
        return m3165w().hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4220a.iterator();
    }

    /* JADX INFO: renamed from: q */
    public final rr1 m3162q(rr1 rr1Var) {
        return m3158s(iw1.f5843d, this.f4220a, rr1Var);
    }

    /* JADX INFO: renamed from: t */
    public final C0363fv m3163t(iw1 iw1Var) {
        if (iw1Var.isEmpty()) {
            return this;
        }
        rr1 rr1VarM3164v = m3164v(iw1Var);
        return rr1VarM3164v != null ? new C0363fv(new f41(rr1VarM3164v)) : new C0363fv(this.f4220a.m2981w(iw1Var));
    }

    public final String toString() {
        return "CompoundWrite{" + m3165w().toString() + "}";
    }

    /* JADX INFO: renamed from: v */
    public final rr1 m3164v(iw1 iw1Var) {
        vh1 vh1Var = wy1.f14151j;
        f41 f41Var = this.f4220a;
        iw1 iw1VarM2974a = f41Var.m2974a(iw1Var, vh1Var);
        if (iw1VarM2974a != null) {
            return ((rr1) f41Var.m2976q(iw1VarM2974a)).mo1771h(iw1.m4219x(iw1VarM2974a, iw1Var));
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final HashMap m3165w() {
        HashMap map = new HashMap();
        r20 r20Var = new r20(map);
        f41 f41Var = this.f4220a;
        f41Var.getClass();
        f41Var.m2975d(iw1.f5843d, r20Var, null);
        return map;
    }
}
