package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class u21 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final m42 f12618a;

    /* JADX INFO: renamed from: b */
    public final s21 f12619b;

    /* JADX INFO: renamed from: c */
    public final p21 f12620c;

    public u21(m42 m42Var) {
        this.f12618a = m42Var;
        s21 s21Var = new s21(m42Var);
        this.f12619b = s21Var;
        this.f12620c = new p21(s21Var);
    }

    /* JADX INFO: renamed from: A */
    public final void m7613A(ut1 ut1Var, int i, byte b, int i2) throws IOException {
        boolean z;
        int i3 = 0;
        if (i2 != 0) {
            w21.m8128c("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b & 1) != 0) {
            if (i == 0) {
                return;
            }
            w21.m8128c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            throw null;
        }
        if (i % 6 != 0) {
            w21.m8128c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            throw null;
        }
        C0955vn c0955vn = new C0955vn(1);
        int i4 = 0;
        while (true) {
            short s = 4;
            if (i4 >= i) {
                ((te0) ut1Var.f12985c).m7511L(1, c0955vn);
                synchronized (((wt1) ut1Var.f12987e).f14074m) {
                    try {
                        if (c0955vn.m8015g(4)) {
                            ((wt1) ut1Var.f12987e).f14048G = c0955vn.f13457c[4];
                        }
                        if (c0955vn.m8015g(7)) {
                            int i5 = c0955vn.f13457c[7];
                            rn1 rn1Var = ((wt1) ut1Var.f12987e).f14073l;
                            if (i5 >= 0) {
                                int i6 = i5 - rn1Var.f11606b;
                                rn1Var.f11606b = i5;
                                for (cv1 cv1Var : ((wt1) rn1Var.f11607c).m8335j()) {
                                    cv1Var.m2022a(i6);
                                }
                                z = i6 > 0;
                            } else {
                                rn1Var.getClass();
                                pt1.m6581o(hl0.m3740e(i5, "Invalid initial window size: "));
                            }
                        }
                        if (ut1Var.f12984b) {
                            wt1 wt1Var = (wt1) ut1Var.f12987e;
                            ph2 ph2Var = wt1Var.f14071j;
                            C0490jc c0490jc = wt1Var.f14084w;
                            Iterator it = ((w71) ph2Var.f10337d).f13745l.iterator();
                            if (it.hasNext()) {
                                it.next().getClass();
                                throw new ClassCastException();
                            }
                            wt1Var.f14084w = c0490jc;
                            ph2 ph2Var2 = ((wt1) ut1Var.f12987e).f14071j;
                            w71 w71Var = (w71) ph2Var2.f10337d;
                            w71Var.f13743j.mo6259j(2, "READY");
                            w71Var.f13746m.execute(new u71(ph2Var2, i3));
                            ut1Var.f12984b = false;
                        }
                        jh0 jh0Var = ((wt1) ut1Var.f12987e).f14072k;
                        te0 te0Var = jh0Var.f6183c;
                        if (te0Var.m7506G()) {
                            ((Logger) te0Var.f12359b).log((Level) te0Var.f12360c, "OUTBOUND".concat(" SETTINGS: ack=true"));
                        }
                        try {
                            jh0Var.f6182b.m8793f(c0955vn);
                        } catch (IOException e) {
                            jh0Var.f6181a.m8340o(e);
                        }
                        if (z) {
                            ((wt1) ut1Var.f12987e).f14073l.m7068h();
                        }
                        ((wt1) ut1Var.f12987e).m8344t();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i7 = c0955vn.f13456b;
                if (((i7 & 2) != 0 ? c0955vn.f13457c[1] : -1) >= 0) {
                    p21 p21Var = this.f12620c;
                    int i8 = (i7 & 2) != 0 ? c0955vn.f13457c[1] : -1;
                    p21Var.f10086c = i8;
                    p21Var.f10087d = i8;
                    int i9 = p21Var.f10091h;
                    if (i8 < i9) {
                        if (i8 != 0) {
                            p21Var.m6387a(i9 - i8);
                            return;
                        }
                        Arrays.fill(p21Var.f10088e, (Object) null);
                        p21Var.f10089f = p21Var.f10088e.length - 1;
                        p21Var.f10090g = 0;
                        p21Var.f10091h = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            short s2 = this.f12618a.readShort();
            int i10 = this.f12618a.readInt();
            switch (s2) {
                case 1:
                case 6:
                    s = s2;
                    break;
                case 2:
                    if (i10 != 0 && i10 != 1) {
                        w21.m8128c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        throw null;
                    }
                    s = s2;
                    break;
                    break;
                case 3:
                    break;
                case 4:
                    if (i10 < 0) {
                        w21.m8128c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        throw null;
                    }
                    s = 7;
                    break;
                    break;
                case 5:
                    if (i10 < 16384 || i10 > 16777215) {
                        w21.m8128c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i10));
                        throw null;
                    }
                    s = s2;
                    break;
                    break;
                default:
                    continue;
                    i4 += 6;
                    break;
            }
            c0955vn.m8016i(s, i10);
            i4 += 6;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12618a.close();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7614f(ut1 ut1Var) throws IOException {
        b31 b31Var;
        ng0 ng0Var;
        cv1 cv1Var;
        int i = 0;
        try {
            this.f12618a.mo5226q(9L);
            int iM8126a = w21.m8126a(this.f12618a);
            if (iM8126a < 0 || iM8126a > 16384) {
                w21.m8128c("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM8126a));
                throw null;
            }
            byte b = (byte) (this.f12618a.readByte() & 255);
            byte b2 = (byte) (this.f12618a.readByte() & 255);
            int i2 = this.f12618a.readInt() & Integer.MAX_VALUE;
            Logger logger = w21.f13700a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(t21.m7410a(true, i2, iM8126a, b, b2));
            }
            switch (b) {
                case 0:
                    m7615g(ut1Var, iM8126a, b2, i2);
                    return true;
                case 1:
                    m7617x(ut1Var, iM8126a, b2, i2);
                    return true;
                case 2:
                    if (iM8126a != 5) {
                        w21.m8128c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iM8126a));
                        throw null;
                    }
                    if (i2 == 0) {
                        w21.m8128c("TYPE_PRIORITY streamId == 0", new Object[0]);
                        throw null;
                    }
                    m42 m42Var = this.f12618a;
                    m42Var.readInt();
                    m42Var.readByte();
                    return true;
                case 3:
                    m7619z(ut1Var, iM8126a, i2);
                    return true;
                case 4:
                    m7613A(ut1Var, iM8126a, b2, i2);
                    return true;
                case 5:
                    m7618y(ut1Var, iM8126a, b2, i2);
                    return true;
                case 6:
                    if (iM8126a != 8) {
                        w21.m8128c("TYPE_PING length != 8: %s", Integer.valueOf(iM8126a));
                        throw null;
                    }
                    if (i2 != 0) {
                        w21.m8128c("TYPE_PING streamId != 0", new Object[0]);
                        throw null;
                    }
                    int i3 = this.f12618a.readInt();
                    int i4 = this.f12618a.readInt();
                    i = (b2 & 1) != 0 ? 1 : 0;
                    long j = (((long) i3) << 32) | (((long) i4) & 4294967295L);
                    ((te0) ut1Var.f12985c).m7509J(1, j);
                    Object obj = ((wt1) ut1Var.f12987e).f14074m;
                    if (i == 0) {
                        synchronized (obj) {
                            ((wt1) ut1Var.f12987e).f14072k.m4479w(i3, i4, true);
                            break;
                        }
                        return true;
                    }
                    synchronized (obj) {
                        try {
                            wt1 wt1Var = (wt1) ut1Var.f12987e;
                            b31Var = wt1Var.f14087z;
                            if (b31Var != null) {
                                long j2 = b31Var.f1129a;
                                if (j2 == j) {
                                    wt1Var.f14087z = null;
                                } else {
                                    Logger logger2 = wt1.f14040V;
                                    Level level = Level.WARNING;
                                    Locale locale = Locale.US;
                                    logger2.log(level, "Received unexpected ping ack. Expecting " + j2 + ", got " + j);
                                }
                            } else {
                                wt1.f14040V.warning("Received unexpected ping ack. No ping outstanding");
                            }
                            b31Var = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    if (b31Var == null) {
                        return true;
                    }
                    synchronized (b31Var) {
                        try {
                            if (!b31Var.f1132d) {
                                b31Var.f1132d = true;
                                long jM3732a = b31Var.f1130b.m3732a();
                                b31Var.f1134f = jM3732a;
                                LinkedHashMap linkedHashMap = b31Var.f1131c;
                                b31Var.f1131c = null;
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    try {
                                        ((Executor) entry.getValue()).execute(new a31((la1) entry.getKey(), jM3732a));
                                    } catch (Throwable th2) {
                                        b31.f1128g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return true;
                case 7:
                    m42 m42Var2 = this.f12618a;
                    if (iM8126a < 8) {
                        w21.m8128c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iM8126a));
                        throw null;
                    }
                    if (i2 != 0) {
                        w21.m8128c("TYPE_GOAWAY streamId != 0", new Object[0]);
                        throw null;
                    }
                    int i5 = m42Var2.readInt();
                    int i6 = m42Var2.readInt();
                    int i7 = iM8126a - 8;
                    ng0[] ng0VarArrValues = ng0.values();
                    int length = ng0VarArrValues.length;
                    while (true) {
                        if (i < length) {
                            ng0Var = ng0VarArrValues[i];
                            if (ng0Var.f8458a != i6) {
                                i++;
                            }
                        } else {
                            ng0Var = null;
                        }
                    }
                    if (ng0Var == null) {
                        w21.m8128c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i6));
                        throw null;
                    }
                    C0110cl c0110clMo5217e = C0110cl.f1730d;
                    if (i7 > 0) {
                        c0110clMo5217e = m42Var2.mo5217e(i7);
                    }
                    wt1 wt1Var2 = (wt1) ut1Var.f12987e;
                    ((te0) ut1Var.f12985c).m7508I(1, i5, ng0Var, c0110clMo5217e);
                    if (ng0Var == ng0.ENHANCE_YOUR_CALM) {
                        String strM1432G = c0110clMo5217e.m1432G();
                        wt1.f14040V.log(Level.WARNING, ut1Var + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + strM1432G);
                        if ("too_many_pings".equals(strM1432G)) {
                            wt1Var2.f14055N.run();
                        }
                    }
                    long j3 = ng0Var.f8458a;
                    w01[] w01VarArr = w01.f13665e;
                    w01 w01Var = (j3 >= ((long) w01VarArr.length) || j3 < 0) ? null : w01VarArr[(int) j3];
                    ak2 ak2VarM239b = (w01Var == null ? ak2.m236d(w01.f13664d.f13668b.f312a.f15587a).m242h("Unrecognized HTTP/2 error code: " + j3) : w01Var.f13668b).m239b("Received Goaway");
                    if (c0110clMo5217e.mo1437q() > 0) {
                        ak2VarM239b = ak2VarM239b.m239b(c0110clMo5217e.m1432G());
                    }
                    Map map = wt1.f14039U;
                    wt1Var2.m8343s(i5, null, ak2VarM239b);
                    return true;
                case 8:
                    if (iM8126a != 4) {
                        w21.m8128c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iM8126a));
                        throw null;
                    }
                    long j4 = ((long) this.f12618a.readInt()) & 2147483647L;
                    if (j4 == 0) {
                        w21.m8128c("windowSizeIncrement was 0", new Object[0]);
                        throw null;
                    }
                    ((te0) ut1Var.f12985c).m7512M(1, i2, j4);
                    wt1 wt1Var3 = (wt1) ut1Var.f12987e;
                    if (j4 == 0) {
                        if (i2 == 0) {
                            wt1.m8329f(wt1Var3, "Received 0 flow control window increment.");
                            return true;
                        }
                        wt1Var3.m8334i(i2, ak2.f308m.m242h("Received 0 flow control window increment."), EnumC0505jr.f6372a, false, ng0.PROTOCOL_ERROR, null);
                        return true;
                    }
                    synchronized (wt1Var3.f14074m) {
                        wt1 wt1Var4 = (wt1) ut1Var.f12987e;
                        try {
                            if (i2 == 0) {
                                wt1Var4.f14073l.m7067g(null, (int) j4);
                                return true;
                            }
                            rt1 rt1Var = (rt1) wt1Var4.f14077p.get(Integer.valueOf(i2));
                            wt1 wt1Var5 = (wt1) ut1Var.f12987e;
                            if (rt1Var != null) {
                                rn1 rn1Var = wt1Var5.f14073l;
                                qt1 qt1Var = rt1Var.f11674m;
                                synchronized (qt1Var.f11164w) {
                                    cv1Var = qt1Var.f11139J;
                                    break;
                                }
                                rn1Var.m7067g(cv1Var, (int) j4);
                            } else if (!wt1Var5.m8338m(i2)) {
                                i = 1;
                            }
                            if (i == 0) {
                                return true;
                            }
                            wt1.m8329f((wt1) ut1Var.f12987e, "Received window_update for unknown stream: " + i2);
                            return true;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                default:
                    this.f12618a.skip(iM8126a);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7615g(ut1 ut1Var, int i, byte b, int i2) throws IOException {
        rt1 rt1Var;
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            w21.m8128c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        short s = (b & 8) != 0 ? (short) (this.f12618a.readByte() & 255) : (short) 0;
        int iM8127b = w21.m8127b(i, b, s);
        m42 m42Var = this.f12618a;
        ((te0) ut1Var.f12985c).m7507H(1, i2, m42Var.f7630b, iM8127b, z);
        wt1 wt1Var = (wt1) ut1Var.f12987e;
        synchronized (wt1Var.f14074m) {
            rt1Var = (rt1) wt1Var.f14077p.get(Integer.valueOf(i2));
        }
        if (rt1Var == null) {
            boolean zM8338m = ((wt1) ut1Var.f12987e).m8338m(i2);
            wt1 wt1Var2 = (wt1) ut1Var.f12987e;
            if (zM8338m) {
                synchronized (wt1Var2.f14074m) {
                    ((wt1) ut1Var.f12987e).f14072k.m4480x(i2, ng0.STREAM_CLOSED);
                }
                m42Var.skip(iM8127b);
            } else {
                wt1.m8329f(wt1Var2, "Received data for unknown stream: " + i2);
            }
            this.f12618a.skip(s);
        }
        long j = iM8127b;
        m42Var.mo5226q(j);
        C0802rj c0802rj = new C0802rj();
        c0802rj.mo142m(j, m42Var.f7630b);
        po2 po2Var = rt1Var.f11674m.f11138I;
        pw1.f10539a.getClass();
        synchronized (((wt1) ut1Var.f12987e).f14074m) {
            rt1Var.f11674m.m6851k(i - iM8127b, c0802rj, z);
        }
        wt1 wt1Var3 = (wt1) ut1Var.f12987e;
        int i3 = wt1Var3.f14082u + i;
        wt1Var3.f14082u = i3;
        if (i3 >= wt1Var3.f14069h * 0.5f) {
            synchronized (wt1Var3.f14074m) {
                wt1 wt1Var4 = (wt1) ut1Var.f12987e;
                wt1Var4.f14072k.m4481y(0, wt1Var4.f14082u);
            }
            ((wt1) ut1Var.f12987e).f14082u = 0;
        }
        this.f12618a.skip(s);
    }

    /* JADX INFO: renamed from: w */
    public final ArrayList m7616w(int i, short s, byte b, int i2) throws IOException {
        s21 s21Var = this.f12619b;
        s21Var.f11781e = i;
        s21Var.f11778b = i;
        s21Var.f11782f = s;
        s21Var.f11779c = b;
        s21Var.f11780d = i2;
        p21 p21Var = this.f12620c;
        m42 m42Var = p21Var.f10085b;
        ArrayList arrayList = p21Var.f10084a;
        while (!m42Var.mo5222j()) {
            byte b2 = m42Var.readByte();
            int i3 = b2 & 255;
            if (i3 == 128) {
                qm0.m6795e("index == 0");
                return null;
            }
            if ((b2 & 128) == 128) {
                int iM6391e = p21Var.m6391e(i3, 127);
                int i4 = iM6391e - 1;
                if (i4 >= 0) {
                    o11[] o11VarArr = r21.f11334b;
                    if (i4 <= o11VarArr.length - 1) {
                        arrayList.add(o11VarArr[i4]);
                    }
                }
                int length = p21Var.f10089f + 1 + (i4 - r21.f11334b.length);
                if (length >= 0) {
                    o11[] o11VarArr2 = p21Var.f10088e;
                    if (length <= o11VarArr2.length - 1) {
                        arrayList.add(o11VarArr2[length]);
                    }
                }
                qm0.m6795e(hl0.m3740e(iM6391e, "Header index too large "));
                return null;
            }
            if (i3 == 64) {
                C0110cl c0110clM6390d = p21Var.m6390d();
                r21.m6890a(c0110clM6390d);
                p21Var.m6389c(new o11(c0110clM6390d, p21Var.m6390d()));
            } else if ((b2 & 64) == 64) {
                p21Var.m6389c(new o11(p21Var.m6388b(p21Var.m6391e(i3, 63) - 1), p21Var.m6390d()));
            } else if ((b2 & 32) == 32) {
                int iM6391e2 = p21Var.m6391e(i3, 31);
                p21Var.f10087d = iM6391e2;
                if (iM6391e2 < 0 || iM6391e2 > p21Var.f10086c) {
                    qm0.m6798i(p21Var.f10087d, "Invalid dynamic table size update ");
                    return null;
                }
                int i5 = p21Var.f10091h;
                if (iM6391e2 < i5) {
                    if (iM6391e2 == 0) {
                        Arrays.fill(p21Var.f10088e, (Object) null);
                        p21Var.f10089f = p21Var.f10088e.length - 1;
                        p21Var.f10090g = 0;
                        p21Var.f10091h = 0;
                    } else {
                        p21Var.m6387a(i5 - iM6391e2);
                    }
                }
            } else if (i3 == 16 || i3 == 0) {
                C0110cl c0110clM6390d2 = p21Var.m6390d();
                r21.m6890a(c0110clM6390d2);
                arrayList.add(new o11(c0110clM6390d2, p21Var.m6390d()));
            } else {
                arrayList.add(new o11(p21Var.m6388b(p21Var.m6391e(i3, 15) - 1), p21Var.m6390d()));
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        return arrayList2;
    }

    /* JADX INFO: renamed from: x */
    public final void m7617x(ut1 ut1Var, int i, byte b, int i2) throws IOException {
        ak2 ak2VarM242h = null;
        boolean z = false;
        if (i2 == 0) {
            w21.m8128c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z2 = (b & 1) != 0;
        short s = (b & 8) != 0 ? (short) (this.f12618a.readByte() & 255) : (short) 0;
        if ((b & 32) != 0) {
            m42 m42Var = this.f12618a;
            m42Var.readInt();
            m42Var.readByte();
            i -= 5;
        }
        ArrayList arrayListM7616w = m7616w(w21.m8127b(i, b, s), s, b, i2);
        te0 te0Var = (te0) ut1Var.f12985c;
        if (te0Var.m7506G()) {
            ((Logger) te0Var.f12359b).log((Level) te0Var.f12360c, "INBOUND HEADERS: streamId=" + i2 + " headers=" + arrayListM7616w + " endStream=" + z2);
        }
        if (((wt1) ut1Var.f12987e).f14056O != Integer.MAX_VALUE) {
            long jMo1437q = 0;
            for (int i3 = 0; i3 < arrayListM7616w.size(); i3++) {
                o11 o11Var = (o11) arrayListM7616w.get(i3);
                jMo1437q += (long) (o11Var.f8814b.mo1437q() + o11Var.f8813a.mo1437q() + 32);
            }
            int iMin = (int) Math.min(jMo1437q, 2147483647L);
            int i4 = ((wt1) ut1Var.f12987e).f14056O;
            if (iMin > i4) {
                ak2 ak2Var = ak2.f306k;
                Locale locale = Locale.US;
                ak2VarM242h = ak2Var.m242h("Response " + (z2 ? "trailer" : "header") + " metadata larger than " + i4 + ": " + iMin);
            }
        }
        synchronized (((wt1) ut1Var.f12987e).f14074m) {
            try {
                rt1 rt1Var = (rt1) ((wt1) ut1Var.f12987e).f14077p.get(Integer.valueOf(i2));
                if (rt1Var == null) {
                    if (((wt1) ut1Var.f12987e).m8338m(i2)) {
                        ((wt1) ut1Var.f12987e).f14072k.m4480x(i2, ng0.STREAM_CLOSED);
                    } else {
                        z = true;
                    }
                } else if (ak2VarM242h == null) {
                    po2 po2Var = rt1Var.f11674m.f11138I;
                    pw1.f10539a.getClass();
                    rt1Var.f11674m.m6852l(arrayListM7616w, z2);
                } else {
                    if (!z2) {
                        ((wt1) ut1Var.f12987e).f14072k.m4480x(i2, ng0.CANCEL);
                    }
                    rt1Var.f11674m.m6853m(ak2VarM242h, EnumC0505jr.f6372a, false, new fn1());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            wt1.m8329f((wt1) ut1Var.f12987e, "Received header for unknown stream: " + i2);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m7618y(ut1 ut1Var, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            w21.m8128c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s = (b & 8) != 0 ? (short) (this.f12618a.readByte() & 255) : (short) 0;
        int i3 = this.f12618a.readInt() & Integer.MAX_VALUE;
        ArrayList arrayListM7616w = m7616w(w21.m8127b(i - 4, b, s), s, b, i2);
        te0 te0Var = (te0) ut1Var.f12985c;
        if (te0Var.m7506G()) {
            ((Logger) te0Var.f12359b).log((Level) te0Var.f12360c, "INBOUND PUSH_PROMISE: streamId=" + i2 + " promisedStreamId=" + i3 + " headers=" + arrayListM7616w);
        }
        synchronized (((wt1) ut1Var.f12987e).f14074m) {
            ((wt1) ut1Var.f12987e).f14072k.m4480x(i2, ng0.PROTOCOL_ERROR);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m7619z(ut1 ut1Var, int i, int i2) throws IOException {
        ng0 ng0Var;
        if (i != 4) {
            w21.m8128c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        }
        if (i2 == 0) {
            w21.m8128c("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        int i3 = this.f12618a.readInt();
        ng0[] ng0VarArrValues = ng0.values();
        int length = ng0VarArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                ng0Var = null;
                break;
            }
            ng0Var = ng0VarArrValues[i4];
            if (ng0Var.f8458a == i3) {
                break;
            } else {
                i4++;
            }
        }
        if (ng0Var == null) {
            w21.m8128c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
            throw null;
        }
        ((te0) ut1Var.f12985c).m7510K(1, i2, ng0Var);
        ak2 ak2VarM239b = wt1.m8332w(ng0Var).m239b("Rst Stream");
        zj2 zj2Var = ak2VarM239b.f312a;
        boolean z = zj2Var == zj2.CANCELLED || zj2Var == zj2.DEADLINE_EXCEEDED;
        synchronized (((wt1) ut1Var.f12987e).f14074m) {
            try {
                rt1 rt1Var = (rt1) ((wt1) ut1Var.f12987e).f14077p.get(Integer.valueOf(i2));
                if (rt1Var != null) {
                    po2 po2Var = rt1Var.f11674m.f11138I;
                    pw1.f10539a.getClass();
                    ((wt1) ut1Var.f12987e).m8334i(i2, ak2VarM239b, ng0Var == ng0.REFUSED_STREAM ? EnumC0505jr.f6373b : EnumC0505jr.f6372a, z, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
