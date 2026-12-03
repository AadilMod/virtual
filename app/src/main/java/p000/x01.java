package p000;

import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class x01 {

    /* JADX INFO: renamed from: a */
    public static final Logger f14169a = Logger.getLogger(x01.class.getName());

    /* JADX INFO: renamed from: b */
    public static final Set f14170b = Collections.unmodifiableSet(EnumSet.of(zj2.OK, zj2.INVALID_ARGUMENT, zj2.NOT_FOUND, zj2.ALREADY_EXISTS, zj2.FAILED_PRECONDITION, zj2.ABORTED, zj2.OUT_OF_RANGE, zj2.DATA_LOSS));

    /* JADX INFO: renamed from: c */
    public static final an1 f14171c;

    /* JADX INFO: renamed from: d */
    public static final an1 f14172d;

    /* JADX INFO: renamed from: e */
    public static final dn1 f14173e;

    /* JADX INFO: renamed from: f */
    public static final an1 f14174f;

    /* JADX INFO: renamed from: g */
    public static final dn1 f14175g;

    /* JADX INFO: renamed from: h */
    public static final an1 f14176h;

    /* JADX INFO: renamed from: i */
    public static final an1 f14177i;

    /* JADX INFO: renamed from: j */
    public static final an1 f14178j;

    /* JADX INFO: renamed from: k */
    public static final an1 f14179k;

    /* JADX INFO: renamed from: l */
    public static final long f14180l;

    /* JADX INFO: renamed from: m */
    public static final k12 f14181m;

    /* JADX INFO: renamed from: n */
    public static final mg3 f14182n;

    /* JADX INFO: renamed from: o */
    public static final v01 f14183o;

    /* JADX INFO: renamed from: p */
    public static final po2 f14184p;

    /* JADX INFO: renamed from: q */
    public static final vg3 f14185q;

    /* JADX INFO: renamed from: r */
    public static final ae0 f14186r;

    static {
        Charset.forName("US-ASCII");
        int i = 26;
        f14171c = new an1("grpc-timeout", new po2(i));
        eh1 eh1Var = fn1.f4069d;
        f14172d = new an1("grpc-encoding", eh1Var);
        f14173e = l71.m4984a("grpc-accept-encoding", new w11(i));
        f14174f = new an1("content-encoding", eh1Var);
        f14175g = l71.m4984a("accept-encoding", new w11(i));
        f14176h = new an1("content-length", eh1Var);
        f14177i = new an1("content-type", eh1Var);
        f14178j = new an1("te", eh1Var);
        f14179k = new an1("user-agent", eh1Var);
        C1066yn.f15046s.getClass();
        f14180l = 20000000000L;
        f14181m = new k12();
        f14182n = new mg3(4, "io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", false);
        f14183o = new v01();
        f14184p = new po2(25);
        f14185q = new vg3(25);
        f14186r = new ae0(i);
    }

    /* JADX INFO: renamed from: a */
    public static URI m8422a(String str) {
        String str2;
        wx0.m8388l(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e) {
                e = e;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e2) {
            e = e2;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8423b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            f14169a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static ay0[] m8424c(C0499jl c0499jl, fn1 fn1Var, int i, boolean z, boolean z2) {
        List list = c0499jl.f6245e;
        int size = list.size();
        ay0[] ay0VarArr = new ay0[size + 1];
        C0499jl c0499jl2 = C0499jl.f6240i;
        C0616mr c0616mr = new C0616mr(c0499jl, i, z, z2);
        for (int i2 = 0; i2 < list.size(); i2++) {
            ay0VarArr[i2] = ((AbstractC0579lr) list.get(i2)).mo5140a(c0616mr, fn1Var);
        }
        ay0VarArr[size] = f14183o;
        return ay0VarArr;
    }

    /* JADX INFO: renamed from: d */
    public static jq2 m8425d(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new jq2(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC0653nr m8426e(qe1 qe1Var, boolean z) {
        t71 t71Var;
        do0 do0Var = qe1Var.f10883a;
        ak2 ak2Var = qe1Var.f10885c;
        if (do0Var == null) {
            t71Var = null;
        } else {
            w71 w71Var = (w71) do0Var.mo2327w();
            t71Var = w71Var.f13757x;
            if (t71Var == null) {
                w71Var.f13746m.execute(new p71(w71Var, 1));
                t71Var = null;
            }
        }
        if (t71Var != null) {
            AbstractC0579lr abstractC0579lr = qe1Var.f10884b;
            return abstractC0579lr == null ? t71Var : new fj0(abstractC0579lr, t71Var);
        }
        if (!ak2Var.m240f()) {
            if (qe1Var.f10886d) {
                return new fj0(m8428g(ak2Var), EnumC0505jr.f6374c);
            }
            if (!z) {
                return new fj0(m8428g(ak2Var), EnumC0505jr.f6372a);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    /* JADX INFO: renamed from: f */
    public static ak2 m8427f(int i) {
        zj2 zj2Var;
        if ((i >= 100 && i < 200) || i == 400) {
            zj2Var = zj2.INTERNAL;
        } else if (i == 401) {
            zj2Var = zj2.UNAUTHENTICATED;
        } else if (i == 403) {
            zj2Var = zj2.PERMISSION_DENIED;
        } else if (i == 404) {
            zj2Var = zj2.UNIMPLEMENTED;
        } else if (i == 429) {
            zj2Var = zj2.UNAVAILABLE;
        } else if (i != 431) {
            switch (i) {
                case 502:
                case 503:
                case 504:
                    zj2Var = zj2.UNAVAILABLE;
                    break;
                default:
                    zj2Var = zj2.UNKNOWN;
                    break;
            }
        } else {
            zj2Var = zj2.INTERNAL;
        }
        return zj2Var.m9216a().m242h("HTTP status code " + i);
    }

    /* JADX INFO: renamed from: g */
    public static ak2 m8428g(ak2 ak2Var) {
        wx0.m8384h(ak2Var != null);
        if (!f14170b.contains(ak2Var.f312a)) {
            return ak2Var;
        }
        return ak2.f308m.m242h("Inappropriate status code from control plane: " + ak2Var.f312a + " " + ak2Var.f313b).m241g(ak2Var.f314c);
    }

    /* JADX INFO: renamed from: h */
    public static ak2 m8429h(zj2 zj2Var, String str, ak2 ak2Var) {
        String string;
        ak2 ak2VarM9216a = zj2Var.m9216a();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": ");
        String str2 = ak2Var.f313b;
        zj2 zj2Var2 = ak2Var.f312a;
        if (str2 == null) {
            string = zj2Var2.toString();
        } else {
            string = zj2Var2 + ": " + ak2Var.f313b;
        }
        sb.append(string);
        return ak2VarM9216a.m242h(sb.toString()).m241g(ak2Var.f314c);
    }
}
