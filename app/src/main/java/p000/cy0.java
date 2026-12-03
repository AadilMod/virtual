package p000;

import android.content.Intent;
import android.text.TextUtils;
import android.widget.EditText;
import com.aadil.virtual.ui.fragments.mods.AppData;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class cy0 implements f03 {

    /* JADX INFO: renamed from: a */
    public static final uw2 f2752a = new uw2(18);

    /* JADX INFO: renamed from: b */
    public static final uw2 f2753b = new uw2(19);

    /* JADX INFO: renamed from: c */
    public static final uw2 f2754c = new uw2(20);

    /* JADX INFO: renamed from: d */
    public static final uw2 f2755d = new uw2(21);

    /* JADX INFO: renamed from: e */
    public static final uw2 f2756e = new uw2(22);

    /* JADX INFO: renamed from: f */
    public static final uw2 f2757f = new uw2(23);

    /* JADX INFO: renamed from: g */
    public static final uw2 f2758g = new uw2(24);

    /* JADX INFO: renamed from: h */
    public static final wf1 f2759h = new wf1(18);

    /* JADX INFO: renamed from: i */
    public static final wf1 f2760i = new wf1(9);

    /* JADX INFO: renamed from: j */
    public static final wf1 f2761j = new wf1(10);

    /* JADX INFO: renamed from: k */
    public static final wf1 f2762k = new wf1(11);

    /* JADX INFO: renamed from: l */
    public static final wf1 f2763l = new wf1(12);

    /* JADX INFO: renamed from: m */
    public static final wf1 f2764m = new wf1(13);

    /* JADX INFO: renamed from: n */
    public static final wf1 f2765n = new wf1(14);

    /* JADX INFO: renamed from: o */
    public static final wf1 f2766o = new wf1(15);

    /* JADX INFO: renamed from: p */
    public static final wf1 f2767p = new wf1(16);

    /* JADX INFO: renamed from: q */
    public static final wf1 f2768q = new wf1(17);

    /* JADX INFO: renamed from: r */
    public static final wf1 f2769r = new wf1(4);

    /* JADX INFO: renamed from: s */
    public static final wf1 f2770s = new wf1(5);

    /* JADX INFO: renamed from: t */
    public static final wf1 f2771t = new wf1(6);

    /* JADX INFO: renamed from: u */
    public static final wf1 f2772u = new wf1(7);

    /* JADX INFO: renamed from: v */
    public static final wf1 f2773v = new wf1(8);

    /* JADX INFO: renamed from: w */
    public static final so3 f2774w = new so3(ki3.class, new sg1(28));

    /* JADX INFO: renamed from: x */
    public static final qo3 f2775x = new qo3("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new eh1(28));

    /* JADX INFO: renamed from: y */
    public static final ao3 f2776y = new ao3(fi3.class, new vh1(28));

    /* JADX INFO: renamed from: z */
    public static final yn3 f2777z = new yn3("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new di1(28));

    /* JADX INFO: renamed from: A */
    public static boolean m2060A(rr1 rr1Var) {
        if (rr1Var.mo1769f().isEmpty()) {
            return rr1Var.isEmpty() || (rr1Var instanceof ec0) || (rr1Var instanceof vk2) || (rr1Var instanceof g60);
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public static long m2061B(String str) throws ParseException {
        boolean z;
        String strSubstring;
        int iCharAt;
        String strSubstring2 = str;
        if (strSubstring2.isEmpty() || strSubstring2.charAt(strSubstring2.length() - 1) != 's') {
            throw new ParseException("Invalid duration string: ".concat(strSubstring2), 0);
        }
        if (strSubstring2.charAt(0) == '-') {
            strSubstring2 = strSubstring2.substring(1);
            z = true;
        } else {
            z = false;
        }
        String strSubstring3 = strSubstring2.substring(0, strSubstring2.length() - 1);
        int iIndexOf = strSubstring3.indexOf(46);
        if (iIndexOf != -1) {
            strSubstring = strSubstring3.substring(iIndexOf + 1);
            strSubstring3 = strSubstring3.substring(0, iIndexOf);
        } else {
            strSubstring = "";
        }
        long jAddExact = Long.parseLong(strSubstring3);
        if (strSubstring.isEmpty()) {
            iCharAt = 0;
        } else {
            iCharAt = 0;
            for (int i = 0; i < 9; i++) {
                iCharAt *= 10;
                if (i < strSubstring.length()) {
                    if (strSubstring.charAt(i) < '0' || strSubstring.charAt(i) > '9') {
                        throw new ParseException("Invalid nanoseconds.", 0);
                    }
                    iCharAt = (strSubstring.charAt(i) - '0') + iCharAt;
                }
            }
        }
        if (jAddExact < 0) {
            throw new ParseException("Invalid duration string: ".concat(strSubstring2), 0);
        }
        if (z) {
            jAddExact = -jAddExact;
            iCharAt = -iCharAt;
        }
        if (iCharAt <= -1000000000 || iCharAt >= 1000000000) {
            try {
                jAddExact = Math.addExact(jAddExact, iCharAt / 1000000000);
                iCharAt %= 1000000000;
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        }
        if (jAddExact > 0 && iCharAt < 0) {
            iCharAt += 1000000000;
            jAddExact--;
        }
        if (jAddExact < 0 && iCharAt > 0) {
            iCharAt -= 1000000000;
            jAddExact++;
        }
        long j = jAddExact;
        if (j < -315576000000L || j > 315576000000L || iCharAt < -999999999 || iCharAt >= 1000000000 || ((j < 0 || iCharAt < 0) && (j > 0 || iCharAt > 0))) {
            p41.m6407f("Duration is not valid. See proto definition for valid values. Seconds (", j, ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (", iCharAt, ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
            return 0L;
        }
        long nanos = TimeUnit.SECONDS.toNanos(j);
        long j2 = iCharAt;
        long j3 = nanos + j2;
        return (((j2 ^ nanos) > 0L ? 1 : ((j2 ^ nanos) == 0L ? 0 : -1)) < 0) | ((nanos ^ j3) >= 0) ? j3 : ((j3 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: C */
    public static rr1 m2062C(iw1 iw1Var, Object obj) {
        String str;
        jf0 jf0Var = jf0.f6169e;
        rr1 rr1VarM4667a = k61.m4667a(obj, jf0Var);
        if (rr1VarM4667a instanceof eg1) {
            rr1VarM4667a = new ec0(Double.valueOf(((eg1) rr1VarM4667a).f3490c), jf0Var);
        }
        if (m2060A(rr1VarM4667a)) {
            return rr1VarM4667a;
        }
        if (iw1Var != null) {
            str = "Path '" + iw1Var + "'";
        } else {
            str = "Node";
        }
        throw new v30(str.concat(" contains invalid priority: Must be a string, double, ServerValue, or null"));
    }

    /* JADX INFO: renamed from: E */
    public static final byte[] m2063E(InputStream inputStream) throws IOException {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m2080i(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    /* JADX INFO: renamed from: F */
    public static final Object m2064F(long j, ju0 ju0Var, AbstractC0704ox abstractC0704ox) {
        if (j <= 0) {
            throw new zq2("Timed out immediately", null);
        }
        ar2 ar2Var = new ar2(j, abstractC0704ox);
        ay0.m757x(ar2Var, true, new va0(ye3.m8844l(ar2Var.f12353f.getContext()).mo2718f(ar2Var.f945m, ar2Var, ar2Var.f12167e)));
        return ye3.m8824C(ar2Var, false, ar2Var, ju0Var);
    }

    /* JADX INFO: renamed from: G */
    public static ry0 m2065G(fi3 fi3Var) throws GeneralSecurityException {
        mq3 mq3VarM5675v = nq3.m5675v();
        qq3 qq3VarM7076v = rq3.m7076v();
        uq3 uq3VarM8030v = vq3.m8030v();
        int i = fi3Var.f3994i.f6799c;
        uq3VarM8030v.m5854c();
        ((vq3) uq3VarM8030v.f8956b).zzd = i;
        vq3 vq3Var = (vq3) uq3VarM8030v.m5853b();
        qq3VarM7076v.m5854c();
        rq3.m7075A((rq3) qq3VarM7076v.f8956b, vq3Var);
        byte[] bArrM7231b = ((sa3) fi3Var.f3995j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        qq3VarM7076v.m5854c();
        rq3.m7078z((rq3) qq3VarM7076v.f8956b, gd3VarM3685y);
        rq3 rq3Var = (rq3) qq3VarM7076v.m5853b();
        mq3VarM5675v.m5854c();
        nq3.m5677z((nq3) mq3VarM5675v.f8956b, rq3Var);
        ls3 ls3VarM5452v = ms3.m5452v();
        ki3 ki3Var = fi3Var.f3994i;
        i83 i83VarM2074P = m2074P(ki3Var);
        ls3VarM5452v.m5854c();
        ms3.m5451B((ms3) ls3VarM5452v.f8956b, i83VarM2074P);
        byte[] bArrM7231b2 = ((sa3) fi3Var.f3996k.f15249a).m7231b();
        gd3 gd3VarM3685y2 = hd3.m3685y(bArrM7231b2, 0, bArrM7231b2.length);
        ls3VarM5452v.m5854c();
        ms3.m5450A((ms3) ls3VarM5452v.f8956b, gd3VarM3685y2);
        ms3 ms3Var = (ms3) ls3VarM5452v.m5853b();
        mq3VarM5675v.m5854c();
        nq3.m5674A((nq3) mq3VarM5675v.f8956b, ms3Var);
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((nq3) mq3VarM5675v.m5853b()).m1022d(), mg3.f7773d, m2071M(ki3Var.f6801e), fi3Var.f3998m);
    }

    /* JADX INFO: renamed from: H */
    public static String m2066H(pj3 pj3Var) {
        StringBuilder sb = new StringBuilder(pj3Var.mo5374s());
        for (int i = 0; i < pj3Var.mo5374s(); i++) {
            byte bMo5371a = pj3Var.mo5371a(i);
            if (bMo5371a == 34) {
                sb.append("\\\"");
            } else if (bMo5371a == 39) {
                sb.append("\\'");
            } else if (bMo5371a != 92) {
                switch (bMo5371a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo5371a < 32 || bMo5371a > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo5371a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo5371a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo5371a & 7) + 48));
                        } else {
                            sb.append((char) bMo5371a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: I */
    public static yc3 m2067I(gx1 gx1Var) {
        if (TextUtils.isEmpty(gx1Var.f4725e)) {
            String str = gx1Var.f4721a;
            String str2 = gx1Var.f4722b;
            boolean z = gx1Var.f4724d;
            yc3 yc3Var = new yc3();
            do0.m2304g(str);
            yc3Var.f14867b = str;
            do0.m2304g(str2);
            yc3Var.f14868c = str2;
            yc3Var.f14871f = z;
            return yc3Var;
        }
        String str3 = gx1Var.f4723c;
        String str4 = gx1Var.f4725e;
        boolean z2 = gx1Var.f4724d;
        yc3 yc3Var2 = new yc3();
        do0.m2304g(str3);
        yc3Var2.f14866a = str3;
        do0.m2304g(str4);
        yc3Var2.f14869d = str4;
        yc3Var2.f14871f = z2;
        return yc3Var2;
    }

    /* JADX INFO: renamed from: J */
    public static za3 m2068J(ki3 ki3Var) throws GeneralSecurityException {
        pg3 pg3VarM2071M = m2071M(ki3Var.f6801e);
        oq3 oq3VarM6563u = pq3.m6563u();
        sq3 sq3VarM7580v = tq3.m7580v();
        uq3 uq3VarM8030v = vq3.m8030v();
        int i = ki3Var.f6799c;
        uq3VarM8030v.m5854c();
        ((vq3) uq3VarM8030v.f8956b).zzd = i;
        vq3 vq3Var = (vq3) uq3VarM8030v.m5853b();
        sq3VarM7580v.m5854c();
        tq3.m7583z((tq3) sq3VarM7580v.f8956b, vq3Var);
        int i2 = ki3Var.f6797a;
        sq3VarM7580v.m5854c();
        ((tq3) sq3VarM7580v.f8956b).zzf = i2;
        tq3 tq3Var = (tq3) sq3VarM7580v.m5853b();
        oq3VarM6563u.m5854c();
        pq3.m6565y((pq3) oq3VarM6563u.f8956b, tq3Var);
        ns3 ns3VarM6335w = os3.m6335w();
        i83 i83VarM2074P = m2074P(ki3Var);
        ns3VarM6335w.m5854c();
        os3.m6334B((os3) ns3VarM6335w.f8956b, i83VarM2074P);
        int i3 = ki3Var.f6798b;
        ns3VarM6335w.m5854c();
        ((os3) ns3VarM6335w.f8956b).zzf = i3;
        os3 os3Var = (os3) ns3VarM6335w.m5853b();
        oq3VarM6563u.m5854c();
        pq3.m6566z((pq3) oq3VarM6563u.f8956b, os3Var);
        return za3.m9098b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((pq3) oq3VarM6563u.m5853b()).m1022d(), pg3VarM2071M);
    }

    /* JADX INFO: renamed from: K */
    public static fi3 m2069K(ry0 ry0Var) throws GeneralSecurityException {
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            pt1.m6581o("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            nq3 nq3VarM5676w = nq3.m5676w(hd3Var, md3.f7734a);
            if (nq3VarM5676w.m5678u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (nq3VarM5676w.m5679x().m7079u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (nq3VarM5676w.m5680y().m5455u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            C0865t7 c0865t7 = new C0865t7(8);
            c0865t7.m7439v(nq3VarM5676w.m5679x().m7081y().mo2674q());
            c0865t7.m7441x(nq3VarM5676w.m5680y().m5457z().mo2674q());
            c0865t7.m7442y(nq3VarM5676w.m5679x().m7080x().m8033u());
            c0865t7.m7443z(nq3VarM5676w.m5680y().m5456y().m3991u());
            c0865t7.f12276e = m2072N(nq3VarM5676w.m5680y().m5456y().m3992v());
            c0865t7.f12277f = m2073O((pg3) ry0Var.f11745e);
            ki3 ki3VarM7429A = c0865t7.m7429A();
            ya3 ya3Var = new ya3(5);
            ya3Var.f14817c = ki3VarM7429A;
            ya3Var.f14816b = new z42(sa3.m7230a(nq3VarM5676w.m5679x().m7081y().m3687B()));
            ya3Var.f14818d = new z42(sa3.m7230a(nq3VarM5676w.m5680y().m5457z().m3687B()));
            ya3Var.f14819e = (Integer) ry0Var.f11746f;
            return ya3Var.m8784g();
        } catch (vd3 unused) {
            xv2.m8669l("Parsing AesCtrHmacAeadKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: L */
    public static ki3 m2070L(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            pt1.m6581o("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            pq3 pq3VarM6564v = pq3.m6564v(hd3Var, md3.f7734a);
            if (pq3VarM6564v.m6568x().m6339v() != 0) {
                xv2.m8669l("Only version 0 keys are accepted");
                return null;
            }
            C0865t7 c0865t7 = new C0865t7(8);
            c0865t7.m7439v(pq3VarM6564v.m6567w().m7584u());
            c0865t7.m7441x(pq3VarM6564v.m6568x().m6338u());
            c0865t7.m7442y(pq3VarM6564v.m6567w().m7585x().m8033u());
            c0865t7.m7443z(pq3VarM6564v.m6568x().m6340z().m3991u());
            c0865t7.f12276e = m2072N(pq3VarM6564v.m6568x().m6340z().m3992v());
            c0865t7.f12277f = m2073O((pg3) za3Var.f15364d);
            return c0865t7.m7429A();
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: M */
    public static pg3 m2071M(ji3 ji3Var) throws GeneralSecurityException {
        if (ji3Var == ji3.f6200c) {
            return pg3.f10317c;
        }
        if (ji3Var == ji3.f6201d) {
            return pg3.f10320f;
        }
        if (ji3Var == ji3.f6202e) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ji3Var)));
    }

    /* JADX INFO: renamed from: N */
    public static ii3 m2072N(ks3 ks3Var) throws GeneralSecurityException {
        int iOrdinal = ks3Var.ordinal();
        if (iOrdinal == 1) {
            return ii3.f5585c;
        }
        if (iOrdinal == 2) {
            return ii3.f5588f;
        }
        if (iOrdinal == 3) {
            return ii3.f5587e;
        }
        if (iOrdinal == 4) {
            return ii3.f5589m;
        }
        if (iOrdinal == 5) {
            return ii3.f5586d;
        }
        if (ks3Var != ks3.UNRECOGNIZED) {
            throw new GeneralSecurityException(hl0.m3740e(ks3Var.f6930a, "Unable to parse HashType: "));
        }
        td3.m7498b();
        throw null;
    }

    /* JADX INFO: renamed from: O */
    public static ji3 m2073O(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return ji3.f6200c;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return ji3.f6201d;
        }
        if (pg3Var == pg3.f10319e) {
            return ji3.f6202e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: P */
    public static i83 m2074P(ki3 ki3Var) throws GeneralSecurityException {
        ks3 ks3Var;
        ps3 ps3VarM3987w = i83.m3987w();
        int i = ki3Var.f6800d;
        ps3VarM3987w.m5854c();
        ((i83) ps3VarM3987w.f8956b).zze = i;
        ii3 ii3Var = ki3Var.f6802f;
        if (ii3Var.equals(ii3.f5585c)) {
            ks3Var = ks3.SHA1;
        } else if (ii3Var == ii3.f5586d) {
            ks3Var = ks3.SHA224;
        } else if (ii3Var == ii3.f5587e) {
            ks3Var = ks3.SHA256;
        } else if (ii3Var == ii3.f5588f) {
            ks3Var = ks3.SHA384;
        } else {
            if (ii3Var != ii3.f5589m) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(ii3Var)));
            }
            ks3Var = ks3.SHA512;
        }
        ps3VarM3987w.m5854c();
        i83.m3989y((i83) ps3VarM3987w.f8956b, ks3Var);
        return (i83) ps3VarM3987w.m5853b();
    }

    /* JADX INFO: renamed from: d */
    public static final byte[] m2075d(AbstractC0074bl abstractC0074bl) {
        byte[] bArrM1087H = abstractC0074bl.m1087H();
        int length = bArrM1087H.length / 2;
        for (int i = 0; i < length; i++) {
            byte b = bArrM1087H[i];
            bArrM1087H[i] = bArrM1087H[(bArrM1087H.length - i) - 1];
            bArrM1087H[(bArrM1087H.length - i) - 1] = b;
        }
        return bArrM1087H;
    }

    /* JADX INFO: renamed from: e */
    public static final String m2076e(String str) throws Exception {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (z) {
                if (cCharAt == '\\') {
                    sb.append("\\");
                } else {
                    sb.append(cCharAt);
                }
                z = false;
            } else if (cCharAt == '$') {
                sb.append("\\$");
            } else if (cCharAt == '%') {
                sb.append(".*");
            } else if (cCharAt == '.') {
                sb.append("\\.");
            } else if (cCharAt != '?') {
                switch (cCharAt) {
                    case '(':
                        sb.append("\\(");
                        break;
                    case ')':
                        sb.append("\\)");
                        break;
                    case '*':
                        sb.append("\\*");
                        break;
                    case '+':
                        sb.append("\\+");
                        break;
                    default:
                        switch (cCharAt) {
                            case '[':
                                sb.append("\\[");
                                break;
                            case '\\':
                                z = true;
                                break;
                            case ']':
                                sb.append("\\]");
                                break;
                            case '^':
                                sb.append("\\^");
                                break;
                            case '_':
                                sb.append('.');
                                break;
                            default:
                                switch (cCharAt) {
                                    case '{':
                                        sb.append("\\{");
                                        break;
                                    case '|':
                                        sb.append("\\|");
                                        break;
                                    case '}':
                                        sb.append("\\}");
                                        break;
                                    default:
                                        sb.append(cCharAt);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                sb.append("\\?");
            }
        }
        if (z) {
            throw new Exception("LIKE pattern ends in backslash");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static final String m2077f(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        while (length > 0) {
            length = str.offsetByCodePoints(length, -1);
            sb.append(Character.toChars(str.codePointAt(length)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m2078g(List list, boolean z) {
        Object obj;
        String publisher;
        list.getClass();
        List listM5437W = AbstractC0617ms.m5437W(list, new xg0(new kj2(11), 1));
        if (!z) {
            ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM5437W, 10));
            Iterator it = listM5437W.iterator();
            while (it.hasNext()) {
                arrayList.add(new pd1((AppData) it.next()));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM5437W) {
            if (((AppData) obj2).getPublishedByOwner()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM5437W) {
            if (!((AppData) obj3).getPublishedByOwner()) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList2.get(i2);
                i2++;
            } while (al2.m260O(((AppData) obj).getPublisher()));
            AppData appData = (AppData) obj;
            if (appData == null || (publisher = appData.getPublisher()) == null) {
                publisher = "Aadil Mods";
            }
            arrayList4.add(new qd1(publisher));
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj4 = arrayList2.get(i3);
                i3++;
                arrayList4.add(new pd1((AppData) obj4));
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList4.add(new qd1("Others"));
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj5 = arrayList3.get(i);
                i++;
                arrayList4.add(new pd1((AppData) obj5));
            }
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: h */
    public static void m2079h(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (!(list.get(i) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i), Integer.valueOf(i), list));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m2080i(InputStream inputStream, OutputStream outputStream) throws IOException {
        inputStream.getClass();
        byte[] bArr = new byte[8192];
        int i = inputStream.read(bArr);
        long j = 0;
        while (i >= 0) {
            outputStream.write(bArr, 0, i);
            j += (long) i;
            i = inputStream.read(bArr);
        }
        return j;
    }

    /* JADX INFO: renamed from: j */
    public static cg1 m2081j() {
        return a62.f83e == null ? new a62() : new my0(8);
    }

    /* JADX INFO: renamed from: l */
    public static b41 m2082l(HashMap map) {
        int size = map.size();
        kj2 kj2Var = C0247cp.f2517d;
        if (size >= 25) {
            return if2.m4026o(new ArrayList(map.keySet()), map, kj2Var);
        }
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, kj2Var);
        int size2 = arrayList.size();
        Object[] objArr = new Object[size2];
        Object[] objArr2 = new Object[size2];
        int size3 = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size3) {
            Object obj = arrayList.get(i2);
            i2++;
            objArr[i] = obj;
            objArr2[i] = map.get(obj);
            i++;
        }
        return new C1090za(kj2Var, objArr, objArr2);
    }

    /* JADX INFO: renamed from: m */
    public static Boolean m2083m(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    /* JADX INFO: renamed from: n */
    public static List m2084n(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    /* JADX INFO: renamed from: o */
    public static List m2085o(Map map, String str) {
        List listM2084n = m2084n(map, str);
        if (listM2084n == null) {
            return null;
        }
        for (int i = 0; i < listM2084n.size(); i++) {
            if (!(listM2084n.get(i) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listM2084n.get(i), Integer.valueOf(i), listM2084n));
            }
        }
        return listM2084n;
    }

    /* JADX INFO: renamed from: p */
    public static er2 m2086p(gx2 gx2Var) {
        return gx2Var.m3555P().m7006y("__local_write_time__").m3558S();
    }

    /* JADX INFO: renamed from: q */
    public static Double m2087q(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            p41.m6410j("value '%s' for key '%s' in '%s' is not a number", new Object[]{obj, str, map});
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            p41.m6410j("value '%s' for key '%s' is not a double", new Object[]{obj, str});
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static Integer m2088r(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                p41.m6410j("value '%s' for key '%s' is not an integer", new Object[]{obj, str});
                return null;
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                p41.m6410j("value '%s' for key '%s' is not an integer", new Object[]{obj, str});
                return null;
            }
        }
        Double d = (Double) obj;
        int iIntValue = d.intValue();
        if (iIntValue == d.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        throw new ClassCastException("Number expected to be integer: " + d);
    }

    /* JADX INFO: renamed from: s */
    public static Map m2089s(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    /* JADX INFO: renamed from: t */
    public static gx2 m2090t(gx2 gx2Var) {
        gx2 gx2VarM7005x = gx2Var.m3555P().m7005x("__previous_value__");
        return m2095z(gx2VarM7005x) ? m2090t(gx2VarM7005x) : gx2VarM7005x;
    }

    /* JADX INFO: renamed from: u */
    public static String m2091u(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    /* JADX INFO: renamed from: v */
    public static Long m2092v(Map map, String str) {
        String strM2091u = m2091u(map, str);
        if (strM2091u == null) {
            return null;
        }
        try {
            return Long.valueOf(m2061B(strM2091u));
        } catch (ParseException e) {
            qm0.m6797h(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m2093x(InterfaceC1113zx interfaceC1113zx, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC0292dy.f3231a.iterator();
        while (it.hasNext()) {
            try {
                ((C0631n5) it.next()).m5544w(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    r43.m6894b(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            r43.m6894b(th, new x80(interfaceC1113zx));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m2094y(EditText editText) {
        return editText.getInputType() != 0;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m2095z(gx2 gx2Var) {
        gx2 gx2VarM7005x = gx2Var == null ? null : gx2Var.m3555P().m7005x("__type__");
        return gx2VarM7005x != null && "server_timestamp".equals(gx2VarM7005x.m3557R());
    }

    /* JADX INFO: renamed from: D */
    public abstract Object mo1287D(Intent intent, int i);

    /* JADX INFO: renamed from: k */
    public abstract Intent mo1288k(ks0 ks0Var, Object obj);

    /* JADX INFO: renamed from: w */
    public ja2 mo1289w(ks0 ks0Var, Object obj) {
        return null;
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: b */
    public void mo2096b() {
    }

    @Override // p000.f03
    /* JADX INFO: renamed from: c */
    public void mo2097c() {
    }
}
