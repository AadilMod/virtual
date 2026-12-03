package p000;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l72 {

    /* JADX INFO: renamed from: a */
    public final m72 f7097a;

    /* JADX INFO: renamed from: b */
    public final C0326ev f7098b;

    /* JADX INFO: renamed from: c */
    public fx1 f7099c;

    /* JADX INFO: renamed from: d */
    public s82 f7100d;

    /* JADX INFO: renamed from: e */
    public vh1 f7101e;

    /* JADX INFO: renamed from: f */
    public s31 f7102f;

    /* JADX INFO: renamed from: g */
    public final te0 f7103g;

    /* JADX INFO: renamed from: h */
    public final t30 f7104h;

    /* JADX INFO: renamed from: i */
    public final s31 f7105i;

    /* JADX INFO: renamed from: j */
    public final s31 f7106j;

    /* JADX INFO: renamed from: k */
    public final s31 f7107k;

    /* JADX INFO: renamed from: l */
    public long f7108l;

    /* JADX INFO: renamed from: m */
    public do2 f7109m;

    /* JADX INFO: renamed from: n */
    public do2 f7110n;

    public l72(t30 t30Var, m72 m72Var) {
        new ae0(16);
        C0326ev c0326ev = new C0326ev();
        c0326ev.f3677a = 0L;
        this.f7098b = c0326ev;
        this.f7108l = 1L;
        this.f7097a = m72Var;
        this.f7104h = t30Var;
        this.f7105i = t30Var.m7413a("RepoOperation");
        this.f7106j = t30Var.m7413a("Transaction");
        this.f7107k = t30Var.m7413a("DataOperation");
        this.f7103g = new te0(t30Var);
        m4996l(new j72(this, 0));
    }

    /* JADX INFO: renamed from: c */
    public static void m4985c(l72 l72Var, String str, iw1 iw1Var, u30 u30Var) {
        int i;
        l72Var.getClass();
        if (u30Var == null || (i = u30Var.f12627a) == -1 || i == -25) {
            return;
        }
        l72Var.f7105i.m7197a0(str + " at " + iw1Var.toString() + " failed: " + u30Var.toString());
    }

    /* JADX INFO: renamed from: d */
    public static void m4986d(l72 l72Var, long j, iw1 iw1Var, u30 u30Var) {
        l72Var.getClass();
        if (u30Var == null || u30Var.f12627a != -25) {
            boolean z = u30Var == null;
            do2 do2Var = l72Var.f7110n;
            List list = (List) do2Var.f3098g.m8922a(new zn2(do2Var, j, !z, l72Var.f7098b));
            if (list.size() > 0) {
                l72Var.m4995k(iw1Var);
            }
            l72Var.m4993i(list);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4987e(ArrayList arrayList, s31 s31Var) {
        ((ft2) s31Var.f11803d).getClass();
        for (Object obj : ((ft2) s31Var.f11803d).f4211a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            m4987e(arrayList, new s31((C1067yo) entry.getKey(), s31Var, (ft2) entry.getValue(), 23));
        }
    }

    /* JADX INFO: renamed from: a */
    public final iw1 m4988a(iw1 iw1Var) {
        iw1 iw1VarM7179E = m4991g(iw1Var).m7179E();
        if (this.f7106j.m7184K()) {
            this.f7105i.m7205p("Aborting transactions for path: " + iw1Var + ". Affected: " + iw1VarM7179E, null, new Object[0]);
        }
        s31 s31VarM7195W = this.f7102f.m7195W(iw1Var);
        for (s31 s31Var = (s31) s31VarM7195W.f11802c; s31Var != null; s31Var = (s31) s31Var.f11802c) {
            m4989b(s31Var);
        }
        m4989b(s31VarM7195W);
        k72 k72Var = new k72(this);
        for (Object obj : ((ft2) s31VarM7195W.f11803d).f4211a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            new s31((C1067yo) entry.getKey(), s31VarM7195W, (ft2) entry.getValue(), 23).m7210u(k72Var, true);
        }
        return iw1VarM7179E;
    }

    /* JADX INFO: renamed from: b */
    public final void m4989b(s31 s31Var) {
        ((ft2) s31Var.f11803d).getClass();
        new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    public final void m4990f(mw2 mw2Var, u30 u30Var, iw1 iw1Var) {
        if (mw2Var != null) {
            C1067yo c1067yoM4225u = iw1Var.m4225u();
            ((Handler) this.f7104h.f12218b.f13766a).post(new io1(mw2Var, u30Var, (c1067yoM4225u == null || !c1067yoM4225u.equals(C1067yo.f15062d)) ? new y30(this, iw1Var) : new y30(this, iw1Var.m4227w())));
        }
    }

    /* JADX INFO: renamed from: g */
    public final s31 m4991g(iw1 iw1Var) {
        s31 s31VarM7195W = this.f7102f;
        while (!iw1Var.isEmpty()) {
            ((ft2) s31VarM7195W.f11803d).getClass();
            s31VarM7195W = s31VarM7195W.m7195W(new iw1(iw1Var.m4226v()));
            iw1Var = iw1Var.m4228y();
        }
        return s31VarM7195W;
    }

    /* JADX INFO: renamed from: h */
    public final void m4992h(t22 t22Var, boolean z) {
        iw1 iw1Var = t22Var.f12212a;
        mb1.m5311s(iw1Var.isEmpty() || !iw1Var.m4226v().equals(AbstractC0364fw.f4235a));
        do2 do2Var = this.f7110n;
        HashSet hashSet = do2Var.f3096e;
        if (z && !hashSet.contains(t22Var)) {
            do2Var.m2332c(new bo2(t22Var), true);
            hashSet.add(t22Var);
        } else {
            if (z || !hashSet.contains(t22Var)) {
                return;
            }
            bo2 bo2Var = new bo2(t22Var);
            do2Var.m2337j(bo2Var.f1366d, bo2Var, null, true);
            hashSet.remove(t22Var);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4993i(List list) {
        if (list.isEmpty()) {
            return;
        }
        te0 te0Var = this.f7103g;
        s31 s31Var = (s31) te0Var.f12360c;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Raising " + list.size() + " event(s)", null, new Object[0]);
        }
        ArrayList arrayList = new ArrayList(list);
        ((Handler) ((w73) te0Var.f12359b).f13766a).post(new RunnableC0592m3(21, te0Var, arrayList));
    }

    /* JADX INFO: renamed from: j */
    public final void m4994j(s31 s31Var) {
        ((ft2) s31Var.f11803d).getClass();
        for (Object obj : ((ft2) s31Var.f11803d).f4211a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            m4994j(new s31((C1067yo) entry.getKey(), s31Var, (ft2) entry.getValue(), 23));
        }
    }

    /* JADX INFO: renamed from: k */
    public final iw1 m4995k(iw1 iw1Var) {
        s31 s31VarM4991g = m4991g(iw1Var);
        iw1 iw1VarM7179E = s31VarM4991g.m7179E();
        ArrayList arrayList = new ArrayList();
        m4987e(arrayList, s31VarM4991g);
        Collections.sort(arrayList);
        if (arrayList.isEmpty()) {
            return iw1VarM7179E;
        }
        ArrayList arrayList2 = new ArrayList();
        new ArrayList();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            throw hl0.m3739d(it2);
        }
        m4994j(this.f7102f);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((Handler) this.f7104h.f12218b.f13766a).post((Runnable) arrayList2.get(i));
        }
        s31 s31Var = this.f7102f;
        m4994j(s31Var);
        m4997m(s31Var);
        return iw1VarM7179E;
    }

    /* JADX INFO: renamed from: l */
    public final void m4996l(Runnable runnable) {
        ((C0831sb) this.f7104h.f12221e.f8859b).execute(runnable);
    }

    /* JADX INFO: renamed from: m */
    public final void m4997m(s31 s31Var) {
        ft2 ft2Var = (ft2) s31Var.f11803d;
        ft2Var.getClass();
        if (ft2Var.f4211a.isEmpty()) {
            return;
        }
        for (Object obj : ((ft2) s31Var.f11803d).f4211a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            m4997m(new s31((C1067yo) entry.getKey(), s31Var, (ft2) entry.getValue(), 23));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4998n(C1067yo c1067yo, Object obj) {
        if (c1067yo.equals(AbstractC0364fw.f4236b)) {
            this.f7098b.f3677a = ((Long) obj).longValue();
        }
        iw1 iw1Var = new iw1(AbstractC0364fw.f4235a, c1067yo);
        try {
            rr1 rr1VarM4667a = k61.m4667a(obj, jf0.f6169e);
            s82 s82Var = this.f7100d;
            s82Var.f11874a = ((rr1) s82Var.f11874a).mo1778o(iw1Var, rr1VarM4667a);
            m4993i(this.f7109m.m2335f(iw1Var, rr1VarM4667a));
        } catch (v30 e) {
            this.f7105i.m7208s("Failed to parse info update", e);
        }
    }

    public final String toString() {
        return this.f7097a.toString();
    }
}
