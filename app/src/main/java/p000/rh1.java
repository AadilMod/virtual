package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class rh1 extends v41 {

    /* JADX INFO: renamed from: V */
    public static final Logger f11520V = Logger.getLogger(rh1.class.getName());

    /* JADX INFO: renamed from: W */
    public static final long f11521W = 1800000;

    /* JADX INFO: renamed from: X */
    public static final long f11522X = 1000;

    /* JADX INFO: renamed from: Y */
    public static final wz1 f11523Y = new wz1(x01.f14184p, 6);

    /* JADX INFO: renamed from: Z */
    public static final n40 f11524Z = n40.f8201d;

    /* JADX INFO: renamed from: a0 */
    public static final C0400gv f11525a0 = C0400gv.f4697b;

    /* JADX INFO: renamed from: b0 */
    public static final Pattern f11526b0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* JADX INFO: renamed from: c0 */
    public static final Method f11527c0;

    /* JADX INFO: renamed from: A */
    public final ArrayList f11528A;

    /* JADX INFO: renamed from: B */
    public final String f11529B;

    /* JADX INFO: renamed from: C */
    public final String f11530C;

    /* JADX INFO: renamed from: D */
    public final n40 f11531D;

    /* JADX INFO: renamed from: E */
    public final C0400gv f11532E;

    /* JADX INFO: renamed from: F */
    public final long f11533F;

    /* JADX INFO: renamed from: G */
    public final int f11534G;

    /* JADX INFO: renamed from: H */
    public final int f11535H;

    /* JADX INFO: renamed from: I */
    public final long f11536I;

    /* JADX INFO: renamed from: J */
    public final long f11537J;

    /* JADX INFO: renamed from: K */
    public final boolean f11538K;

    /* JADX INFO: renamed from: L */
    public final e71 f11539L;

    /* JADX INFO: renamed from: M */
    public final boolean f11540M;

    /* JADX INFO: renamed from: N */
    public final boolean f11541N;

    /* JADX INFO: renamed from: O */
    public final boolean f11542O;

    /* JADX INFO: renamed from: P */
    public final boolean f11543P;

    /* JADX INFO: renamed from: Q */
    public final boolean f11544Q;

    /* JADX INFO: renamed from: R */
    public final boolean f11545R;

    /* JADX INFO: renamed from: S */
    public final ArrayList f11546S;

    /* JADX INFO: renamed from: T */
    public final ja2 f11547T;

    /* JADX INFO: renamed from: U */
    public final w73 f11548U;

    /* JADX INFO: renamed from: v */
    public final xv2 f11549v = new xv2();

    /* JADX INFO: renamed from: w */
    public final wz1 f11550w;

    /* JADX INFO: renamed from: x */
    public final wz1 f11551x;

    /* JADX INFO: renamed from: y */
    public final ArrayList f11552y;

    /* JADX INFO: renamed from: z */
    public final xp1 f11553z;

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e) {
            f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            declaredMethod = null;
        } catch (NoSuchMethodException e2) {
            f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
        }
        f11527c0 = declaredMethod;
    }

    public rh1(String str, ja2 ja2Var, w73 w73Var) {
        List list;
        wz1 wz1Var = f11523Y;
        this.f11550w = wz1Var;
        this.f11551x = wz1Var;
        this.f11552y = new ArrayList();
        this.f11553z = xp1.m8623a();
        this.f11528A = new ArrayList();
        this.f11530C = "pick_first";
        this.f11531D = f11524Z;
        this.f11532E = f11525a0;
        this.f11533F = f11521W;
        this.f11534G = 5;
        this.f11535H = 5;
        this.f11536I = 16777216L;
        this.f11537J = 1048576L;
        this.f11538K = true;
        this.f11539L = e71.f3368e;
        this.f11540M = true;
        this.f11541N = true;
        this.f11542O = true;
        this.f11543P = true;
        this.f11544Q = true;
        this.f11545R = true;
        this.f11546S = new ArrayList();
        wx0.m8388l(str, "target");
        this.f11529B = str;
        this.f11547T = ja2Var;
        this.f11548U = w73Var;
        this.f11553z = xp1.m8623a();
        C0777qv c0777qvM6858E = C0777qv.m6858E();
        synchronized (c0777qvM6858E) {
            list = (List) c0777qvM6858E.f11180b;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: f */
    public final ah1 mo3612f() {
        SSLSocketFactory sSLSocketFactory;
        URI uri;
        te0 te0Var;
        String str;
        nn1 nn1Var;
        nn1 nn1Var2;
        ov2 ov2VarM7805i;
        String str2;
        nt1 nt1Var = (nt1) this.f11547T.f6097b;
        boolean z = nt1Var.f8682C != Long.MAX_VALUE;
        wz1 wz1Var = nt1Var.f8689x;
        wz1 wz1Var2 = nt1Var.f8690y;
        int iM5079t = li2.m5079t(nt1Var.f8681B);
        if (iM5079t == 0) {
            try {
                if (nt1Var.f8691z == null) {
                    nt1Var.f8691z = SSLContext.getInstance("Default", hy1.f5280d.f5281a).getSocketFactory();
                }
                sSLSocketFactory = nt1Var.f8691z;
            } catch (GeneralSecurityException e) {
                C0933v1.m7863j("TLS Provider failure", e);
                return null;
            }
        } else {
            if (iM5079t != 1) {
                pt1.m6575i("Unknown negotiation type: ".concat(hl0.m3749n(nt1Var.f8681B)));
                return null;
            }
            sSLSocketFactory = null;
        }
        mt1 mt1Var = new mt1(wz1Var, wz1Var2, sSLSocketFactory, nt1Var.f8680A, nt1Var.f8685F, z, nt1Var.f8682C, nt1Var.f8683D, nt1Var.f8684E, nt1Var.f8686G, nt1Var.f8688w);
        boolean z2 = sj0.f11984a;
        String str3 = this.f11529B;
        xp1 xp1Var = this.f11553z;
        if (z2) {
            String str4 = "";
            StringBuilder sb = new StringBuilder();
            try {
                try {
                    ov2VarM7805i = ov2.m6354c(str3);
                } catch (URISyntaxException e2) {
                    sb.append(e2.getMessage());
                    ov2VarM7805i = null;
                }
                wp1 wp1VarM8624b = ov2VarM7805i != null ? xp1Var.m8624b(ov2VarM7805i.f9988a) : null;
                if (wp1VarM8624b == null && !f11526b0.matcher(str3).matches()) {
                    synchronized (xp1Var) {
                        str2 = xp1Var.f14538a;
                    }
                    BitSet bitSet = ov2.f9977h;
                    C0925uu c0925uu = new C0925uu();
                    Locale locale = Locale.ROOT;
                    c0925uu.m7811o(str2.toLowerCase(locale));
                    c0925uu.f12999f = ov2.m6353a("".toLowerCase(locale), ov2.f9981l);
                    c0925uu.f12995b = ov2.m6353a(li2.m5067h("/", str3), ov2.f9984o);
                    ov2VarM7805i = c0925uu.m7805i();
                    wp1VarM8624b = xp1Var.m8624b(ov2VarM7805i.f9988a);
                }
                if (wp1VarM8624b == null) {
                    if (sb.length() > 0) {
                        str4 = " (" + ((Object) sb) + ")";
                    }
                    throw new IllegalArgumentException(hl0.m3742g("Could not find a NameResolverProvider for ", str3, str4));
                }
                te0Var = new te0(22, new rv2(ov2VarM7805i), wp1VarM8624b);
            } catch (IllegalArgumentException e3) {
                throw new URISyntaxException(str3, e3.getMessage());
            }
        } else {
            String str5 = "";
            StringBuilder sb2 = new StringBuilder();
            try {
                uri = new URI(str3);
            } catch (URISyntaxException e4) {
                sb2.append(e4.getMessage());
                uri = null;
            }
            wp1 wp1VarM8624b2 = uri != null ? xp1Var.m8624b(uri.getScheme()) : null;
            if (wp1VarM8624b2 == null && !f11526b0.matcher(str3).matches()) {
                synchronized (xp1Var) {
                    str = xp1Var.f14538a;
                }
                try {
                    URI uri2 = new URI(str, "", "/" + str3, null);
                    wp1VarM8624b2 = xp1Var.m8624b(uri2.getScheme());
                    uri = uri2;
                } catch (URISyntaxException e5) {
                    throw new IllegalArgumentException(e5);
                }
            }
            if (wp1VarM8624b2 == null) {
                if (sb2.length() > 0) {
                    str5 = " (" + ((Object) sb2) + ")";
                }
                throw new IllegalArgumentException(hl0.m3742g("Could not find a NameResolverProvider for ", str3, str5));
            }
            te0Var = new te0(22, new sv2(uri), wp1VarM8624b2);
        }
        Set setSingleton = Collections.singleton(InetSocketAddress.class);
        wp1 wp1Var = (wp1) te0Var.f12360c;
        if (setSingleton != null) {
            ((ab0) wp1Var).getClass();
            if (!setSingleton.containsAll(Collections.singleton(InetSocketAddress.class))) {
                wp1Var.getClass();
                p41.m6410j("Address types of NameResolver '%s' for '%s' not supported by transport", new Object[]{"dns", (tv2) te0Var.f12359b});
                return null;
            }
        }
        tv2 tv2Var = (tv2) te0Var.f12359b;
        wp1 wp1Var2 = (wp1) te0Var.f12360c;
        vg3 vg3Var = new vg3(19);
        wz1 wz1Var3 = new wz1(x01.f14184p, 6);
        ae0 ae0Var = x01.f14186r;
        tv2Var.toString();
        ArrayList arrayList = new ArrayList(this.f11552y.size());
        ArrayList arrayList2 = this.f11552y;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add((nn1) obj);
        }
        synchronized (C0777qv.m6858E()) {
        }
        if (this.f11541N) {
            Method method = f11527c0;
            if (method != null) {
                try {
                    nn1Var2 = (nn1) method.invoke(null, Boolean.valueOf(this.f11542O), Boolean.valueOf(this.f11543P), Boolean.FALSE, Boolean.valueOf(this.f11544Q));
                } catch (IllegalAccessException e6) {
                    f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
                    nn1Var2 = null;
                } catch (InvocationTargetException e7) {
                    f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
                    nn1Var2 = null;
                }
            } else {
                nn1Var2 = null;
            }
            if (nn1Var2 != null) {
                arrayList.add(0, nn1Var2);
            }
        }
        if (this.f11545R) {
            try {
                nn1Var = (nn1) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
            } catch (ClassNotFoundException e8) {
                f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e8);
                nn1Var = null;
            } catch (IllegalAccessException e9) {
                f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e9);
                nn1Var = null;
            } catch (NoSuchMethodException e10) {
                f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e10);
                nn1Var = null;
            } catch (InvocationTargetException e11) {
                f11520V.log(Level.FINE, "Unable to apply census stats", (Throwable) e11);
                nn1Var = null;
            }
            if (nn1Var != null) {
                arrayList.add(0, nn1Var);
            }
        }
        return new th1(new qh1(this, mt1Var, tv2Var, wp1Var2, vg3Var, wz1Var3, ae0Var, arrayList, vq2.f13520k));
    }
}
