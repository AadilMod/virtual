package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class fx1 {

    /* JADX INFO: renamed from: G */
    public static long f4251G;

    /* JADX INFO: renamed from: A */
    public String f4252A;

    /* JADX INFO: renamed from: F */
    public long f4257F;

    /* JADX INFO: renamed from: a */
    public final l72 f4258a;

    /* JADX INFO: renamed from: b */
    public final C1027xl f4259b;

    /* JADX INFO: renamed from: c */
    public String f4260c;

    /* JADX INFO: renamed from: f */
    public long f4263f;

    /* JADX INFO: renamed from: g */
    public C0851sv f4264g;

    /* JADX INFO: renamed from: l */
    public final HashMap f4269l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f4270m;

    /* JADX INFO: renamed from: n */
    public final HashMap f4271n;

    /* JADX INFO: renamed from: o */
    public final ConcurrentHashMap f4272o;

    /* JADX INFO: renamed from: p */
    public final HashMap f4273p;

    /* JADX INFO: renamed from: q */
    public String f4274q;

    /* JADX INFO: renamed from: r */
    public boolean f4275r;

    /* JADX INFO: renamed from: s */
    public String f4276s;

    /* JADX INFO: renamed from: t */
    public boolean f4277t;

    /* JADX INFO: renamed from: u */
    public final ur2 f4278u;

    /* JADX INFO: renamed from: v */
    public final C0058b5 f4279v;

    /* JADX INFO: renamed from: w */
    public final C0058b5 f4280w;

    /* JADX INFO: renamed from: x */
    public final ScheduledExecutorService f4281x;

    /* JADX INFO: renamed from: y */
    public final s31 f4282y;

    /* JADX INFO: renamed from: z */
    public final ba2 f4283z;

    /* JADX INFO: renamed from: d */
    public final HashSet f4261d = new HashSet();

    /* JADX INFO: renamed from: e */
    public boolean f4262e = true;

    /* JADX INFO: renamed from: h */
    public ax1 f4265h = ax1.f1031a;

    /* JADX INFO: renamed from: i */
    public long f4266i = 0;

    /* JADX INFO: renamed from: j */
    public long f4267j = 0;

    /* JADX INFO: renamed from: k */
    public long f4268k = 0;

    /* JADX INFO: renamed from: B */
    public long f4253B = 0;

    /* JADX INFO: renamed from: C */
    public int f4254C = 0;

    /* JADX INFO: renamed from: D */
    public int f4255D = 0;

    /* JADX INFO: renamed from: E */
    public ScheduledFuture f4256E = null;

    public fx1(ur2 ur2Var, C1027xl c1027xl, l72 l72Var) {
        this.f4258a = l72Var;
        this.f4278u = ur2Var;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ur2Var.f12958a;
        this.f4281x = scheduledExecutorService;
        this.f4279v = (C0058b5) ur2Var.f12959b;
        this.f4280w = (C0058b5) ur2Var.f12960c;
        this.f4259b = c1027xl;
        this.f4273p = new HashMap();
        this.f4269l = new HashMap();
        this.f4271n = new HashMap();
        this.f4272o = new ConcurrentHashMap();
        this.f4270m = new ArrayList();
        ug1 ug1Var = (ug1) ur2Var.f12961d;
        int i = 7;
        this.f4283z = new ba2(scheduledExecutorService, new s31(ug1Var, "ConnectionRetryHelper", null, i));
        long j = f4251G;
        f4251G = 1 + j;
        this.f4282y = new s31(ug1Var, "PersistentConnection", ky2.m4902c("pc_", j), i);
        this.f4252A = null;
        m3176b();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3175a() {
        ax1 ax1Var = this.f4265h;
        return ax1Var == ax1.f1034d || ax1Var == ax1.f1035e;
    }

    /* JADX INFO: renamed from: b */
    public final void m3176b() {
        if (!m3178d()) {
            if (this.f4261d.contains("connection_idle")) {
                xx0.m8679h(!m3178d(), "", new Object[0]);
                m3182h("connection_idle");
                return;
            }
            return;
        }
        ScheduledFuture scheduledFuture = this.f4256E;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f4256E = this.f4281x.schedule(new RunnableC0479j1(this, 22), 60000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: c */
    public final void m3177c(String str) {
        s31 s31Var = this.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Connection interrupted for: ".concat(str), null, new Object[0]);
        }
        this.f4261d.add(str);
        C0851sv c0851sv = this.f4264g;
        ba2 ba2Var = this.f4283z;
        if (c0851sv != null) {
            c0851sv.m7361a(2);
            this.f4264g = null;
        } else {
            ScheduledFuture scheduledFuture = ba2Var.f1224h;
            s31 s31Var2 = ba2Var.f1218b;
            if (scheduledFuture != null) {
                s31Var2.m7205p("Cancelling existing retry attempt", null, new Object[0]);
                ba2Var.f1224h.cancel(false);
                ba2Var.f1224h = null;
            } else {
                s31Var2.m7205p("No existing retry attempt to cancel", null, new Object[0]);
            }
            ba2Var.f1225i = 0L;
            this.f4265h = ax1.f1031a;
        }
        ba2Var.f1226j = true;
        ba2Var.f1225i = 0L;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3178d() {
        return this.f4273p.isEmpty() && this.f4272o.isEmpty() && this.f4269l.isEmpty() && this.f4271n.isEmpty();
    }

    /* JADX INFO: renamed from: e */
    public final void m3179e(String str, ArrayList arrayList, Object obj, String str2, d82 d82Var) {
        HashMap map = new HashMap();
        map.put("p", xx0.m8684n(arrayList));
        map.put("d", obj);
        if (str2 != null) {
            map.put("h", str2);
        }
        long j = this.f4266i;
        this.f4266i = 1 + j;
        Long lValueOf = Long.valueOf(j);
        dx1 dx1Var = new dx1();
        dx1Var.f3219a = str;
        dx1Var.f3220b = map;
        dx1Var.f3221c = d82Var;
        this.f4271n.put(lValueOf, dx1Var);
        if (this.f4265h == ax1.f1035e) {
            m3187m(j);
        }
        this.f4257F = System.currentTimeMillis();
        m3176b();
    }

    /* JADX INFO: renamed from: f */
    public final cx1 m3180f(ex1 ex1Var) {
        s31 s31Var = this.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p("removing query " + ex1Var, null, new Object[0]);
        }
        HashMap map = this.f4273p;
        if (map.containsKey(ex1Var)) {
            cx1 cx1Var = (cx1) map.get(ex1Var);
            map.remove(ex1Var);
            m3176b();
            return cx1Var;
        }
        if (s31Var.m7184K()) {
            s31Var.m7205p("Trying to remove listener for QuerySpec " + ex1Var + " but no listener exists.", null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m3181g() {
        ax1 ax1Var = this.f4265h;
        int i = 0;
        xx0.m8679h(ax1Var == ax1.f1035e, "Should be connected if we're restoring state, but we are: %s", ax1Var);
        s31 s31Var = this.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Restoring outstanding listens", null, new Object[0]);
        }
        for (cx1 cx1Var : this.f4273p.values()) {
            if (s31Var.m7184K()) {
                s31Var.m7205p("Restoring listen " + cx1Var.f2746b, null, new Object[0]);
            }
            m3186l(cx1Var);
        }
        if (s31Var.m7184K()) {
            s31Var.m7205p("Restoring writes.", null, new Object[0]);
        }
        ArrayList arrayList = new ArrayList(this.f4271n.keySet());
        Collections.sort(arrayList);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            m3187m(((Long) obj).longValue());
        }
        ArrayList arrayList2 = this.f4270m;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
        arrayList2.clear();
        if (s31Var.m7184K()) {
            s31Var.m7205p("Restoring reads.", null, new Object[0]);
        }
        ArrayList arrayList3 = new ArrayList(this.f4272o.keySet());
        Collections.sort(arrayList3);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            m3185k((Long) obj2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3182h(String str) {
        s31 s31Var = this.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Connection no longer interrupted for: ".concat(str), null, new Object[0]);
        }
        HashSet hashSet = this.f4261d;
        hashSet.remove(str);
        if (hashSet.size() == 0 && this.f4265h == ax1.f1031a) {
            m3189o();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3183i(final boolean z) {
        if (this.f4276s == null) {
            m3181g();
            return;
        }
        xx0.m8679h(m3175a(), "Must be connected to send auth, but was: %s", this.f4265h);
        s31 s31Var = this.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Sending app check.", null, new Object[0]);
        }
        zw1 zw1Var = new zw1() { // from class: tw1
            @Override // p000.zw1
            /* JADX INFO: renamed from: a */
            public final void mo7097a(Map map) {
                String str = (String) map.get("s");
                boolean zEquals = str.equals("ok");
                fx1 fx1Var = this.f12556a;
                if (zEquals) {
                    fx1Var.f4255D = 0;
                } else {
                    fx1Var.f4276s = null;
                    fx1Var.f4277t = true;
                    fx1Var.f4282y.m7205p(li2.m5069j("App check failed: ", str, " (", (String) map.get("d"), ")"), null, new Object[0]);
                }
                if (z) {
                    fx1Var.m3181g();
                }
            }
        };
        HashMap map = new HashMap();
        xx0.m8679h(this.f4276s != null, "App check token must be set!", new Object[0]);
        map.put("token", this.f4276s);
        m3188n("appcheck", true, map, zw1Var);
    }

    /* JADX INFO: renamed from: j */
    public final void m3184j(boolean z) {
        xx0.m8679h(m3175a(), "Must be connected to send auth, but was: %s", this.f4265h);
        s31 s31Var = this.f4282y;
        te0 te0Var = null;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Sending auth.", null, new Object[0]);
        }
        zw1 uw1Var = new uw1(this, z);
        HashMap map = new HashMap();
        String str = this.f4274q;
        if (str.startsWith("gauth|")) {
            try {
                HashMap mapM1256u = by0.m1256u(str.substring(6));
                te0Var = new te0(8, (String) mapM1256u.get("token"), (Map) mapM1256u.get("auth"));
            } catch (IOException e) {
                C0933v1.m7863j("Failed to parse gauth token", e);
                return;
            }
        }
        if (te0Var == null) {
            map.put("cred", this.f4274q);
            m3188n("auth", true, map, uw1Var);
            return;
        }
        map.put("cred", (String) te0Var.f12359b);
        Map map2 = (Map) te0Var.f12360c;
        if (map2 != null) {
            map.put("authvar", map2);
        }
        m3188n("gauth", true, map, uw1Var);
    }

    /* JADX INFO: renamed from: k */
    public final void m3185k(Long l) {
        xx0.m8679h(this.f4265h == ax1.f1035e, "sendGet called when we can't send gets", new Object[0]);
        bx1 bx1Var = (bx1) this.f4272o.get(l);
        if (bx1Var.f1479c) {
            s31 s31Var = this.f4282y;
            if (s31Var.m7184K()) {
                s31Var.m7205p("get" + l + " cancelled, ignoring.", null, new Object[0]);
                return;
            }
        } else {
            bx1Var.f1479c = true;
        }
        m3188n("g", false, bx1Var.f1477a, new ww1(this, l, bx1Var));
    }

    /* JADX INFO: renamed from: l */
    public final void m3186l(cx1 cx1Var) {
        C0097c8 c0097c8;
        HashMap map = new HashMap();
        map.put("p", xx0.m8684n(cx1Var.f2746b.f3690a));
        Long l = cx1Var.f2748d;
        if (l != null) {
            map.put("q", cx1Var.f2746b.f3691b);
            map.put("t", l);
        }
        py2 py2Var = (py2) cx1Var.f2747c.f11801b;
        map.put("h", ((C0316el) py2Var.f10591c.f3683c).f3541a.f5391a.mo1781r());
        if (v41.m7890j(((C0316el) py2Var.f10591c.f3683c).f3541a.f5391a) > 1024) {
            rr1 rr1Var = ((C0316el) py2Var.f10591c.f3683c).f3541a.f5391a;
            C0326ev c0326ev = new C0326ev();
            c0326ev.f3677a = Math.max(512L, (long) Math.sqrt(v41.m7890j(rr1Var) * 100));
            if (rr1Var.isEmpty()) {
                c0097c8 = new C0097c8(Collections.EMPTY_LIST, Collections.singletonList(""));
            } else {
                C0289dv c0289dv = new C0289dv(c0326ev);
                C0097c8.m1322v(rr1Var, c0289dv);
                mb1.m5310r("Can't finish hashing in the middle processing a child", c0289dv.f3189d == 0);
                if (c0289dv.f3186a != null) {
                    c0289dv.m2397b();
                }
                ArrayList arrayList = c0289dv.f3192g;
                arrayList.add("");
                c0097c8 = new C0097c8(c0289dv.f3191f, arrayList);
            }
            List listUnmodifiableList = Collections.unmodifiableList((List) c0097c8.f1599b);
            ArrayList arrayList2 = new ArrayList(listUnmodifiableList.size());
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((iw1) it.next()).m4220a());
            }
            List listUnmodifiableList2 = Collections.unmodifiableList((List) c0097c8.f1600c);
            if (arrayList2.size() != listUnmodifiableList2.size() - 1) {
                pt1.m6581o("Number of posts need to be n-1 for n hashes in CompoundHash");
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = Collections.unmodifiableList(arrayList2).iterator();
            while (it2.hasNext()) {
                arrayList3.add(xx0.m8684n((List) it2.next()));
            }
            HashMap map2 = new HashMap();
            map2.put("hs", Collections.unmodifiableList(listUnmodifiableList2));
            map2.put("ps", arrayList3);
            map.put("ch", map2);
        }
        m3188n("q", false, map, new xw1(this, cx1Var));
    }

    /* JADX INFO: renamed from: m */
    public final void m3187m(long j) {
        xx0.m8679h(this.f4265h == ax1.f1035e, "sendPut called when we can't send writes (we're disconnected or writes are paused).", new Object[0]);
        dx1 dx1Var = (dx1) this.f4271n.get(Long.valueOf(j));
        d82 d82Var = dx1Var.f3221c;
        String str = dx1Var.f3219a;
        dx1Var.f3222d = true;
        m3188n(str, false, dx1Var.f3220b, new vw1(this, str, j, dx1Var, d82Var));
    }

    /* JADX INFO: renamed from: n */
    public final void m3188n(String str, boolean z, Map map, zw1 zw1Var) {
        String[] strArr;
        long j = this.f4268k;
        this.f4268k = 1 + j;
        HashMap map2 = new HashMap();
        map2.put("r", Long.valueOf(j));
        map2.put("a", str);
        map2.put("b", map);
        C0851sv c0851sv = this.f4264g;
        c0851sv.getClass();
        HashMap map3 = new HashMap();
        map3.put("t", "d");
        map3.put("d", map2);
        s31 s31Var = (s31) c0851sv.f12123e;
        if (c0851sv.f12119a != 2) {
            s31Var.m7205p("Tried to send on an unconnected connection", null, new Object[0]);
        } else {
            if (z) {
                s31Var.m7205p("Sending data (contents hidden)", null, new Object[0]);
            } else {
                s31Var.m7205p("Sending data: %s", null, map3);
            }
            p13 p13Var = (p13) c0851sv.f12121c;
            p13Var.m6385e();
            try {
                String strM1257x = by0.m1257x(map3);
                if (strM1257x.length() <= 16384) {
                    strArr = new String[]{strM1257x};
                } else {
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (i < strM1257x.length()) {
                        int i2 = i + 16384;
                        arrayList.add(strM1257x.substring(i, Math.min(i2, strM1257x.length())));
                        i = i2;
                    }
                    strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                }
                if (strArr.length > 1) {
                    p13Var.f10074a.m7391q("" + strArr.length);
                }
                for (String str2 : strArr) {
                    p13Var.f10074a.m7391q(str2);
                }
            } catch (IOException e) {
                p13Var.f10083j.m7208s("Failed to serialize message: " + map3.toString(), e);
                p13Var.m6386f();
            }
        }
        this.f4269l.put(Long.valueOf(j), zw1Var);
    }

    /* JADX INFO: renamed from: o */
    public final void m3189o() {
        if (this.f4261d.size() == 0) {
            ax1 ax1Var = this.f4265h;
            xx0.m8679h(ax1Var == ax1.f1031a, "Not in disconnected state: %s", ax1Var);
            boolean z = this.f4275r;
            boolean z2 = this.f4277t;
            this.f4282y.m7205p("Scheduling connection attempt", null, new Object[0]);
            this.f4275r = false;
            this.f4277t = false;
            qw1 qw1Var = new qw1(this, z, z2);
            ba2 ba2Var = this.f4283z;
            s31 s31Var = ba2Var.f1218b;
            io1 io1Var = new io1(10, ba2Var, qw1Var);
            if (ba2Var.f1224h != null) {
                s31Var.m7205p("Cancelling previous scheduled retry", null, new Object[0]);
                ba2Var.f1224h.cancel(false);
                ba2Var.f1224h = null;
            }
            long jNextDouble = 0;
            if (!ba2Var.f1226j) {
                long j = ba2Var.f1225i;
                if (j == 0) {
                    ba2Var.f1225i = ba2Var.f1219c;
                } else {
                    ba2Var.f1225i = Math.min((long) (j * ba2Var.f1222f), ba2Var.f1220d);
                }
                double d = ba2Var.f1221e;
                double d2 = ba2Var.f1225i;
                jNextDouble = (long) ((ba2Var.f1223g.nextDouble() * d * d2) + ((1.0d - d) * d2));
            }
            ba2Var.f1226j = false;
            s31Var.m7205p("Scheduling retry in %dms", null, Long.valueOf(jNextDouble));
            ba2Var.f1224h = ba2Var.f1217a.schedule(io1Var, jNextDouble, TimeUnit.MILLISECONDS);
        }
    }
}
