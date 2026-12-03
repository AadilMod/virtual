package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sv */
/* JADX INFO: loaded from: classes.dex */
public final class C0851sv {

    /* JADX INFO: renamed from: f */
    public static long f12118f;

    /* JADX INFO: renamed from: a */
    public int f12119a;

    /* JADX INFO: renamed from: b */
    public final Object f12120b;

    /* JADX INFO: renamed from: c */
    public Object f12121c;

    /* JADX INFO: renamed from: d */
    public final Object f12122d;

    /* JADX INFO: renamed from: e */
    public final Object f12123e;

    public C0851sv(ur2 ur2Var, C1027xl c1027xl, String str, fx1 fx1Var, String str2, String str3) {
        long j = f12118f;
        f12118f = 1 + j;
        this.f12120b = c1027xl;
        this.f12122d = fx1Var;
        this.f12123e = new s31((ug1) ur2Var.f12961d, "Connection", ky2.m4902c("conn_", j), 7);
        this.f12119a = 1;
        this.f12121c = new p13(ur2Var, c1027xl, str, str3, this, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m7361a(int i) {
        String str;
        s31 s31Var = (s31) this.f12123e;
        if (this.f12119a != 3) {
            boolean z = false;
            if (s31Var.m7184K()) {
                s31Var.m7205p("closing realtime connection", null, new Object[0]);
            }
            this.f12119a = 3;
            p13 p13Var = (p13) this.f12121c;
            if (p13Var != null) {
                p13Var.m6383c();
                this.f12121c = null;
            }
            fx1 fx1Var = (fx1) this.f12122d;
            s31 s31Var2 = fx1Var.f4282y;
            if (s31Var2.m7184K()) {
                if (i == 1) {
                    str = "SERVER_RESET";
                } else {
                    if (i != 2) {
                        throw null;
                    }
                    str = "OTHER";
                }
                s31Var2.m7205p("Got on disconnect due to ".concat(str), null, new Object[0]);
            }
            fx1Var.f4265h = ax1.f1031a;
            fx1Var.f4264g = null;
            fx1Var.f4269l.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = fx1Var.f4271n.entrySet().iterator();
            while (it.hasNext()) {
                dx1 dx1Var = (dx1) ((Map.Entry) it.next()).getValue();
                if (dx1Var.f3220b.containsKey("h") && dx1Var.f3222d) {
                    arrayList.add(dx1Var);
                    it.remove();
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((dx1) obj).f3221c.mo2197a("disconnected", null);
            }
            if (fx1Var.f4261d.size() == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = fx1Var.f4263f;
                long j2 = jCurrentTimeMillis - j;
                if (j > 0 && j2 > 30000) {
                    z = true;
                }
                if (i == 1 || z) {
                    ba2 ba2Var = fx1Var.f4283z;
                    ba2Var.f1226j = true;
                    ba2Var.f1225i = 0L;
                }
                fx1Var.m3189o();
            }
            fx1Var.f4263f = 0L;
            l72 l72Var = fx1Var.f4258a;
            l72Var.getClass();
            l72Var.m4998n(AbstractC0364fw.f4238d, Boolean.FALSE);
            dy0.m2457h(l72Var.f7098b);
            ArrayList arrayList2 = new ArrayList();
            vh1 vh1Var = l72Var.f7101e;
            iw1 iw1Var = iw1.f5843d;
            vh1Var.getClass();
            l72Var.f7101e = new vh1(10);
            l72Var.m4993i(arrayList2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0049  */
    /* JADX INFO: renamed from: b */
    public void m7362b(String str) {
        s31 s31Var = (s31) this.f12123e;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Connection shutdown command received. Shutting down...", null, new Object[0]);
        }
        fx1 fx1Var = (fx1) this.f12122d;
        s31 s31Var2 = fx1Var.f4282y;
        if (str.equals("Invalid appcheck token")) {
            int i = fx1Var.f4255D;
            if (i < 3) {
                fx1Var.f4255D = i + 1;
                s31Var2.m7197a0("Detected invalid AppCheck token. Reconnecting (" + (3 - ((long) fx1Var.f4255D)) + " attempts remaining)");
            } else {
                s31Var2.m7197a0("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: ".concat(str));
                fx1Var.m3177c("server_kill");
            }
        } else {
            s31Var2.m7197a0("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: ".concat(str));
            fx1Var.m3177c("server_kill");
        }
        m7361a(2);
    }

    /* JADX INFO: renamed from: c */
    public void m7363c(Map map) {
        s31 s31Var = (s31) this.f12123e;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Got control message: " + map.toString(), null, new Object[0]);
        }
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (s31Var.m7184K()) {
                    s31Var.m7205p("Got invalid control message: " + map.toString(), null, new Object[0]);
                }
                m7361a(2);
                return;
            }
            if (str.equals("s")) {
                m7362b((String) map.get("d"));
                return;
            }
            if (str.equals("r")) {
                m7367g((String) map.get("d"));
            } else if (str.equals("h")) {
                m7365e((Map) map.get("d"));
            } else if (s31Var.m7184K()) {
                s31Var.m7205p("Ignoring unknown control message: ".concat(str), null, new Object[0]);
            }
        } catch (ClassCastException e) {
            if (s31Var.m7184K()) {
                s31Var.m7205p("Failed to parse control message: " + e.toString(), null, new Object[0]);
            }
            m7361a(2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public void m7364d(Map map) {
        List listM2335f;
        py2 py2VarM6824d;
        List listM2335f2;
        s31 s31Var = (s31) this.f12123e;
        int i = 0;
        if (s31Var.m7184K()) {
            s31Var.m7205p("received data message: " + map.toString(), null, new Object[0]);
        }
        fx1 fx1Var = (fx1) this.f12122d;
        s31 s31Var2 = fx1Var.f4282y;
        if (map.containsKey("r")) {
            zw1 zw1Var = (zw1) fx1Var.f4269l.remove(Long.valueOf(((Integer) map.get("r")).intValue()));
            if (zw1Var != null) {
                zw1Var.mo7097a((Map) map.get("b"));
                return;
            }
            return;
        }
        if (map.containsKey("error")) {
            return;
        }
        if (!map.containsKey("a")) {
            if (s31Var2.m7184K()) {
                s31Var2.m7205p("Ignoring unknown message: " + map, null, new Object[0]);
                return;
            }
            return;
        }
        String str = (String) map.get("a");
        Map map2 = (Map) map.get("b");
        l72 l72Var = fx1Var.f4258a;
        if (s31Var2.m7184K()) {
            s31Var2.m7205p("handleServerMessage: " + str + " " + map2, null, new Object[0]);
        }
        if (str.equals("d") || str.equals("m")) {
            boolean zEquals = str.equals("m");
            String str2 = (String) map2.get("p");
            Object obj = map2.get("d");
            Object obj2 = map2.get("t");
            Long lValueOf = obj2 instanceof Integer ? Long.valueOf(((Integer) obj2).intValue()) : obj2 instanceof Long ? (Long) obj2 : null;
            if (zEquals && (obj instanceof Map) && ((Map) obj).size() == 0) {
                if (s31Var2.m7184K()) {
                    s31Var2.m7205p(li2.m5067h("ignoring empty merge for path ", str2), null, new Object[0]);
                    return;
                }
                return;
            }
            ArrayList arrayListM8688r = xx0.m8688r(str2);
            l72Var.getClass();
            iw1 iw1Var = new iw1(arrayListM8688r);
            s31 s31Var3 = l72Var.f7105i;
            if (s31Var3.m7184K()) {
                s31Var3.m7205p("onDataUpdate: " + iw1Var, null, new Object[0]);
            }
            if (l72Var.f7107k.m7184K()) {
                s31Var3.m7205p("onDataUpdate: " + iw1Var + " " + obj, null, new Object[0]);
            }
            try {
                if (lValueOf != null) {
                    qo2 qo2Var = new qo2(lValueOf.longValue());
                    if (zEquals) {
                        HashMap map3 = new HashMap();
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            map3.put(new iw1((String) entry.getKey()), k61.m4667a(entry.getValue(), jf0.f6169e));
                        }
                        do2 do2Var = l72Var.f7110n;
                        listM2335f = (List) do2Var.f3098g.m8922a(new tn2(do2Var, qo2Var, iw1Var, map3, 0));
                    } else {
                        rr1 rr1VarM4667a = k61.m4667a(obj, jf0.f6169e);
                        do2 do2Var2 = l72Var.f7110n;
                        listM2335f = (List) do2Var2.f3098g.m8922a(new tn2(do2Var2, qo2Var, iw1Var, rr1VarM4667a, 1));
                    }
                } else if (zEquals) {
                    HashMap map4 = new HashMap();
                    for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                        map4.put(new iw1((String) entry2.getKey()), k61.m4667a(entry2.getValue(), jf0.f6169e));
                    }
                    do2 do2Var3 = l72Var.f7110n;
                    listM2335f = (List) do2Var3.f3098g.m8922a(new ao2(do2Var3, map4, iw1Var));
                } else {
                    listM2335f = l72Var.f7110n.m2335f(iw1Var, k61.m4667a(obj, jf0.f6169e));
                }
                if (listM2335f.size() > 0) {
                    l72Var.m4995k(iw1Var);
                }
                l72Var.m4993i(listM2335f);
                return;
            } catch (v30 e) {
                s31Var3.m7208s("FIREBASE INTERNAL ERROR", e);
                return;
            }
        }
        if (!str.equals("rm")) {
            if (!str.equals("c")) {
                if (str.equals("ac")) {
                    s31Var2.m7205p(li2.m5069j("Auth token revoked: ", (String) map2.get("s"), " (", (String) map2.get("d"), ")"), null, new Object[0]);
                    fx1Var.f4274q = null;
                    fx1Var.f4275r = true;
                    l72Var.getClass();
                    l72Var.m4998n(AbstractC0364fw.f4237c, Boolean.FALSE);
                    fx1Var.f4264g.m7361a(2);
                    return;
                }
                if (str.equals("apc")) {
                    s31Var2.m7205p(li2.m5069j("App check token revoked: ", (String) map2.get("s"), " (", (String) map2.get("d"), ")"), null, new Object[0]);
                    fx1Var.f4276s = null;
                    fx1Var.f4277t = true;
                    return;
                } else if (!str.equals("sd")) {
                    if (s31Var2.m7184K()) {
                        s31Var2.m7205p("Unrecognized action from server: ".concat(str), null, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    String str3 = (String) map2.get("msg");
                    ug1 ug1Var = (ug1) s31Var2.f11801b;
                    String str4 = (String) s31Var2.f11802c;
                    String strM7196X = s31Var2.m7196X(str3, new Object[0]);
                    System.currentTimeMillis();
                    ug1Var.m7700l(str4, 2, strM7196X);
                    return;
                }
            }
            ArrayList arrayListM8688r2 = xx0.m8688r((String) map2.get("p"));
            HashMap map5 = fx1Var.f4273p;
            if (s31Var2.m7184K()) {
                s31Var2.m7205p("removing all listens at path " + arrayListM8688r2, null, new Object[0]);
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry3 : map5.entrySet()) {
                ex1 ex1Var = (ex1) entry3.getKey();
                cx1 cx1Var = (cx1) entry3.getValue();
                if (ex1Var.f3690a.equals(arrayListM8688r2)) {
                    arrayList.add(cx1Var);
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                map5.remove(((cx1) obj3).f2746b);
            }
            fx1Var.m3176b();
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj4 = arrayList.get(i);
                i++;
                ((cx1) obj4).f2745a.mo2197a("permission_denied", null);
            }
            return;
        }
        String str5 = (String) map2.get("p");
        ArrayList arrayListM8688r3 = xx0.m8688r(str5);
        Object obj5 = map2.get("d");
        Object obj6 = map2.get("t");
        Long lValueOf2 = obj6 instanceof Integer ? Long.valueOf(((Integer) obj6).intValue()) : obj6 instanceof Long ? (Long) obj6 : null;
        ArrayList arrayList2 = new ArrayList();
        for (Map map6 : (List) obj5) {
            String str6 = (String) map6.get("s");
            String str7 = (String) map6.get("e");
            arrayList2.add(new v32(str6 != null ? xx0.m8688r(str6) : null, str7 != null ? xx0.m8688r(str7) : null, map6.get("m")));
        }
        if (arrayList2.isEmpty()) {
            if (s31Var2.m7184K()) {
                s31Var2.m7205p("Ignoring empty range merge for path ".concat(str5), null, new Object[0]);
                return;
            }
            return;
        }
        l72Var.getClass();
        iw1 iw1Var2 = new iw1(arrayListM8688r3);
        s31 s31Var4 = l72Var.f7105i;
        if (s31Var4.m7184K()) {
            s31Var4.m7205p("onRangeMergeUpdate: " + iw1Var2, null, new Object[0]);
        }
        if (l72Var.f7107k.m7184K()) {
            s31Var4.m7205p("onRangeMergeUpdate: " + iw1Var2 + " " + arrayList2, null, new Object[0]);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj7 = arrayList2.get(i3);
            i3++;
            arrayList3.add(new u32((v32) obj7));
        }
        do2 do2Var4 = l72Var.f7110n;
        if (lValueOf2 != null) {
            qo2 qo2Var2 = new qo2(lValueOf2.longValue());
            t22 t22Var = (t22) do2Var4.f3094c.get(qo2Var2);
            if (t22Var != null) {
                iw1 iw1Var3 = t22Var.f12212a;
                mb1.m5311s(iw1Var2.equals(iw1Var3));
                qn2 qn2Var = (qn2) do2Var4.f3092a.m2976q(iw1Var3);
                mb1.m5310r("Missing sync point for query tag that we're tracking", qn2Var != null);
                py2 py2VarM6828h = qn2Var.m6828h(t22Var);
                mb1.m5310r("Missing view for query tag that we're tracking", py2VarM6828h != null);
                rr1 rr1Var = ((C0316el) py2VarM6828h.f10591c.f3683c).f3541a.f5391a;
                int size4 = arrayList3.size();
                rr1 rr1VarM7622a = rr1Var;
                while (i < size4) {
                    Object obj8 = arrayList3.get(i);
                    i++;
                    u32 u32Var = (u32) obj8;
                    u32Var.getClass();
                    rr1VarM7622a = u32Var.m7622a(iw1.f5843d, rr1VarM7622a, u32Var.f12633c);
                }
                listM2335f2 = (List) do2Var4.f3098g.m8922a(new tn2(do2Var4, qo2Var2, iw1Var2, rr1VarM7622a, 1));
            } else {
                listM2335f2 = Collections.EMPTY_LIST;
            }
        } else {
            qn2 qn2Var2 = (qn2) do2Var4.f3092a.m2976q(iw1Var2);
            if (qn2Var2 == null || (py2VarM6824d = qn2Var2.m6824d()) == null) {
                listM2335f2 = Collections.EMPTY_LIST;
            } else {
                rr1 rr1VarM7622a2 = ((C0316el) py2VarM6824d.f10591c.f3683c).f3541a.f5391a;
                int size5 = arrayList3.size();
                while (i < size5) {
                    Object obj9 = arrayList3.get(i);
                    i++;
                    u32 u32Var2 = (u32) obj9;
                    u32Var2.getClass();
                    rr1VarM7622a2 = u32Var2.m7622a(iw1.f5843d, rr1VarM7622a2, u32Var2.f12633c);
                }
                listM2335f2 = do2Var4.m2335f(iw1Var2, rr1VarM7622a2);
            }
        }
        if (listM2335f2.size() > 0) {
            l72Var.m4995k(iw1Var2);
        }
        l72Var.m4993i(listM2335f2);
    }

    /* JADX INFO: renamed from: e */
    public void m7365e(Map map) {
        long jLongValue = ((Long) map.get("ts")).longValue();
        String str = (String) map.get("h");
        fx1 fx1Var = (fx1) this.f12122d;
        fx1Var.f4260c = str;
        String str2 = (String) map.get("s");
        if (this.f12119a == 1) {
            ((p13) this.f12121c).getClass();
            s31 s31Var = (s31) this.f12123e;
            if (s31Var.m7184K()) {
                s31Var.m7205p("realtime connection established", null, new Object[0]);
            }
            this.f12119a = 2;
            l72 l72Var = fx1Var.f4258a;
            s31 s31Var2 = fx1Var.f4282y;
            if (s31Var2.m7184K()) {
                s31Var2.m7205p("onReady", null, new Object[0]);
            }
            fx1Var.f4263f = System.currentTimeMillis();
            if (s31Var2.m7184K()) {
                s31Var2.m7205p("handling timestamp", null, new Object[0]);
            }
            long jCurrentTimeMillis = jLongValue - System.currentTimeMillis();
            HashMap map2 = new HashMap();
            map2.put("serverTimeOffset", Long.valueOf(jCurrentTimeMillis));
            l72Var.getClass();
            for (Map.Entry entry : map2.entrySet()) {
                l72Var.m4998n(C1067yo.m8899c((String) entry.getKey()), entry.getValue());
            }
            if (fx1Var.f4262e) {
                HashMap map3 = new HashMap();
                fx1Var.f4278u.getClass();
                map3.put("sdk.android." + "23.0.0".replace('.', '-'), 1);
                if (s31Var2.m7184K()) {
                    s31Var2.m7205p("Sending first connection stats", null, new Object[0]);
                }
                if (!map3.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.put("c", map3);
                    fx1Var.m3188n("s", false, map4, new yw1(fx1Var));
                } else if (s31Var2.m7184K()) {
                    s31Var2.m7205p("Not sending stats because stats are empty", null, new Object[0]);
                }
            }
            if (s31Var2.m7184K()) {
                s31Var2.m7205p("calling restore tokens", null, new Object[0]);
            }
            ax1 ax1Var = fx1Var.f4265h;
            xx0.m8679h(ax1Var == ax1.f1033c, "Wanted to restore tokens, but was in wrong state: %s", ax1Var);
            if (fx1Var.f4274q != null) {
                if (s31Var2.m7184K()) {
                    s31Var2.m7205p("Restoring auth.", null, new Object[0]);
                }
                fx1Var.f4265h = ax1.f1034d;
                fx1Var.m3184j(true);
            } else {
                if (s31Var2.m7184K()) {
                    s31Var2.m7205p("Not restoring auth because auth token is null.", null, new Object[0]);
                }
                fx1Var.f4265h = ax1.f1035e;
                fx1Var.m3183i(true);
            }
            fx1Var.f4262e = false;
            fx1Var.f4252A = str2;
            l72Var.m4998n(AbstractC0364fw.f4238d, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m7366f(HashMap map) {
        s31 s31Var = (s31) this.f12123e;
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (s31Var.m7184K()) {
                    s31Var.m7205p("Failed to parse server message: missing message type:" + map.toString(), null, new Object[0]);
                }
                m7361a(2);
                return;
            }
            if (str.equals("d")) {
                m7364d((Map) map.get("d"));
            } else if (str.equals("c")) {
                m7363c((Map) map.get("d"));
            } else if (s31Var.m7184K()) {
                s31Var.m7205p("Ignoring unknown server message type: ".concat(str), null, new Object[0]);
            }
        } catch (ClassCastException e) {
            if (s31Var.m7184K()) {
                s31Var.m7205p("Failed to parse server message: " + e.toString(), null, new Object[0]);
            }
            m7361a(2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m7367g(String str) {
        s31 s31Var = (s31) this.f12123e;
        if (s31Var.m7184K()) {
            s31Var.m7205p("Got a reset; killing connection to " + ((C1027xl) this.f12120b).f14482b + "; Updating internalHost to " + str, null, new Object[0]);
        }
        ((fx1) this.f12122d).f4260c = str;
        m7361a(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0851sv(ob2 ob2Var, C0980wb c0980wb, C1019xd c1019xd) {
        f51 f51Var = new f51(c1019xd, 0);
        f51 f51Var2 = new f51(c1019xd, 1);
        this.f12119a = 50;
        this.f12121c = ob2Var;
        this.f12120b = new te0(13, this, c0980wb, 0 == true ? 1 : 0);
        this.f12122d = f51Var;
        this.f12123e = f51Var2;
    }
}
