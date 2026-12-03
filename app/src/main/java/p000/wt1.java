package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class wt1 implements InterfaceC0889tv, InterfaceC0653nr {

    /* JADX INFO: renamed from: U */
    public static final Map f14039U;

    /* JADX INFO: renamed from: V */
    public static final Logger f14040V;

    /* JADX INFO: renamed from: W */
    public static final boolean f14041W;

    /* JADX INFO: renamed from: A */
    public boolean f14042A;

    /* JADX INFO: renamed from: B */
    public boolean f14043B;

    /* JADX INFO: renamed from: C */
    public final SocketFactory f14044C;

    /* JADX INFO: renamed from: D */
    public final SSLSocketFactory f14045D;

    /* JADX INFO: renamed from: E */
    public final HostnameVerifier f14046E;

    /* JADX INFO: renamed from: F */
    public Socket f14047F;

    /* JADX INFO: renamed from: G */
    public int f14048G;

    /* JADX INFO: renamed from: H */
    public final LinkedList f14049H;

    /* JADX INFO: renamed from: I */
    public final C1000wv f14050I;

    /* JADX INFO: renamed from: J */
    public ma1 f14051J;

    /* JADX INFO: renamed from: K */
    public boolean f14052K;

    /* JADX INFO: renamed from: L */
    public long f14053L;

    /* JADX INFO: renamed from: M */
    public long f14054M;

    /* JADX INFO: renamed from: N */
    public final RunnableC0479j1 f14055N;

    /* JADX INFO: renamed from: O */
    public final int f14056O;

    /* JADX INFO: renamed from: P */
    public final et2 f14057P;

    /* JADX INFO: renamed from: Q */
    public final vt1 f14058Q;

    /* JADX INFO: renamed from: R */
    public final o71 f14059R;

    /* JADX INFO: renamed from: S */
    public final c31 f14060S;

    /* JADX INFO: renamed from: T */
    public final int f14061T;

    /* JADX INFO: renamed from: a */
    public Socket f14062a;

    /* JADX INFO: renamed from: b */
    public SSLSession f14063b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f14064c;

    /* JADX INFO: renamed from: d */
    public final String f14065d;

    /* JADX INFO: renamed from: e */
    public final String f14066e;

    /* JADX INFO: renamed from: f */
    public final Random f14067f;

    /* JADX INFO: renamed from: g */
    public final vm2 f14068g;

    /* JADX INFO: renamed from: h */
    public final int f14069h;

    /* JADX INFO: renamed from: i */
    public final w21 f14070i;

    /* JADX INFO: renamed from: j */
    public ph2 f14071j;

    /* JADX INFO: renamed from: k */
    public jh0 f14072k;

    /* JADX INFO: renamed from: l */
    public rn1 f14073l;

    /* JADX INFO: renamed from: m */
    public final Object f14074m;

    /* JADX INFO: renamed from: n */
    public final j71 f14075n;

    /* JADX INFO: renamed from: o */
    public int f14076o;

    /* JADX INFO: renamed from: p */
    public final HashMap f14077p;

    /* JADX INFO: renamed from: q */
    public final Executor f14078q;

    /* JADX INFO: renamed from: r */
    public final ze2 f14079r;

    /* JADX INFO: renamed from: s */
    public final ScheduledExecutorService f14080s;

    /* JADX INFO: renamed from: t */
    public final int f14081t;

    /* JADX INFO: renamed from: u */
    public int f14082u;

    /* JADX INFO: renamed from: v */
    public ut1 f14083v;

    /* JADX INFO: renamed from: w */
    public C0490jc f14084w;

    /* JADX INFO: renamed from: x */
    public ak2 f14085x;

    /* JADX INFO: renamed from: y */
    public boolean f14086y;

    /* JADX INFO: renamed from: z */
    public b31 f14087z;

    static {
        EnumMap enumMap = new EnumMap(ng0.class);
        ak2 ak2Var = ak2.f308m;
        enumMap.put(ng0.NO_ERROR, ak2Var.m242h("No error: A GRPC status of OK should have been sent"));
        enumMap.put(ng0.PROTOCOL_ERROR, ak2Var.m242h("Protocol error"));
        enumMap.put(ng0.INTERNAL_ERROR, ak2Var.m242h("Internal error"));
        enumMap.put(ng0.FLOW_CONTROL_ERROR, ak2Var.m242h("Flow control error"));
        enumMap.put(ng0.STREAM_CLOSED, ak2Var.m242h("Stream closed"));
        enumMap.put(ng0.FRAME_TOO_LARGE, ak2Var.m242h("Frame too large"));
        enumMap.put(ng0.REFUSED_STREAM, ak2.f309n.m242h("Refused stream"));
        enumMap.put(ng0.CANCEL, ak2.f301f.m242h("Cancelled"));
        enumMap.put(ng0.COMPRESSION_ERROR, ak2Var.m242h("Compression error"));
        enumMap.put(ng0.CONNECT_ERROR, ak2Var.m242h("Connect error"));
        enumMap.put(ng0.ENHANCE_YOUR_CALM, ak2.f306k.m242h("Enhance your calm"));
        enumMap.put(ng0.INADEQUATE_SECURITY, ak2.f304i.m242h("Inadequate security"));
        f14039U = Collections.unmodifiableMap(enumMap);
        f14040V = Logger.getLogger(wt1.class.getName());
        Logger logger = x01.f14169a;
        f14041W = sj0.m7294a("GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK", false);
        try {
            Class.forName("javax.net.ssl.X509ExtendedTrustManager").getMethod("checkServerTrusted", X509Certificate[].class, String.class, Socket.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    public wt1(mt1 mt1Var, InetSocketAddress inetSocketAddress, String str, C0490jc c0490jc, c31 c31Var, RunnableC0479j1 runnableC0479j1) {
        ae0 ae0Var = x01.f14186r;
        w21 w21Var = new w21();
        this.f14067f = new Random();
        Object obj = new Object();
        this.f14074m = obj;
        this.f14077p = new HashMap();
        this.f14048G = 0;
        this.f14049H = new LinkedList();
        this.f14058Q = new vt1();
        this.f14059R = new o71(this, 2);
        this.f14061T = 30000;
        wx0.m8388l(inetSocketAddress, "address");
        this.f14064c = inetSocketAddress;
        this.f14065d = str;
        this.f14081t = mt1Var.f8026n;
        this.f14069h = mt1Var.f8030r;
        Executor executor = mt1Var.f8020b;
        wx0.m8388l(executor, "executor");
        this.f14078q = executor;
        this.f14079r = new ze2(mt1Var.f8020b);
        ScheduledExecutorService scheduledExecutorService = mt1Var.f8022d;
        wx0.m8388l(scheduledExecutorService, "scheduledExecutorService");
        this.f14080s = scheduledExecutorService;
        this.f14076o = 3;
        this.f14044C = SocketFactory.getDefault();
        this.f14045D = mt1Var.f8024f;
        this.f14046E = lt1.f7447a;
        C1000wv c1000wv = mt1Var.f8025m;
        wx0.m8388l(c1000wv, "connectionSpec");
        this.f14050I = c1000wv;
        wx0.m8388l(ae0Var, "stopwatchFactory");
        this.f14068g = ae0Var;
        this.f14070i = w21Var;
        this.f14066e = "grpc-java-okhttp/1.84.0";
        this.f14060S = c31Var;
        this.f14055N = runnableC0479j1;
        this.f14056O = mt1Var.f8031s;
        dh1 dh1Var = mt1Var.f8023e;
        dh1Var.getClass();
        this.f14057P = new et2(dh1Var.f2999a);
        this.f14075n = j71.m4398a(wt1.class, inetSocketAddress.toString());
        C0490jc c0490jc2 = C0490jc.f6117b;
        ii3 ii3Var = ay0.f1042c;
        IdentityHashMap identityHashMap = new IdentityHashMap(c0490jc2.f6118a.size() + 1);
        identityHashMap.putAll(c0490jc2.f6118a);
        identityHashMap.put(ii3Var, c0490jc);
        this.f14084w = new C0490jc(identityHashMap);
        synchronized (obj) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m8329f(wt1 wt1Var, String str) {
        ng0 ng0Var = ng0.PROTOCOL_ERROR;
        wt1Var.m8343s(0, ng0Var, m8332w(ng0Var).m239b(str));
    }

    /* JADX INFO: renamed from: g */
    public static Socket m8330g(wt1 wt1Var, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws ck2 {
        Socket socket = null;
        try {
            InetAddress address = inetSocketAddress2.getAddress();
            SocketFactory socketFactory = wt1Var.f14044C;
            Socket socketCreateSocket = address != null ? socketFactory.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : socketFactory.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            int i = 1;
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(wt1Var.f14061T);
                ii2 ii2Var = new ii2(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                int i2 = 0;
                C0307ec c0307ec = new C0307ec(i2, ii2Var, new C0307ec(i, inputStream, ii2Var));
                ii2 ii2Var2 = new ii2(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                l42 l42Var = new l42(new C0271dc(i2, ii2Var2, new C0271dc(i, outputStream, ii2Var2)));
                ev1 ev1VarM8333h = wt1Var.m8333h(inetSocketAddress, str, str2);
                ja2 ja2Var = (ja2) ev1VarM8333h.f3683c;
                f31 f31Var = (f31) ev1VarM8333h.f3682b;
                Locale locale = Locale.US;
                l42Var.mo4958r("CONNECT " + f31Var.f3751a + ":" + f31Var.f3752b + " HTTP/1.1");
                l42Var.mo4958r("\r\n");
                String[] strArr = (String[]) ja2Var.f6097b;
                String[] strArr2 = (String[]) ja2Var.f6097b;
                int length = strArr.length / 2;
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = i3 * 2;
                    l42Var.mo4958r((i4 < 0 || i4 >= strArr2.length) ? null : strArr2[i4]);
                    l42Var.mo4958r(": ");
                    int i5 = i4 + 1;
                    l42Var.mo4958r((i5 < 0 || i5 >= strArr2.length) ? null : strArr2[i5]);
                    l42Var.mo4958r("\r\n");
                }
                l42Var.mo4958r("\r\n");
                l42Var.flush();
                d10 d10VarM2144f = d10.m2144f(m8331p(c0307ec));
                int i6 = d10VarM2144f.f2809b;
                while (!m8331p(c0307ec).equals("")) {
                }
                if (i6 >= 200 && i6 < 300) {
                    socketCreateSocket.setSoTimeout(0);
                    return socketCreateSocket;
                }
                C0802rj c0802rj = new C0802rj();
                try {
                    socketCreateSocket.shutdownOutput();
                    c0307ec.mo1095b(1024L, c0802rj);
                } catch (IOException e) {
                    c0802rj.m7028Q("Unable to read body: " + e.toString());
                }
                try {
                    socketCreateSocket.close();
                } catch (IOException unused) {
                }
                Locale locale2 = Locale.US;
                throw new ck2(ak2.f309n.m242h("Response returned from proxy was not successful (expected 2xx, got " + i6 + " " + ((String) d10VarM2144f.f2811d) + "). Response body:\n" + c0802rj.m7015D()));
            } catch (IOException e2) {
                e = e2;
                socket = socketCreateSocket;
                if (socket != null) {
                    x01.m8423b(socket);
                }
                throw new ck2(ak2.f309n.m242h("Failed trying to connect with proxy").m241g(e));
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m8331p(C0307ec c0307ec) throws EOFException {
        long j;
        C0802rj c0802rj = new C0802rj();
        do {
            long jMo1095b = c0307ec.mo1095b(1L, c0802rj);
            j = c0802rj.f11564b;
            if (jMo1095b == -1) {
                throw new EOFException("\\n not found: " + c0802rj.mo5217e(j).mo1438s());
            }
        } while (c0802rj.m7033x(j - 1) != 10);
        return c0802rj.mo5225n(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: w */
    public static ak2 m8332w(ng0 ng0Var) {
        ak2 ak2Var = (ak2) f14039U.get(ng0Var);
        if (ak2Var != null) {
            return ak2Var;
        }
        return ak2.f302g.m242h("Unknown http2 error code: " + ng0Var.f8458a);
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: a */
    public final void mo1057a(ak2 ak2Var) {
        m8342r(ak2Var);
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: b */
    public final Runnable mo1058b(ai1 ai1Var) {
        this.f14071j = (ph2) ai1Var;
        int i = 21;
        if (this.f14052K) {
            ma1 ma1Var = new ma1(new ja2(this, i), this.f14080s, this.f14053L, this.f14054M);
            this.f14051J = ma1Var;
            synchronized (ma1Var) {
            }
        }
        C0013ac c0013ac = new C0013ac(this.f14079r, this);
        w21 w21Var = this.f14070i;
        l42 l42Var = new l42(c0013ac);
        w21Var.getClass();
        C1054yb c1054yb = new C1054yb(c0013ac, new v21(l42Var));
        synchronized (this.f14074m) {
            jh0 jh0Var = new jh0(this, c1054yb);
            this.f14072k = jh0Var;
            this.f14073l = new rn1(this, jh0Var);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        this.f14079r.execute(new tt1(this, countDownLatch, cyclicBarrier, c0013ac, countDownLatch2));
        this.f14078q.execute(new io1(1, cyclicBarrier, countDownLatch2, false));
        try {
            m8341q();
            countDownLatch.countDown();
            this.f14079r.execute(new RunnableC0479j1(this, i));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    @Override // p000.h71
    /* JADX INFO: renamed from: c */
    public final j71 mo3090c() {
        return this.f14075n;
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: d */
    public final void mo1059d(ak2 ak2Var) {
        synchronized (this.f14074m) {
            try {
                if (this.f14085x != null) {
                    return;
                }
                this.f14085x = ak2Var;
                this.f14071j.m6493n(ak2Var, bh2.SUBCHANNEL_SHUTDOWN);
                m8346v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0653nr
    /* JADX INFO: renamed from: e */
    public final InterfaceC0469ir mo3091e(pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, ay0[] ay0VarArr) {
        rt1 rt1Var;
        wx0.m8388l(pn1Var, "method");
        wx0.m8388l(fn1Var, "headers");
        C0490jc c0490jc = this.f14084w;
        yj2 yj2Var = new yj2(ay0VarArr);
        for (ay0 ay0Var : ay0VarArr) {
            ay0Var.mo773S(c0490jc, fn1Var);
        }
        synchronized (this.f14074m) {
            rt1Var = new rt1(pn1Var, fn1Var, this.f14072k, this, this.f14073l, this.f14074m, this.f14081t, this.f14069h, this.f14065d, this.f14066e, yj2Var, this.f14057P, c0499jl);
        }
        return rt1Var;
    }

    @Override // p000.InterfaceC0889tv
    public final C0490jc getAttributes() {
        return this.f14084w;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x019c A[EDGE_INSN: B:106:0x019c->B:157:0x024a BREAK  A[LOOP:9: B:145:0x0228->B:156:0x0247], PHI: r16 r19
      0x019c: PHI (r16v3 ev1) = (r16v1 ev1), (r16v1 ev1), (r16v1 ev1), (r16v1 ev1), (r16v1 ev1), (r16v4 ev1) binds: [B:186:0x019c, B:231:0x019c, B:151:0x023a, B:233:0x019c, B:143:0x0225, B:105:0x019a] A[DONT_GENERATE, DONT_INLINE]
      0x019c: PHI (r19v3 java.lang.String) = 
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v6 java.lang.String)
     binds: [B:186:0x019c, B:231:0x019c, B:151:0x023a, B:233:0x019c, B:143:0x0225, B:105:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01af  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0205  */
    /* JADX WARN: Code duplicated, block: B:199:0x0098 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0158 A[EDGE_INSN: B:206:0x0158->B:92:0x0158 BREAK  A[LOOP:3: B:87:0x0142->B:91:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0144  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150 A[LOOP:3: B:87:0x0142->B:91:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x015c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final ev1 m8333h(InetSocketAddress inetSocketAddress, String str, String str2) {
        String strSubstring;
        String str3;
        ev1 ev1Var;
        String lowerCase;
        int i;
        int i2;
        InetAddress byAddress;
        byte[] address;
        int i3;
        int i4;
        int i5;
        int i6;
        C0802rj c0802rj;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iM2899a;
        int i13;
        e31 e31Var = new e31();
        e31Var.f3318d = -1;
        e31Var.f3316b = "https";
        String hostName = inetSocketAddress.getHostName();
        String str4 = "host == null";
        if (hostName == null) {
            pt1.m6581o("host == null");
            return null;
        }
        int length = hostName.length();
        int i14 = 0;
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strSubstring = hostName.substring(0, length);
                break;
            }
            if (hostName.charAt(iCharCount) == '%') {
                C0802rj c0802rj2 = new C0802rj();
                c0802rj2.m7027P(0, iCharCount, hostName);
                while (iCharCount < length) {
                    int iCodePointAt = hostName.codePointAt(iCharCount);
                    if (iCodePointAt != 37 || (i13 = iCharCount + 2) >= length) {
                        c0802rj2.m7029R(iCodePointAt);
                    } else {
                        int iM2899a2 = f31.m2899a(hostName.charAt(iCharCount + 1));
                        int iM2899a3 = f31.m2899a(hostName.charAt(i13));
                        if (iM2899a2 == -1 || iM2899a3 == -1) {
                            c0802rj2.m7029R(iCodePointAt);
                        } else {
                            c0802rj2.m7021J((iM2899a2 << 4) + iM2899a3);
                            iCharCount = i13;
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = c0802rj2.m7015D();
                break;
            }
            iCharCount++;
        }
        if (!strSubstring.startsWith("[") || !strSubstring.endsWith("]")) {
            str3 = "host == null";
            ev1Var = null;
            try {
                lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (i < lowerCase.length()) {
                        char cCharAt = lowerCase.charAt(i);
                        i = (cCharAt > 31 && cCharAt < 127 && " #%/:?@[\\]".indexOf(cCharAt) == -1) ? i + 1 : 0;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            lowerCase = ev1Var;
            break;
        }
        int length2 = strSubstring.length() - 1;
        int i15 = 16;
        byte[] bArr = new byte[16];
        int i16 = -1;
        int i17 = -1;
        int i18 = 0;
        int i19 = 1;
        ev1Var = null;
        while (true) {
            try {
                if (i19 < length2) {
                    if (i18 != i15) {
                        int i20 = i19 + 2;
                        if (i20 > length2 || !strSubstring.regionMatches(i19, "::", i14, 2)) {
                            if (i18 == 0) {
                                str3 = str4;
                                i10 = i19;
                                i11 = 0;
                                while (i10 < length2) {
                                    iM2899a = f31.m2899a(strSubstring.charAt(i10));
                                    if (iM2899a == -1) {
                                        break;
                                        break;
                                    }
                                    i11 = (i11 << 4) + iM2899a;
                                    i10++;
                                }
                                i12 = i10 - i19;
                                if (i12 == 0) {
                                }
                            } else if (strSubstring.regionMatches(i19, ":", i14, 1)) {
                                i19++;
                                str3 = str4;
                                i10 = i19;
                                i11 = 0;
                                while (i10 < length2) {
                                    iM2899a = f31.m2899a(strSubstring.charAt(i10));
                                    if (iM2899a == -1) {
                                        break;
                                    }
                                    i11 = (i11 << 4) + iM2899a;
                                    i10++;
                                }
                                i12 = i10 - i19;
                                if (i12 == 0 && i12 <= 4) {
                                    int i21 = i18 + 1;
                                    bArr[i18] = (byte) ((i11 >>> 8) & 255);
                                    i18 += 2;
                                    bArr[i21] = (byte) (i11 & 255);
                                    i17 = i19;
                                    i14 = 0;
                                    i15 = 16;
                                    i19 = i10;
                                    str4 = str3;
                                }
                            } else if (strSubstring.regionMatches(i19, ".", i14, 1)) {
                                int i22 = i18 - 2;
                                int i23 = i22;
                                int i24 = i17;
                                while (true) {
                                    if (i24 < length2) {
                                        if (i23 != 16) {
                                            if (i23 != i22) {
                                                if (strSubstring.charAt(i24) == '.') {
                                                    i24++;
                                                }
                                            }
                                            int i25 = i24;
                                            int i26 = 0;
                                            while (true) {
                                                int i27 = i22;
                                                if (i25 < length2) {
                                                    char cCharAt2 = strSubstring.charAt(i25);
                                                    str3 = str4;
                                                    if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                                                        if ((i26 != 0 || i24 == i25) && (i26 = ((i26 * 10) + cCharAt2) - 48) <= 255) {
                                                            i25++;
                                                            i22 = i27;
                                                            str4 = str3;
                                                        }
                                                    }
                                                } else {
                                                    str3 = str4;
                                                }
                                                if (i25 - i24 != 0) {
                                                    bArr[i23] = (byte) i26;
                                                    i23++;
                                                    i24 = i25;
                                                    i22 = i27;
                                                    str4 = str3;
                                                }
                                            }
                                        }
                                        str3 = str4;
                                    } else {
                                        str3 = str4;
                                        if (i23 == i18 + 2) {
                                            i18 += 2;
                                            i2 = 16;
                                        }
                                        if (byAddress == null) {
                                            lowerCase = ev1Var;
                                            break;
                                        }
                                        address = byAddress.getAddress();
                                        i3 = 16;
                                        if (address.length != 16) {
                                            throw new AssertionError();
                                        }
                                        i4 = 0;
                                        i5 = -1;
                                        i6 = 0;
                                        while (i4 < address.length) {
                                            i8 = i4;
                                            while (i8 < i3 && address[i8] == 0 && address[i8 + 1] == 0) {
                                                i8 += 2;
                                                i3 = 16;
                                            }
                                            i9 = i8 - i4;
                                            if (i9 > i6) {
                                                i5 = i4;
                                                i6 = i9;
                                            }
                                            i4 = i8 + 2;
                                            i3 = 16;
                                        }
                                        c0802rj = new C0802rj();
                                        i7 = 0;
                                        while (i7 < address.length) {
                                            if (i7 == i5) {
                                                c0802rj.m7021J(58);
                                                i7 += i6;
                                                if (i7 == 16) {
                                                    c0802rj.m7021J(58);
                                                }
                                            } else {
                                                if (i7 > 0) {
                                                    c0802rj.m7021J(58);
                                                }
                                                c0802rj.m7023L(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                                                i7 += 2;
                                            }
                                        }
                                        lowerCase = c0802rj.m7015D();
                                    }
                                }
                            }
                        } else if (i16 == -1) {
                            i18 += 2;
                            str3 = str4;
                            if (i20 == length2) {
                                i16 = i18;
                                i2 = 16;
                            } else {
                                i19 = i20;
                                i16 = i18;
                                i10 = i19;
                                i11 = 0;
                                while (i10 < length2) {
                                    iM2899a = f31.m2899a(strSubstring.charAt(i10));
                                    if (iM2899a == -1) {
                                        break;
                                        break;
                                    }
                                    i11 = (i11 << 4) + iM2899a;
                                    i10++;
                                }
                                i12 = i10 - i19;
                                if (i12 == 0) {
                                }
                            }
                        }
                        byAddress = null;
                        if (byAddress == null) {
                            lowerCase = ev1Var;
                            break;
                        }
                        address = byAddress.getAddress();
                        i3 = 16;
                        if (address.length != 16) {
                            throw new AssertionError();
                        }
                        i4 = 0;
                        i5 = -1;
                        i6 = 0;
                        while (i4 < address.length) {
                            i8 = i4;
                            while (i8 < i3) {
                                i8 += 2;
                                i3 = 16;
                            }
                            i9 = i8 - i4;
                            if (i9 > i6) {
                                i5 = i4;
                                i6 = i9;
                            }
                            i4 = i8 + 2;
                            i3 = 16;
                        }
                        c0802rj = new C0802rj();
                        i7 = 0;
                        while (i7 < address.length) {
                            if (i7 == i5) {
                                c0802rj.m7021J(58);
                                i7 += i6;
                                if (i7 == 16) {
                                    c0802rj.m7021J(58);
                                }
                            } else {
                                if (i7 > 0) {
                                    c0802rj.m7021J(58);
                                }
                                c0802rj.m7023L(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                                i7 += 2;
                            }
                        }
                        lowerCase = c0802rj.m7015D();
                    }
                    str3 = str4;
                    byAddress = null;
                    if (byAddress == null) {
                        lowerCase = ev1Var;
                        break;
                    }
                    address = byAddress.getAddress();
                    i3 = 16;
                    if (address.length != 16) {
                        throw new AssertionError();
                    }
                    i4 = 0;
                    i5 = -1;
                    i6 = 0;
                    while (i4 < address.length) {
                        i8 = i4;
                        while (i8 < i3) {
                            i8 += 2;
                            i3 = 16;
                        }
                        i9 = i8 - i4;
                        if (i9 > i6) {
                            i5 = i4;
                            i6 = i9;
                        }
                        i4 = i8 + 2;
                        i3 = 16;
                    }
                    c0802rj = new C0802rj();
                    i7 = 0;
                    while (i7 < address.length) {
                        if (i7 == i5) {
                            c0802rj.m7021J(58);
                            i7 += i6;
                            if (i7 == 16) {
                                c0802rj.m7021J(58);
                            }
                        } else {
                            if (i7 > 0) {
                                c0802rj.m7021J(58);
                            }
                            c0802rj.m7023L(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                            i7 += 2;
                        }
                    }
                    lowerCase = c0802rj.m7015D();
                } else {
                    str3 = str4;
                    i2 = i15;
                }
                if (i18 != i2) {
                    if (i16 == -1) {
                        byAddress = null;
                    } else {
                        int i28 = i18 - i16;
                        System.arraycopy(bArr, i16, bArr, 16 - i28, i28);
                        Arrays.fill(bArr, i16, (16 - i18) + i16, (byte) 0);
                    }
                    if (byAddress == null) {
                        lowerCase = ev1Var;
                        break;
                    }
                    address = byAddress.getAddress();
                    i3 = 16;
                    if (address.length != 16) {
                        throw new AssertionError();
                    }
                    i4 = 0;
                    i5 = -1;
                    i6 = 0;
                    while (i4 < address.length) {
                        i8 = i4;
                        while (i8 < i3) {
                            i8 += 2;
                            i3 = 16;
                        }
                        i9 = i8 - i4;
                        if (i9 > i6) {
                            i5 = i4;
                            i6 = i9;
                        }
                        i4 = i8 + 2;
                        i3 = 16;
                    }
                    c0802rj = new C0802rj();
                    i7 = 0;
                    while (i7 < address.length) {
                        if (i7 == i5) {
                            c0802rj.m7021J(58);
                            i7 += i6;
                            if (i7 == 16) {
                                c0802rj.m7021J(58);
                            }
                        } else {
                            if (i7 > 0) {
                                c0802rj.m7021J(58);
                            }
                            c0802rj.m7023L(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                            i7 += 2;
                        }
                    }
                    lowerCase = c0802rj.m7015D();
                }
                byAddress = InetAddress.getByAddress(bArr);
                if (byAddress == null) {
                    lowerCase = ev1Var;
                    break;
                }
                address = byAddress.getAddress();
                i3 = 16;
                if (address.length != 16) {
                    throw new AssertionError();
                }
                i4 = 0;
                i5 = -1;
                i6 = 0;
                while (i4 < address.length) {
                    i8 = i4;
                    while (i8 < i3) {
                        i8 += 2;
                        i3 = 16;
                    }
                    i9 = i8 - i4;
                    if (i9 > i6) {
                        i5 = i4;
                        i6 = i9;
                    }
                    i4 = i8 + 2;
                    i3 = 16;
                }
                c0802rj = new C0802rj();
                i7 = 0;
                while (i7 < address.length) {
                    if (i7 == i5) {
                        c0802rj.m7021J(58);
                        i7 += i6;
                        if (i7 == 16) {
                            c0802rj.m7021J(58);
                        }
                    } else {
                        if (i7 > 0) {
                            c0802rj.m7021J(58);
                        }
                        c0802rj.m7023L(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                        i7 += 2;
                    }
                }
                lowerCase = c0802rj.m7015D();
            } catch (UnknownHostException unused2) {
                throw new AssertionError();
            }
        }
        if (lowerCase == 0) {
            pt1.m6581o("unexpected host: ".concat(hostName));
            return ev1Var;
        }
        e31Var.f3317c = lowerCase;
        int port = inetSocketAddress.getPort();
        if (port <= 0 || port > 65535) {
            pt1.m6581o(hl0.m3740e(port, "unexpected port: "));
            return ev1Var;
        }
        e31Var.f3318d = port;
        if (e31Var.f3317c == null) {
            C0933v1.m7860g(str3);
            return ev1Var;
        }
        f31 f31Var = new f31(e31Var);
        ev1 ev1Var2 = new ev1(9, false);
        ev1Var2.f3683c = new p11(0);
        ev1Var2.f3682b = f31Var;
        ev1Var2.m2853z("Host", f31Var.f3751a + ":" + f31Var.f3752b);
        ev1Var2.m2853z("User-Agent", this.f14066e);
        if (str != null && str2 != null) {
            try {
                byte[] bytes = (str + ":" + str2).getBytes("ISO-8859-1");
                C0110cl c0110cl = C0110cl.f1730d;
                ev1Var2.m2853z("Proxy-Authorization", "Basic " + po2.m6536H(bytes).mo1434a());
            } catch (UnsupportedEncodingException unused3) {
                throw new AssertionError();
            }
        }
        if (((f31) ev1Var2.f3682b) != null) {
            return new ev1(ev1Var2);
        }
        C0933v1.m7860g("url == null");
        return ev1Var;
    }

    /* JADX INFO: renamed from: i */
    public final void m8334i(int i, ak2 ak2Var, EnumC0505jr enumC0505jr, boolean z, ng0 ng0Var, fn1 fn1Var) {
        synchronized (this.f14074m) {
            try {
                rt1 rt1Var = (rt1) this.f14077p.remove(Integer.valueOf(i));
                if (rt1Var != null) {
                    if (ng0Var != null) {
                        this.f14072k.m4480x(i, ng0.CANCEL);
                    }
                    if (ak2Var != null) {
                        qt1 qt1Var = rt1Var.f11674m;
                        if (fn1Var == null) {
                            fn1Var = new fn1();
                        }
                        qt1Var.m6853m(ak2Var, enumC0505jr, z, fn1Var);
                    }
                    if (!m8344t()) {
                        m8346v();
                    }
                    m8339n(rt1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final cv1[] m8335j() {
        cv1[] cv1VarArr;
        cv1 cv1Var;
        synchronized (this.f14074m) {
            cv1VarArr = new cv1[this.f14077p.size()];
            Iterator it = this.f14077p.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                qt1 qt1Var = ((rt1) it.next()).f11674m;
                synchronized (qt1Var.f11164w) {
                    cv1Var = qt1Var.f11139J;
                }
                cv1VarArr[i] = cv1Var;
                i = i2;
            }
        }
        return cv1VarArr;
    }

    /* JADX INFO: renamed from: k */
    public final int m8336k() {
        URI uriM8422a = x01.m8422a(this.f14065d);
        return uriM8422a.getPort() != -1 ? uriM8422a.getPort() : this.f14064c.getPort();
    }

    /* JADX INFO: renamed from: l */
    public final ak2 m8337l() {
        synchronized (this.f14074m) {
            try {
                ak2 ak2Var = this.f14085x;
                if (ak2Var != null) {
                    return ak2Var;
                }
                return ak2.f309n.m242h("Connection closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000c  */
    /* JADX INFO: renamed from: m */
    public final boolean m8338m(int i) {
        boolean z;
        synchronized (this.f14074m) {
            if (i < this.f14076o) {
                z = true;
                if ((i & 1) != 1) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: n */
    public final void m8339n(rt1 rt1Var) {
        if (this.f14043B && this.f14049H.isEmpty() && this.f14077p.isEmpty()) {
            this.f14043B = false;
            ma1 ma1Var = this.f14051J;
            if (ma1Var != null) {
                synchronized (ma1Var) {
                    int i = ma1Var.f7674d;
                    if (i == 2 || i == 3) {
                        ma1Var.f7674d = 1;
                    }
                    if (ma1Var.f7674d == 4) {
                        ma1Var.f7674d = 5;
                    }
                }
            }
        }
        if (rt1Var.f10610d) {
            this.f14059R.m5866r(rt1Var, false);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m8340o(Exception exc) {
        m8343s(0, ng0.INTERNAL_ERROR, ak2.f309n.m241g(exc));
    }

    /* JADX INFO: renamed from: q */
    public final void m8341q() {
        synchronized (this.f14074m) {
            try {
                jh0 jh0Var = this.f14072k;
                jh0Var.getClass();
                try {
                    jh0Var.f6182b.m8794g();
                } catch (IOException e) {
                    jh0Var.f6181a.m8340o(e);
                }
                C0955vn c0955vn = new C0955vn(1);
                c0955vn.m8016i(7, this.f14069h);
                jh0 jh0Var2 = this.f14072k;
                jh0Var2.f6183c.m7511L(2, c0955vn);
                try {
                    jh0Var2.f6182b.m8798z(c0955vn);
                } catch (IOException e2) {
                    jh0Var2.f6181a.m8340o(e2);
                }
                int i = this.f14069h;
                if (i > 65535) {
                    this.f14072k.m4481y(0, i - 65535);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m8342r(ak2 ak2Var) {
        mo1059d(ak2Var);
        synchronized (this.f14074m) {
            try {
                Iterator it = this.f14077p.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((rt1) entry.getValue()).f11674m.m6854n(ak2Var, false, new fn1());
                    m8339n((rt1) entry.getValue());
                }
                for (rt1 rt1Var : this.f14049H) {
                    rt1Var.f11674m.m6853m(ak2Var, EnumC0505jr.f6375d, true, new fn1());
                    m8339n(rt1Var);
                }
                this.f14049H.clear();
                m8346v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m8343s(int i, ng0 ng0Var, ak2 ak2Var) {
        w01 w01Var;
        synchronized (this.f14074m) {
            try {
                if (this.f14085x == null) {
                    this.f14085x = ak2Var;
                    if (ng0Var == null) {
                        w01Var = w01.f13663c;
                    } else {
                        long j = ng0Var.f8458a;
                        w01[] w01VarArr = w01.f13665e;
                        w01Var = (j >= ((long) w01VarArr.length) || j < 0) ? null : w01VarArr[(int) j];
                    }
                    this.f14071j.m6493n(ak2Var, new sy0(w01Var));
                }
                if (ng0Var != null && !this.f14086y) {
                    this.f14086y = true;
                    this.f14072k.m4478g(ng0Var, new byte[0]);
                }
                Iterator it = this.f14077p.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i) {
                        it.remove();
                        ((rt1) entry.getValue()).f11674m.m6853m(ak2Var, EnumC0505jr.f6373b, false, new fn1());
                        m8339n((rt1) entry.getValue());
                    }
                }
                for (rt1 rt1Var : this.f14049H) {
                    rt1Var.f11674m.m6853m(ak2Var, EnumC0505jr.f6375d, true, new fn1());
                    m8339n(rt1Var);
                }
                this.f14049H.clear();
                m8346v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m8344t() {
        boolean z = false;
        while (true) {
            LinkedList linkedList = this.f14049H;
            if (linkedList.isEmpty() || this.f14077p.size() >= this.f14048G) {
                break;
            }
            m8345u((rt1) linkedList.poll());
            z = true;
        }
        return z;
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8761f("logId", this.f14075n.f6053c);
        y90VarM8980u.m8760d(this.f14064c, "address");
        return y90VarM8980u.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m8345u(rt1 rt1Var) {
        wx0.m8393q("StreamId already assigned", rt1Var.f11674m.f11140K == -1);
        this.f14077p.put(Integer.valueOf(this.f14076o), rt1Var);
        if (!this.f14043B) {
            this.f14043B = true;
            ma1 ma1Var = this.f14051J;
            if (ma1Var != null) {
                ma1Var.m5282b();
            }
        }
        if (rt1Var.f10610d) {
            this.f14059R.m5866r(rt1Var, true);
        }
        qt1 qt1Var = rt1Var.f11674m;
        int i = this.f14076o;
        wx0.m8391o(i, "the stream has been started with id %s", qt1Var.f11140K == -1);
        qt1Var.f11140K = i;
        rn1 rn1Var = qt1Var.f11135F;
        qt1Var.f11139J = new cv1(rn1Var, i, rn1Var.f11606b, qt1Var);
        qt1 qt1Var2 = qt1Var.f11141L.f11674m;
        if (qt1Var2.f11152k == null) {
            throw new IllegalStateException();
        }
        synchronized (qt1Var2.f11143b) {
            wx0.m8393q("Already allocated", !qt1Var2.f11147f);
            qt1Var2.f11147f = true;
        }
        qt1Var2.m6850j();
        et2 et2Var = qt1Var2.f11144c;
        et2Var.getClass();
        et2Var.f3673a.mo7987p();
        if (qt1Var.f11137H) {
            jh0 jh0Var = qt1Var.f11134E;
            boolean z = qt1Var.f11141L.f11677p;
            int i2 = qt1Var.f11140K;
            ArrayList arrayList = qt1Var.f11165x;
            jh0Var.getClass();
            try {
                v21 v21Var = jh0Var.f6182b.f14820a;
                synchronized (v21Var) {
                    if (v21Var.f13122e) {
                        throw new IOException("closed");
                    }
                    v21Var.m7874g(i2, arrayList, z);
                }
            } catch (IOException e) {
                jh0Var.f6181a.m8340o(e);
            }
            for (ay0 ay0Var : qt1Var.f11141L.f11672k.f15005a) {
                ay0Var.mo764G();
            }
            qt1Var.f11165x = null;
            C0802rj c0802rj = qt1Var.f11166y;
            if (c0802rj.f11564b > 0) {
                qt1Var.f11135F.m7063a(qt1Var.f11167z, qt1Var.f11139J, c0802rj, qt1Var.f11130A);
            }
            qt1Var.f11137H = false;
        }
        on1 on1Var = (on1) rt1Var.f11670i.f10394c;
        if ((on1Var != on1.f9877a && on1Var != on1.f9878b) || rt1Var.f11677p) {
            this.f14072k.flush();
        }
        int i3 = this.f14076o;
        if (i3 < 2147483645) {
            this.f14076o = i3 + 2;
        } else {
            this.f14076o = Integer.MAX_VALUE;
            m8343s(Integer.MAX_VALUE, ng0.NO_ERROR, ak2.f309n.m242h("Stream ids exhausted"));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m8346v() {
        if (this.f14085x == null || !this.f14077p.isEmpty() || !this.f14049H.isEmpty() || this.f14042A) {
            return;
        }
        this.f14042A = true;
        ma1 ma1Var = this.f14051J;
        if (ma1Var != null) {
            synchronized (ma1Var) {
                try {
                    if (ma1Var.f7674d != 6) {
                        ma1Var.f7674d = 6;
                        ScheduledFuture scheduledFuture = ma1Var.f7675e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledFuture scheduledFuture2 = ma1Var.f7676f;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            ma1Var.f7676f = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b31 b31Var = this.f14087z;
        if (b31Var != null) {
            ak2 ak2VarM8337l = m8337l();
            synchronized (b31Var) {
                try {
                    if (!b31Var.f1132d) {
                        b31Var.f1132d = true;
                        b31Var.f1133e = ak2VarM8337l;
                        LinkedHashMap linkedHashMap = b31Var.f1131c;
                        b31Var.f1131c = null;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            try {
                                ((Executor) entry.getValue()).execute(new a31((la1) entry.getKey(), ak2VarM8337l));
                            } catch (Throwable th2) {
                                b31.f1128g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            this.f14087z = null;
        }
        if (!this.f14086y) {
            this.f14086y = true;
            this.f14072k.m4478g(ng0.NO_ERROR, new byte[0]);
        }
        this.f14072k.close();
    }
}
