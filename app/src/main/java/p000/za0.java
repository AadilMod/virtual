package p000;

import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class za0 extends ye3 {

    /* JADX INFO: renamed from: A */
    public static final Set f15331A;

    /* JADX INFO: renamed from: B */
    public static final boolean f15332B;

    /* JADX INFO: renamed from: C */
    public static final boolean f15333C;

    /* JADX INFO: renamed from: D */
    public static final boolean f15334D;

    /* JADX INFO: renamed from: E */
    public static String f15335E;

    /* JADX INFO: renamed from: z */
    public static final Logger f15336z;

    /* JADX INFO: renamed from: i */
    public final k12 f15337i;

    /* JADX INFO: renamed from: l */
    public final String f15340l;

    /* JADX INFO: renamed from: m */
    public final String f15341m;

    /* JADX INFO: renamed from: n */
    public final int f15342n;

    /* JADX INFO: renamed from: o */
    public final ys1 f15343o;

    /* JADX INFO: renamed from: p */
    public final long f15344p;

    /* JADX INFO: renamed from: q */
    public final fo2 f15345q;

    /* JADX INFO: renamed from: r */
    public final uc2 f15346r;

    /* JADX INFO: renamed from: s */
    public final hk2 f15347s;

    /* JADX INFO: renamed from: t */
    public boolean f15348t;

    /* JADX INFO: renamed from: u */
    public boolean f15349u;

    /* JADX INFO: renamed from: v */
    public Executor f15350v;

    /* JADX INFO: renamed from: w */
    public boolean f15351w;

    /* JADX INFO: renamed from: x */
    public ay0 f15352x;

    /* JADX INFO: renamed from: j */
    public final Random f15338j = new Random();

    /* JADX INFO: renamed from: y */
    public volatile int f15353y = 1;

    /* JADX INFO: renamed from: k */
    public final AtomicReference f15339k = new AtomicReference();

    static {
        Logger logger = Logger.getLogger(za0.class.getName());
        f15336z = logger;
        f15331A = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        f15332B = Boolean.parseBoolean(property);
        f15333C = Boolean.parseBoolean(property2);
        f15334D = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    if (Class.forName("b91", true, za0.class.getClassLoader()).asSubclass(b91.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                }
            } catch (Exception e2) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
            }
        } catch (ClassCastException e3) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
        } catch (ClassNotFoundException e4) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
        }
    }

    public za0(String str, tp1 tp1Var, ng2 ng2Var, hk2 hk2Var, boolean z) {
        long nanos;
        wx0.m8388l(tp1Var, "args");
        wx0.m8388l(str, "name");
        URI uriCreate = URI.create("//".concat(str));
        wx0.m8382f(str, "Invalid DNS name: %s", uriCreate.getHost() != null);
        String authority = uriCreate.getAuthority();
        if (authority == null) {
            C0933v1.m7865l(lt2.m5146B("nameUri (%s) doesn't have an authority", uriCreate));
            throw null;
        }
        this.f15340l = authority;
        this.f15341m = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.f15342n = tp1Var.f12478a;
        } else {
            this.f15342n = uriCreate.getPort();
        }
        k12 k12Var = tp1Var.f12479b;
        wx0.m8388l(k12Var, "proxyDetector");
        this.f15337i = k12Var;
        hh1 hh1Var = tp1Var.f12484g;
        if (hh1Var != null) {
            this.f15343o = new jo0(hh1Var);
        } else {
            this.f15343o = new wz1(ng2Var, 6);
        }
        if (z) {
            nanos = 30000000000L;
        } else {
            String property = System.getProperty("networkaddress.cache.ttl");
            nanos = 30;
            if (property != null) {
                try {
                    nanos = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    f15336z.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            if (nanos > 0) {
                nanos = TimeUnit.SECONDS.toNanos(nanos);
            }
        }
        this.f15344p = nanos;
        this.f15347s = hk2Var;
        fo2 fo2Var = tp1Var.f12480c;
        wx0.m8388l(fo2Var, "syncContext");
        this.f15345q = fo2Var;
        uc2 uc2Var = tp1Var.f12481d;
        wx0.m8388l(uc2Var, "serviceConfigParser");
        this.f15346r = uc2Var;
    }

    /* JADX INFO: renamed from: P */
    public static Map m9093P(Map map, Random random, String str) {
        for (Map.Entry entry : map.entrySet()) {
            yx0.m8981v(entry, "Bad key: %s", f15331A.contains(entry.getKey()));
        }
        List listM2085o = cy0.m2085o(map, "clientLanguage");
        if (listM2085o != null && !listM2085o.isEmpty()) {
            Iterator it = listM2085o.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase((String) it.next())) {
                }
            }
            return null;
        }
        Double dM2087q = cy0.m2087q(map, "percentage");
        if (dM2087q != null) {
            int iIntValue = dM2087q.intValue();
            yx0.m8981v(dM2087q, "Bad percentage: %s", iIntValue >= 0 && iIntValue <= 100);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List listM2085o2 = cy0.m2085o(map, "clientHostname");
        if (listM2085o2 != null && !listM2085o2.isEmpty()) {
            Iterator it2 = listM2085o2.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).equals(str)) {
                }
            }
            return null;
        }
        Map mapM2089s = cy0.m2089s(map, "serviceConfig");
        if (mapM2089s != null) {
            return mapM2089s;
        }
        throw new C0961vt(String.format("key '%s' missing in '%s'", map, "serviceConfig"), 10);
    }

    /* JADX INFO: renamed from: Q */
    public static ArrayList m9094Q() {
        List<String> list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith("grpc_config=")) {
                String strSubstring = str.substring(12);
                Logger logger = w91.f13780a;
                x91 x91Var = new x91(new StringReader(strSubstring));
                try {
                    Object objM8209a = w91.m8209a(x91Var);
                    try {
                        x91Var.close();
                    } catch (IOException e) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e);
                    }
                    if (!(objM8209a instanceof List)) {
                        throw new ClassCastException("wrong type " + objM8209a);
                    }
                    List list2 = (List) objM8209a;
                    cy0.m2079h(list2);
                    arrayList.addAll(list2);
                } catch (Throwable th) {
                    try {
                        x91Var.close();
                    } catch (IOException e2) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e2);
                    }
                    throw th;
                }
            } else {
                f15336z.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: B */
    public final void mo2619B(ay0 ay0Var) {
        wx0.m8393q("already started", this.f15352x == null);
        this.f15350v = (Executor) this.f15343o.mo4556d();
        this.f15352x = ay0Var;
        m9096R();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    /* JADX INFO: renamed from: O */
    public final vp1 m9095O() {
        boolean z;
        up1 up1Var;
        up1 up1Var2;
        String str = this.f15341m;
        Logger logger = f15336z;
        s31 s31VarM8024a = vp1.m8024a();
        Object up1Var3 = null;
        try {
            s31VarM8024a.f11801b = new dk2(null, m9097S());
        } catch (Exception e) {
            logger.log(Level.FINE, "Address resolution failure", (Throwable) e);
            ak2 ak2VarM241g = ak2.f309n.m242h("Unable to resolve host " + str).m241g(e);
            dk2 dk2Var = new dk2(ak2VarM241g, null);
            wx0.m8382f(ak2VarM241g, "cannot use OK status: %s", ak2VarM241g.m240f() ^ true);
            s31VarM8024a.f11801b = dk2Var;
        }
        if (f15334D) {
            List list = Collections.EMPTY_LIST;
            int i = 0;
            if (!f15332B) {
                z = false;
            } else if ("localhost".equalsIgnoreCase(str)) {
                z = f15333C;
            } else if (str.contains(":")) {
                z = false;
            } else {
                boolean z2 = true;
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != '.') {
                        z2 &= cCharAt >= '0' && cCharAt <= '9';
                    }
                }
                z = true ^ z2;
            }
            if (z && this.f15339k.get() != null) {
                qm0.m6792b();
                return null;
            }
            if (list.isEmpty()) {
                logger.log(Level.FINE, "No TXT records found for {0}", new Object[]{str});
            } else {
                Random random = this.f15338j;
                if (f15335E == null) {
                    try {
                        f15335E = InetAddress.getLocalHost().getHostName();
                    } catch (UnknownHostException e2) {
                        qm0.m6797h(e2);
                        return null;
                    }
                }
                String str2 = f15335E;
                try {
                    ArrayList arrayListM9094Q = m9094Q();
                    int size = arrayListM9094Q.size();
                    Map mapM9093P = null;
                    while (i < size) {
                        Object obj = arrayListM9094Q.get(i);
                        i++;
                        try {
                            mapM9093P = m9093P((Map) obj, random, str2);
                            if (mapM9093P != null) {
                                break;
                            }
                        } catch (RuntimeException e3) {
                            up1Var = new up1(ak2.f302g.m242h("failed to pick service config choice").m241g(e3));
                        }
                    }
                    up1Var = mapM9093P == null ? null : new up1(mapM9093P);
                } catch (IOException | RuntimeException e4) {
                    up1Var = new up1(ak2.f302g.m242h("failed to parse TXT records").m241g(e4));
                }
                if (up1Var != null) {
                    ak2 ak2Var = up1Var.f12912a;
                    if (ak2Var != null) {
                        up1Var3 = new up1(ak2Var);
                    } else {
                        Map map = (Map) up1Var.f12913b;
                        uc2 uc2Var = this.f15346r;
                        uc2Var.getClass();
                        try {
                            up1 up1VarMo1029c = uc2Var.f12746d.mo1029c(map);
                            if (up1VarMo1029c != null) {
                                ak2 ak2Var2 = up1VarMo1029c.f12912a;
                                if (ak2Var2 != null) {
                                    up1Var3 = new up1(ak2Var2);
                                } else {
                                    up1Var3 = up1VarMo1029c.f12913b;
                                }
                            }
                            up1Var2 = new up1(zh1.m9213a(map, uc2Var.f12743a, uc2Var.f12744b, uc2Var.f12745c, up1Var3));
                        } catch (RuntimeException e5) {
                            up1Var2 = new up1(ak2.f302g.m242h("failed to parse service config").m241g(e5));
                        } catch (Throwable th) {
                            up1Var2 = new up1(ak2.f308m.m242h("Unexpected error parsing service config").m241g(th));
                        }
                        up1Var3 = up1Var2;
                    }
                }
            }
            s31VarM8024a.f11803d = up1Var3;
        }
        return new vp1((dk2) s31VarM8024a.f11801b, (C0490jc) s31VarM8024a.f11802c, (up1) s31VarM8024a.f11803d);
    }

    /* JADX INFO: renamed from: R */
    public final void m9096R() {
        if (this.f15351w || this.f15349u) {
            return;
        }
        if (this.f15348t) {
            long j = this.f15344p;
            if (j != 0 && (j <= 0 || this.f15347s.m3732a() <= j)) {
                return;
            }
        }
        this.f15351w = true;
        this.f15350v.execute(new RunnableC0592m3(this, this.f15352x));
    }

    /* JADX INFO: renamed from: S */
    public final List m9097S() {
        int i = this.f15353y;
        String str = this.f15341m;
        if (i == 0) {
            throw null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            arrayList.add(new lg0(new InetSocketAddress((InetAddress) it.next(), this.f15342n)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: m */
    public final String mo2620m() {
        return this.f15340l;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: x */
    public final void mo2621x() {
        wx0.m8393q("not started", this.f15352x != null);
        m9096R();
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: z */
    public final void mo2622z() {
        if (this.f15349u) {
            return;
        }
        this.f15349u = true;
        Executor executor = this.f15350v;
        if (executor != null) {
            this.f15343o.mo4557n(executor);
            this.f15350v = null;
        }
    }
}
