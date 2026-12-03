package p000;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class qt1 {

    /* JADX INFO: renamed from: M */
    public static final dn1 f11129M = l71.m4984a(":status", new vg3(26));

    /* JADX INFO: renamed from: A */
    public boolean f11130A;

    /* JADX INFO: renamed from: B */
    public boolean f11131B;

    /* JADX INFO: renamed from: C */
    public int f11132C;

    /* JADX INFO: renamed from: D */
    public int f11133D;

    /* JADX INFO: renamed from: E */
    public final jh0 f11134E;

    /* JADX INFO: renamed from: F */
    public final rn1 f11135F;

    /* JADX INFO: renamed from: G */
    public final wt1 f11136G;

    /* JADX INFO: renamed from: H */
    public boolean f11137H;

    /* JADX INFO: renamed from: I */
    public final po2 f11138I;

    /* JADX INFO: renamed from: J */
    public cv1 f11139J;

    /* JADX INFO: renamed from: K */
    public int f11140K;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ rt1 f11141L;

    /* JADX INFO: renamed from: a */
    public cm1 f11142a;

    /* JADX INFO: renamed from: b */
    public final Object f11143b;

    /* JADX INFO: renamed from: c */
    public final et2 f11144c;

    /* JADX INFO: renamed from: d */
    public final cm1 f11145d;

    /* JADX INFO: renamed from: e */
    public int f11146e;

    /* JADX INFO: renamed from: f */
    public boolean f11147f;

    /* JADX INFO: renamed from: g */
    public boolean f11148g;

    /* JADX INFO: renamed from: h */
    public final int f11149h;

    /* JADX INFO: renamed from: i */
    public final yj2 f11150i;

    /* JADX INFO: renamed from: j */
    public boolean f11151j;

    /* JADX INFO: renamed from: k */
    public InterfaceC0542kr f11152k;

    /* JADX INFO: renamed from: l */
    public n40 f11153l;

    /* JADX INFO: renamed from: m */
    public boolean f11154m;

    /* JADX INFO: renamed from: n */
    public RunnableC0707p f11155n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f11156o;

    /* JADX INFO: renamed from: p */
    public boolean f11157p;

    /* JADX INFO: renamed from: q */
    public boolean f11158q;

    /* JADX INFO: renamed from: r */
    public ak2 f11159r;

    /* JADX INFO: renamed from: s */
    public fn1 f11160s;

    /* JADX INFO: renamed from: t */
    public Charset f11161t;

    /* JADX INFO: renamed from: u */
    public boolean f11162u;

    /* JADX INFO: renamed from: v */
    public final int f11163v;

    /* JADX INFO: renamed from: w */
    public final Object f11164w;

    /* JADX INFO: renamed from: x */
    public ArrayList f11165x;

    /* JADX INFO: renamed from: y */
    public final C0802rj f11166y;

    /* JADX INFO: renamed from: z */
    public boolean f11167z;

    public qt1(rt1 rt1Var, int i, yj2 yj2Var, Object obj, jh0 jh0Var, rn1 rn1Var, wt1 wt1Var, int i2, C0499jl c0499jl) {
        this.f11141L = rt1Var;
        et2 et2Var = rt1Var.f10608b;
        this.f11143b = new Object();
        wx0.m8388l(et2Var, "transportTracer");
        this.f11144c = et2Var;
        cm1 cm1Var = new cm1(this, i, yj2Var, et2Var);
        this.f11145d = cm1Var;
        this.f11142a = cm1Var;
        this.f11149h = 32768;
        this.f11153l = n40.f8201d;
        this.f11154m = false;
        this.f11150i = yj2Var;
        c0499jl.getClass();
        this.f11161t = StandardCharsets.UTF_8;
        this.f11166y = new C0802rj();
        this.f11167z = false;
        this.f11130A = false;
        this.f11131B = false;
        this.f11137H = true;
        this.f11140K = -1;
        wx0.m8388l(obj, "lock");
        this.f11164w = obj;
        this.f11134E = jh0Var;
        this.f11135F = rn1Var;
        this.f11136G = wt1Var;
        this.f11132C = i2;
        this.f11133D = i2;
        this.f11163v = i2;
        pw1.f10539a.getClass();
        this.f11138I = g41.f4357a;
    }

    /* JADX INFO: renamed from: a */
    public static void m6840a(qt1 qt1Var, fn1 fn1Var, String str) {
        ak2 ak2Var;
        rt1 rt1Var = qt1Var.f11141L;
        String str2 = rt1Var.f11673l;
        qt1 qt1Var2 = rt1Var.f11674m;
        String str3 = rt1Var.f11671j;
        boolean z = rt1Var.f11677p;
        wt1 wt1Var = qt1Var.f11136G;
        boolean z2 = wt1Var.f14045D == null;
        o11 o11Var = q11.f10625a;
        wx0.m8388l(fn1Var, "headers");
        wx0.m8388l(str2, "authority");
        fn1Var.m3106a(x01.f14177i);
        fn1Var.m3106a(x01.f14178j);
        an1 an1Var = x01.f14179k;
        fn1Var.m3106a(an1Var);
        ArrayList arrayList = new ArrayList(fn1Var.f4072b + 7);
        if (z2) {
            arrayList.add(q11.f10626b);
        } else {
            arrayList.add(q11.f10625a);
        }
        if (z) {
            arrayList.add(q11.f10628d);
        } else {
            arrayList.add(q11.f10627c);
        }
        arrayList.add(new o11(o11.f8812h, str2));
        arrayList.add(new o11(o11.f8810f, str));
        arrayList.add(new o11(an1Var.f1767a, str3));
        arrayList.add(q11.f10629e);
        arrayList.add(q11.f10630f);
        Logger logger = ct2.f2564a;
        Charset charset = l71.f7095a;
        int i = fn1Var.f4072b * 2;
        byte[][] bArr = new byte[i][];
        Object[] objArr = fn1Var.f4071a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i);
        } else {
            for (int i2 = 0; i2 < fn1Var.f4072b; i2++) {
                int i3 = i2 * 2;
                bArr[i3] = fn1Var.m3110e(i2);
                int i4 = i3 + 1;
                Object obj = fn1Var.f4071a[i4];
                if (!(obj instanceof byte[])) {
                    li2.m5077r(obj);
                    throw null;
                }
                bArr[i4] = (byte[]) obj;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6 += 2) {
            byte[] bArr2 = bArr[i6];
            byte[] bArr3 = bArr[i6 + 1];
            if (ct2.m1892a(bArr2, ct2.f2565b)) {
                bArr[i5] = bArr2;
                bArr[i5 + 1] = l71.f7096b.m5334c(bArr3).getBytes(StandardCharsets.US_ASCII);
            } else {
                int length = bArr3.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        bArr[i5] = bArr2;
                        bArr[i5 + 1] = bArr3;
                    } else {
                        byte b = bArr3[i7];
                        if (b < 32 || b > 126) {
                            String str4 = new String(bArr2, StandardCharsets.US_ASCII);
                            Logger logger2 = ct2.f2564a;
                            StringBuilder sbM5073n = li2.m5073n("Metadata key=", str4, ", value=");
                            sbM5073n.append(Arrays.toString(bArr3));
                            sbM5073n.append(" contains invalid ASCII characters");
                            logger2.warning(sbM5073n.toString());
                        } else {
                            i7++;
                        }
                    }
                }
            }
            i5 += 2;
        }
        if (i5 != i) {
            bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i5);
        }
        for (int i8 = 0; i8 < bArr.length; i8 += 2) {
            byte[] bArr4 = bArr[i8];
            C0110cl c0110cl = C0110cl.f1730d;
            C0110cl c0110clM6536H = po2.m6536H(bArr4);
            byte[] bArr5 = c0110clM6536H.f1731a;
            if (bArr5.length != 0 && bArr5[0] != 58) {
                arrayList.add(new o11(c0110clM6536H, po2.m6536H(bArr[i8 + 1])));
            }
        }
        qt1Var.f11165x = arrayList;
        String str5 = rt1Var.f11673l;
        boolean z3 = wt1.f14041W;
        vt1 vt1Var = wt1Var.f14058Q;
        ak2 ak2Var2 = wt1Var.f14085x;
        if (ak2Var2 != null) {
            qt1Var2.m6853m(ak2Var2, EnumC0505jr.f6375d, true, new fn1());
            return;
        }
        if ((wt1Var.f14047F instanceof SSLSocket) && !str5.equals(wt1Var.f14065d)) {
            if (vt1Var.containsKey(str5)) {
                ak2Var = (ak2) vt1Var.get(str5);
            } else {
                ak2 ak2VarM242h = wt1Var.f14046E.verify(str5, ((SSLSocket) wt1Var.f14047F).getSession()) ? ak2.f300e : ak2.f309n.m242h("HostNameVerifier verification failed for authority '" + str5 + "'");
                if (!ak2VarM242h.m240f() && !z3) {
                    wt1.f14040V.log(Level.WARNING, "HostNameVerifier verification failed for authority '" + str5 + "'. This will be an error in the future.");
                }
                if (ak2VarM242h.m240f()) {
                    ak2VarM242h = ak2.f309n.m242h("Could not verify authority '" + str5 + "' for the rpc with no X509TrustManager available");
                }
                vt1Var.put(str5, ak2VarM242h);
                ak2Var = ak2VarM242h;
            }
            if (!ak2Var.m240f() && z3) {
                qt1Var2.m6853m(ak2Var, EnumC0505jr.f6372a, true, new fn1());
                return;
            }
        }
        if (wt1Var.f14077p.size() < wt1Var.f14048G) {
            wt1Var.m8345u(rt1Var);
            return;
        }
        wt1Var.f14049H.add(rt1Var);
        if (!wt1Var.f14043B) {
            wt1Var.f14043B = true;
            ma1 ma1Var = wt1Var.f14051J;
            if (ma1Var != null) {
                ma1Var.m5282b();
            }
        }
        if (rt1Var.f10610d) {
            wt1Var.f14059R.m5866r(rt1Var, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6841b(qt1 qt1Var, C0802rj c0802rj, boolean z, boolean z2) {
        if (qt1Var.f11131B) {
            return;
        }
        if (!qt1Var.f11137H) {
            wx0.m8393q("streamId should be set", qt1Var.f11140K != -1);
            qt1Var.f11135F.m7063a(z, qt1Var.f11139J, c0802rj, z2);
        } else {
            qt1Var.f11166y.mo142m((int) c0802rj.f11564b, c0802rj);
            qt1Var.f11167z |= z;
            qt1Var.f11130A |= z2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Charset m6842g(fn1 fn1Var) {
        String str = (String) fn1Var.m3108c(x01.f14177i);
        if (str != null) {
            String[] strArrSplit = str.split("charset=", 2);
            try {
                return Charset.forName(strArrSplit[strArrSplit.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return StandardCharsets.UTF_8;
    }

    /* JADX INFO: renamed from: o */
    public static ak2 m6843o(fn1 fn1Var) {
        char cCharAt;
        Integer num = (Integer) fn1Var.m3108c(f11129M);
        if (num == null) {
            return ak2.f308m.m242h("Missing HTTP status code");
        }
        String str = (String) fn1Var.m3108c(x01.f14177i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';')) {
                return null;
            }
        }
        ak2 ak2VarM8427f = x01.m8427f(num.intValue());
        return str == null ? ak2VarM8427f.m239b("missing content-type in response headers") : ak2VarM8427f.m239b("invalid content-type: ".concat(str));
    }

    /* JADX INFO: renamed from: c */
    public final void m6844c(int i) {
        int i2 = this.f11133D - i;
        this.f11133D = i2;
        float f = i2;
        int i3 = this.f11163v;
        if (f <= i3 * 0.5f) {
            int i4 = i3 - i2;
            this.f11132C += i4;
            this.f11133D = i2 + i4;
            this.f11134E.m4481y(this.f11140K, i4);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6845d(ak2 ak2Var, boolean z, fn1 fn1Var) {
        if (this.f11131B) {
            return;
        }
        this.f11131B = true;
        boolean z2 = this.f11137H;
        wt1 wt1Var = this.f11136G;
        if (!z2) {
            wt1Var.m8334i(this.f11140K, ak2Var, EnumC0505jr.f6372a, z, ng0.CANCEL, fn1Var);
            return;
        }
        LinkedList linkedList = wt1Var.f14049H;
        rt1 rt1Var = this.f11141L;
        linkedList.remove(rt1Var);
        wt1Var.m8339n(rt1Var);
        this.f11165x = null;
        this.f11166y.m7030f();
        this.f11137H = false;
        if (fn1Var == null) {
            fn1Var = new fn1();
        }
        m6854n(ak2Var, true, fn1Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m6846e(ak2 ak2Var, EnumC0505jr enumC0505jr, fn1 fn1Var) {
        if (this.f11151j) {
            return;
        }
        this.f11151j = true;
        yj2 yj2Var = this.f11150i;
        if (yj2Var.f15006b.compareAndSet(false, true)) {
            for (ay0 ay0Var : yj2Var.f15005a) {
                ay0Var.mo772R(ak2Var);
            }
        }
        if (this.f11144c != null) {
            ak2Var.m240f();
        }
        this.f11152k.mo2837j(ak2Var, enumC0505jr, fn1Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m6847f(Throwable th) {
        m6845d(ak2.m237e(th), true, new fn1());
    }

    /* JADX INFO: renamed from: h */
    public final void m6848h(fn1 fn1Var) {
        po2 po2Var = po2.f10419b;
        wx0.m8393q("Received headers on closed stream", !this.f11157p);
        for (ay0 ay0Var : this.f11150i.f15005a) {
            ay0Var.mo781r(fn1Var);
        }
        String str = (String) fn1Var.m3108c(x01.f14172d);
        if (str != null) {
            m40 m40Var = (m40) this.f11153l.f8202a.get(str);
            InterfaceC0959vr interfaceC0959vr = m40Var != null ? m40Var.f7616a : null;
            if (interfaceC0959vr == null) {
                m6847f(ak2.f308m.m242h("Can't find decompressor for ".concat(str)).m238a());
                return;
            } else if (interfaceC0959vr != po2Var) {
                cm1 cm1Var = this.f11142a;
                cm1Var.getClass();
                wx0.m8393q("Already set full stream decompressor", true);
                cm1Var.f1742e = interfaceC0959vr;
            }
        }
        this.f11152k.mo2833e(fn1Var);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6849i() {
        boolean z;
        synchronized (this.f11143b) {
            try {
                z = this.f11147f && this.f11146e < this.f11149h && !this.f11148g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    public final void m6850j() {
        boolean zM6849i;
        synchronized (this.f11143b) {
            try {
                zM6849i = m6849i();
                if (!zM6849i) {
                    Logger logger = AbstractC0664o1.f8807a;
                    Level level = Level.FINEST;
                    if (logger.isLoggable(level)) {
                        logger.log(level, "Stream not ready so skip notifying listener.\ndetails: allocated/deallocated:{0}/{3}, sent queued: {1}, ready thresh: {2}", new Object[]{Boolean.valueOf(this.f11147f), Integer.valueOf(this.f11146e), Integer.valueOf(this.f11149h), Boolean.valueOf(this.f11148g)});
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM6849i) {
            this.f11152k.mo2832d();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6851k(int i, C0802rj c0802rj, boolean z) throws Throwable {
        Throwable th;
        long j = c0802rj.f11564b;
        int i2 = this.f11132C - (((int) j) + i);
        this.f11132C = i2;
        this.f11133D -= i;
        if (i2 < 0) {
            this.f11134E.m4480x(this.f11140K, ng0.FLOW_CONTROL_ERROR);
            this.f11136G.m8334i(this.f11140K, ak2.f308m.m242h("Received data size exceeded our receiving window size"), EnumC0505jr.f6372a, false, null, null);
            return;
        }
        au1 au1Var = new au1(c0802rj);
        ak2 ak2Var = this.f11159r;
        boolean z2 = false;
        if (ak2Var != null) {
            Charset charset = this.f11161t;
            i42 i42Var = j42.f5999a;
            wx0.m8388l(charset, "charset");
            int i3 = (int) c0802rj.f11564b;
            byte[] bArr = new byte[i3];
            au1Var.mo734z(bArr, 0, i3);
            this.f11159r = ak2Var.m239b("DATA-----------------------------\n".concat(new String(bArr, charset)));
            au1Var.close();
            if (this.f11159r.f313b.length() > 1000 || z) {
                m6845d(this.f11159r, false, this.f11160s);
                return;
            }
            return;
        }
        if (!this.f11162u) {
            au1Var.close();
            m6845d(ak2.f308m.m242h("headers not received before payload"), false, new fn1());
            return;
        }
        int i4 = (int) j;
        boolean z3 = true;
        try {
            if (this.f11157p) {
                AbstractC0744q.f10607h.log(Level.INFO, "Received data on closed stream");
                au1Var.close();
            } else {
                try {
                    cm1 cm1Var = this.f11142a;
                    cm1Var.getClass();
                    try {
                        if (cm1Var.isClosed() || cm1Var.f1754w) {
                            au1Var.close();
                        } else {
                            cm1Var.f1749r.m1202E(au1Var);
                            try {
                                cm1Var.m1447f();
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = false;
                                if (z3) {
                                    au1Var.close();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        m6847f(th4);
                    } catch (Throwable th5) {
                        th = th5;
                        if (!z2) {
                            throw th;
                        }
                        au1Var.close();
                        throw th;
                    }
                }
            }
            if (z) {
                if (i4 > 0) {
                    this.f11159r = ak2.f308m.m242h("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.f11159r = ak2.f308m.m242h("Received unexpected EOS on empty DATA frame from server");
                }
                fn1 fn1Var = new fn1();
                this.f11160s = fn1Var;
                m6854n(this.f11159r, false, fn1Var);
            }
        } catch (Throwable th6) {
            th = th6;
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6852l(ArrayList arrayList, boolean z) {
        ak2 ak2VarM239b;
        dn1 dn1Var = f11129M;
        if (z) {
            byte[][] bArrM5699a = nw2.m5699a(arrayList);
            int length = bArrM5699a.length / 2;
            fn1 fn1Var = new fn1();
            fn1Var.f4072b = length;
            fn1Var.f4071a = bArrM5699a;
            if (this.f11159r == null && !this.f11162u) {
                ak2 ak2VarM6843o = m6843o(fn1Var);
                this.f11159r = ak2VarM6843o;
                if (ak2VarM6843o != null) {
                    this.f11160s = fn1Var;
                }
            }
            ak2 ak2Var = this.f11159r;
            if (ak2Var != null) {
                ak2 ak2VarM239b2 = ak2Var.m239b("trailers: " + fn1Var);
                this.f11159r = ak2VarM239b2;
                m6845d(ak2VarM239b2, false, this.f11160s);
                return;
            }
            dn1 dn1Var2 = n71.f8265b;
            ak2 ak2Var2 = (ak2) fn1Var.m3108c(dn1Var2);
            if (ak2Var2 != null) {
                ak2VarM239b = ak2Var2.m242h((String) fn1Var.m3108c(n71.f8264a));
            } else if (this.f11162u) {
                ak2VarM239b = ak2.f302g.m242h("missing GRPC status in response");
            } else {
                Integer num = (Integer) fn1Var.m3108c(dn1Var);
                ak2VarM239b = (num != null ? x01.m8427f(num.intValue()) : ak2.f308m.m242h("missing HTTP status code")).m239b("missing GRPC status, inferred error from HTTP status code");
            }
            fn1Var.m3106a(dn1Var);
            fn1Var.m3106a(dn1Var2);
            fn1Var.m3106a(n71.f8264a);
            if (this.f11157p) {
                AbstractC0744q.f10607h.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{ak2VarM239b, fn1Var});
                return;
            }
            for (ay0 ay0Var : this.f11150i.f15005a) {
                ay0Var.mo784u(fn1Var);
            }
            m6853m(ak2VarM239b, EnumC0505jr.f6372a, false, fn1Var);
            return;
        }
        byte[][] bArrM5699a2 = nw2.m5699a(arrayList);
        int length2 = bArrM5699a2.length / 2;
        fn1 fn1Var2 = new fn1();
        fn1Var2.f4072b = length2;
        fn1Var2.f4071a = bArrM5699a2;
        ak2 ak2Var3 = this.f11159r;
        if (ak2Var3 != null) {
            this.f11159r = ak2Var3.m239b("headers: " + fn1Var2);
            return;
        }
        try {
            if (this.f11162u) {
                ak2 ak2VarM242h = ak2.f308m.m242h("Received headers twice");
                this.f11159r = ak2VarM242h;
                this.f11159r = ak2VarM242h.m239b("headers: " + fn1Var2);
                this.f11160s = fn1Var2;
                this.f11161t = m6842g(fn1Var2);
                return;
            }
            Integer num2 = (Integer) fn1Var2.m3108c(dn1Var);
            if (num2 != null && num2.intValue() >= 100 && num2.intValue() < 200) {
                ak2 ak2Var4 = this.f11159r;
                if (ak2Var4 != null) {
                    this.f11159r = ak2Var4.m239b("headers: " + fn1Var2);
                    this.f11160s = fn1Var2;
                    this.f11161t = m6842g(fn1Var2);
                    return;
                }
                return;
            }
            this.f11162u = true;
            ak2 ak2VarM6843o2 = m6843o(fn1Var2);
            this.f11159r = ak2VarM6843o2;
            if (ak2VarM6843o2 != null) {
                this.f11159r = ak2VarM6843o2.m239b("headers: " + fn1Var2);
                this.f11160s = fn1Var2;
                this.f11161t = m6842g(fn1Var2);
                return;
            }
            fn1Var2.m3106a(dn1Var);
            fn1Var2.m3106a(n71.f8265b);
            fn1Var2.m3106a(n71.f8264a);
            m6848h(fn1Var2);
            ak2 ak2Var5 = this.f11159r;
            if (ak2Var5 != null) {
                this.f11159r = ak2Var5.m239b("headers: " + fn1Var2);
                this.f11160s = fn1Var2;
                this.f11161t = m6842g(fn1Var2);
            }
        } catch (Throwable th) {
            ak2 ak2Var6 = this.f11159r;
            if (ak2Var6 != null) {
                this.f11159r = ak2Var6.m239b("headers: " + fn1Var2);
                this.f11160s = fn1Var2;
                this.f11161t = m6842g(fn1Var2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6853m(ak2 ak2Var, EnumC0505jr enumC0505jr, boolean z, fn1 fn1Var) {
        wx0.m8388l(ak2Var, "status");
        if (!this.f11157p || z) {
            this.f11157p = true;
            this.f11158q = ak2Var.m240f();
            synchronized (this.f11143b) {
                this.f11148g = true;
            }
            if (this.f11154m) {
                this.f11155n = null;
                m6846e(ak2Var, enumC0505jr, fn1Var);
                return;
            }
            this.f11155n = new RunnableC0707p(this, ak2Var, enumC0505jr, fn1Var, 0);
            cm1 cm1Var = this.f11142a;
            if (z) {
                cm1Var.close();
            } else {
                if (cm1Var.isClosed()) {
                    return;
                }
                if (cm1Var.f1749r.f1461c == 0) {
                    cm1Var.close();
                } else {
                    cm1Var.f1754w = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m6854n(ak2 ak2Var, boolean z, fn1 fn1Var) {
        m6853m(ak2Var, EnumC0505jr.f6372a, z, fn1Var);
    }
}
