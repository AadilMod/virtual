package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class do2 {

    /* JADX INFO: renamed from: b */
    public final o51 f3093b;

    /* JADX INFO: renamed from: c */
    public final HashMap f3094c;

    /* JADX INFO: renamed from: d */
    public final HashMap f3095d;

    /* JADX INFO: renamed from: e */
    public final HashSet f3096e;

    /* JADX INFO: renamed from: f */
    public final co2 f3097f;

    /* JADX INFO: renamed from: g */
    public final yr1 f3098g;

    /* JADX INFO: renamed from: h */
    public final s31 f3099h;

    /* JADX INFO: renamed from: i */
    public long f3100i = 1;

    /* JADX INFO: renamed from: a */
    public f41 f3092a = f41.f3777d;

    public do2(t30 t30Var, yr1 yr1Var, co2 co2Var) {
        o51 o51Var = new o51(2);
        o51Var.f8859b = C0363fv.f4219b;
        o51Var.f8860c = new ArrayList();
        o51Var.f8861d = -1L;
        this.f3093b = o51Var;
        this.f3094c = new HashMap();
        this.f3095d = new HashMap();
        this.f3096e = new HashSet();
        this.f3097f = co2Var;
        this.f3098g = yr1Var;
        this.f3099h = t30Var.m7413a("SyncTree");
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m2328a(do2 do2Var, ge0 ge0Var) {
        f41 f41Var = do2Var.f3092a;
        o51 o51Var = do2Var.f3093b;
        iw1 iw1Var = iw1.f5843d;
        o51Var.getClass();
        return do2Var.m2334e(ge0Var, f41Var, null, new sy2(6, iw1Var, o51Var));
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m2329b(do2 do2Var, t22 t22Var, ge0 ge0Var) {
        do2Var.getClass();
        iw1 iw1Var = t22Var.f12212a;
        qn2 qn2Var = (qn2) do2Var.f3092a.m2976q(iw1Var);
        mb1.m5310r("Missing sync point for query tag that we're tracking", qn2Var != null);
        o51 o51Var = do2Var.f3093b;
        o51Var.getClass();
        return qn2Var.m6821a(ge0Var, new sy2(6, iw1Var, o51Var), null);
    }

    /* JADX INFO: renamed from: h */
    public static void m2330h(f41 f41Var, ArrayList arrayList) {
        qn2 qn2Var = (qn2) f41Var.f3778a;
        if (qn2Var != null && qn2Var.m6827g()) {
            arrayList.add(qn2Var.m6824d());
            return;
        }
        if (qn2Var != null) {
            arrayList.addAll(qn2Var.m6825e());
        }
        Iterator it = f41Var.f3779b.iterator();
        while (it.hasNext()) {
            m2330h((f41) ((Map.Entry) it.next()).getValue(), arrayList);
        }
    }

    /* JADX INFO: renamed from: i */
    public static t22 m2331i(t22 t22Var) {
        return (!t22Var.f12213b.m6395d() || t22Var.m7412b()) ? t22Var : t22.m7411a(t22Var.f12212a);
    }

    /* JADX INFO: renamed from: c */
    public final List m2332c(gh0 gh0Var, boolean z) {
        return (List) this.f3098g.m8922a(new vn2(this, gh0Var, z));
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m2333d(ge0 ge0Var, f41 f41Var, rr1 rr1Var, sy2 sy2Var) {
        qn2 qn2Var = (qn2) f41Var.f3778a;
        if (rr1Var == null && qn2Var != null) {
            rr1Var = qn2Var.m6823c(iw1.f5843d);
        }
        rr1 rr1Var2 = rr1Var;
        ArrayList arrayList = new ArrayList();
        f41Var.f3779b.mo914v(new xn2(this, rr1Var2, sy2Var, ge0Var, arrayList));
        if (qn2Var != null) {
            arrayList.addAll(qn2Var.m6821a(ge0Var, sy2Var, rr1Var2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m2334e(ge0 ge0Var, f41 f41Var, rr1 rr1Var, sy2 sy2Var) {
        iw1 iw1Var = (iw1) ge0Var.f4456c;
        if (iw1Var.isEmpty()) {
            return m2333d(ge0Var, f41Var, rr1Var, sy2Var);
        }
        qn2 qn2Var = (qn2) f41Var.f3778a;
        if (rr1Var == null && qn2Var != null) {
            rr1Var = qn2Var.m6823c(iw1.f5843d);
        }
        ArrayList arrayList = new ArrayList();
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        ge0 ge0VarMo1026p = ge0Var.mo1026p(c1067yoM4226v);
        f41 f41Var2 = (f41) f41Var.f3779b.mo908d(c1067yoM4226v);
        if (f41Var2 != null && ge0VarMo1026p != null) {
            arrayList.addAll(m2334e(ge0VarMo1026p, f41Var2, rr1Var != null ? rr1Var.mo1768e(c1067yoM4226v) : null, new sy2(6, ((iw1) sy2Var.f12164b).m4221d(c1067yoM4226v), (o51) sy2Var.f12165c)));
        }
        if (qn2Var != null) {
            arrayList.addAll(qn2Var.m6821a(ge0Var, sy2Var, rr1Var));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List m2335f(iw1 iw1Var, rr1 rr1Var) {
        return (List) this.f3098g.m8922a(new ao2(this, iw1Var, rr1Var));
    }

    /* JADX INFO: renamed from: g */
    public final rr1 m2336g(iw1 iw1Var, ArrayList arrayList) {
        f41 f41VarM2977s = this.f3092a;
        iw1 iw1VarM4221d = iw1.f5843d;
        rr1 rr1VarM6823c = null;
        iw1 iw1VarM4228y = iw1Var;
        do {
            C1067yo c1067yoM4226v = iw1VarM4228y.m4226v();
            iw1VarM4228y = iw1VarM4228y.m4228y();
            iw1VarM4221d = iw1VarM4221d.m4221d(c1067yoM4226v);
            iw1 iw1VarM4219x = iw1.m4219x(iw1VarM4221d, iw1Var);
            f41VarM2977s = c1067yoM4226v != null ? f41VarM2977s.m2977s(c1067yoM4226v) : f41.f3777d;
            qn2 qn2Var = (qn2) f41VarM2977s.f3778a;
            if (qn2Var != null) {
                rr1VarM6823c = qn2Var.m6823c(iw1VarM4219x);
            }
            if (iw1VarM4228y.isEmpty()) {
                break;
            }
        } while (rr1VarM6823c == null);
        return this.f3093b.m5794p(iw1Var, rr1VarM6823c, arrayList, true);
    }

    /* JADX INFO: renamed from: j */
    public final List m2337j(t22 t22Var, gh0 gh0Var, u30 u30Var, boolean z) {
        return (List) this.f3098g.m8922a(new wn2(this, t22Var, gh0Var, u30Var, z));
    }

    /* JADX INFO: renamed from: k */
    public final qo2 m2338k(t22 t22Var) {
        return (qo2) this.f3095d.get(t22Var);
    }
}
