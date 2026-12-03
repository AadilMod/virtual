package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class xk1 {

    /* JADX INFO: renamed from: a */
    public static final C0643nh f14465a = new C0643nh();

    /* JADX INFO: renamed from: b */
    public static final wf1 f14466b = new wf1(3);

    /* JADX INFO: renamed from: c */
    public static final C0488ja f14467c = new C0488ja(26);

    /* JADX INFO: renamed from: d */
    public static final int[] f14468d = new int[0];

    /* JADX INFO: renamed from: e */
    public static final so3 f14469e = new so3(lk3.class, new sk3(3));

    /* JADX INFO: renamed from: f */
    public static final qo3 f14470f = new qo3("type.googleapis.com/google.crypto.tink.XAesGcmKey", new tk3(3));

    /* JADX INFO: renamed from: g */
    public static final ao3 f14471g = new ao3(ik3.class, new uk3(3));

    /* JADX INFO: renamed from: h */
    public static final yn3 f14472h = new yn3("type.googleapis.com/google.crypto.tink.XAesGcmKey", new rk3(4));

    /* JADX INFO: renamed from: A */
    public static void m8566A(int i, C0964vw c0964vw, C0621mw c0621mw, C0964vw c0964vw2, boolean z) {
        float f = c0964vw2.f13593c0;
        C0438hw c0438hw = c0964vw2.f13569H;
        int iM3895d = c0438hw.m3895d() + c0438hw.f5256f.m3894c();
        C0438hw c0438hw2 = c0964vw2.f13571J;
        int iM3894c = c0438hw2.f5256f.m3894c() - c0438hw2.m3895d();
        if (iM3894c >= iM3895d) {
            int iM8074o = c0964vw2.m8074o();
            if (c0964vw2.f13599f0 != 8) {
                int i2 = c0964vw2.f13620r;
                if (i2 == 2) {
                    iM8074o = (int) (c0964vw2.f13593c0 * 0.5f * (c0964vw instanceof C1001ww ? c0964vw.m8074o() : c0964vw.f13580S.m8074o()));
                } else if (i2 == 0) {
                    iM8074o = iM3894c - iM3895d;
                }
                iM8074o = Math.max(c0964vw2.f13623u, iM8074o);
                int i3 = c0964vw2.f13624v;
                if (i3 > 0) {
                    iM8074o = Math.min(i3, iM8074o);
                }
            }
            int i4 = iM3895d + ((int) ((f * ((iM3894c - iM3895d) - iM8074o)) + 0.5f));
            c0964vw2.m8056F(i4, iM8074o + i4);
            m8593k(i + 1, c0621mw, c0964vw2, z);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m8567B(int i, C0621mw c0621mw, C0964vw c0964vw) {
        float f = c0964vw.f13595d0;
        C0438hw c0438hw = c0964vw.f13570I;
        int iM3894c = c0438hw.f5256f.m3894c();
        C0438hw c0438hw2 = c0964vw.f13572K;
        int iM3894c2 = c0438hw2.f5256f.m3894c();
        int iM3895d = c0438hw.m3895d() + iM3894c;
        int iM3895d2 = iM3894c2 - c0438hw2.m3895d();
        if (iM3894c == iM3894c2) {
            f = 0.5f;
        } else {
            iM3894c = iM3895d;
            iM3894c2 = iM3895d2;
        }
        int iM8070i = c0964vw.m8070i();
        int i2 = (iM3894c2 - iM3894c) - iM8070i;
        if (iM3894c > iM3894c2) {
            i2 = (iM3894c - iM3894c2) - iM8070i;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iM3894c + i3;
        int i5 = i4 + iM8070i;
        if (iM3894c > iM3894c2) {
            i4 = iM3894c - i3;
            i5 = i4 - iM8070i;
        }
        c0964vw.m8057G(i4, i5);
        m8573H(i + 1, c0621mw, c0964vw);
    }

    /* JADX INFO: renamed from: C */
    public static void m8568C(int i, C0964vw c0964vw, C0621mw c0621mw, C0964vw c0964vw2) {
        float f = c0964vw2.f13595d0;
        C0438hw c0438hw = c0964vw2.f13570I;
        int iM3895d = c0438hw.m3895d() + c0438hw.f5256f.m3894c();
        C0438hw c0438hw2 = c0964vw2.f13572K;
        int iM3894c = c0438hw2.f5256f.m3894c() - c0438hw2.m3895d();
        if (iM3894c >= iM3895d) {
            int iM8070i = c0964vw2.m8070i();
            if (c0964vw2.f13599f0 != 8) {
                int i2 = c0964vw2.f13621s;
                if (i2 == 2) {
                    iM8070i = (int) (f * 0.5f * (c0964vw instanceof C1001ww ? c0964vw.m8070i() : c0964vw.f13580S.m8070i()));
                } else if (i2 == 0) {
                    iM8070i = iM3894c - iM3895d;
                }
                iM8070i = Math.max(c0964vw2.f13626x, iM8070i);
                int i3 = c0964vw2.f13627y;
                if (i3 > 0) {
                    iM8070i = Math.min(i3, iM8070i);
                }
            }
            int i4 = iM3895d + ((int) ((f * ((iM3894c - iM3895d) - iM8070i)) + 0.5f));
            c0964vw2.m8057G(i4, iM8070i + i4);
            m8573H(i + 1, c0621mw, c0964vw2);
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m8569D(Context context) {
        try {
            x03.INSTANCE.getClass();
            String str = "free";
            String str2 = x03.m8442j(context) == w03.ACTIVE ? "vip" : "free";
            if (!str2.equals("vip")) {
                str = "vip";
            }
            int i = 0;
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("push_topics", 0);
            if (mb1.m5298b(sharedPreferences.getString("tier", null), str2)) {
                return;
            }
            Task taskOnSuccessTask = m8588f().f2467i.onSuccessTask(new sn0(str2, i));
            C0613mo c0613mo = new C0613mo(sharedPreferences, str2, str, 3);
            int i2 = 6;
            taskOnSuccessTask.addOnSuccessListener(new ij1(c0613mo, i2)).addOnFailureListener(new sn0(str2, i2)).getClass();
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return;
            }
            C0661nz.m5721S(file2, "PUSH", "syncTier failed", th);
        }
    }

    /* JADX INFO: renamed from: E */
    public static int m8570E(int i) {
        if (48 <= i && i <= 57) {
            return i - 48;
        }
        if (97 <= i && i <= 102) {
            return i - 87;
        }
        if (65 > i || i > 70) {
            return -1;
        }
        return i - 55;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m8571F(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }

    /* JADX INFO: renamed from: G */
    public static void m8572G(int i, String str) {
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }

    /* JADX INFO: renamed from: H */
    public static void m8573H(int i, C0621mw c0621mw, C0964vw c0964vw) {
        boolean z;
        C0438hw c0438hw;
        C0438hw c0438hw2;
        C0438hw c0438hw3;
        C0438hw c0438hw4;
        if (c0964vw.f13614n) {
            return;
        }
        if (!(c0964vw instanceof C1001ww) && c0964vw.m8083x() && m8584b(c0964vw)) {
            C1001ww.m8361R(c0964vw, c0621mw, new C0643nh());
        }
        C0438hw c0438hwMo8068g = c0964vw.mo8068g(3);
        C0438hw c0438hwMo8068g2 = c0964vw.mo8068g(5);
        int iM3894c = c0438hwMo8068g.m3894c();
        int iM3894c2 = c0438hwMo8068g2.m3894c();
        HashSet<C0438hw> hashSet = c0438hwMo8068g.f5251a;
        if (hashSet != null && c0438hwMo8068g.f5253c) {
            for (C0438hw c0438hw5 : hashSet) {
                C0964vw c0964vw2 = c0438hw5.f5254d;
                int i2 = i + 1;
                boolean zM8584b = m8584b(c0964vw2);
                C0438hw c0438hw6 = c0964vw2.f13570I;
                C0438hw c0438hw7 = c0964vw2.f13572K;
                if (c0964vw2.m8083x() && zM8584b) {
                    C1001ww.m8361R(c0964vw2, c0621mw, new C0643nh());
                }
                boolean z2 = (c0438hw5 == c0438hw6 && (c0438hw4 = c0438hw7.f5256f) != null && c0438hw4.f5253c) || (c0438hw5 == c0438hw7 && (c0438hw3 = c0438hw6.f5256f) != null && c0438hw3.f5253c);
                int i3 = c0964vw2.f13617o0[1];
                if (i3 != 3 || zM8584b) {
                    if (!c0964vw2.m8083x()) {
                        if (c0438hw5 == c0438hw6 && c0438hw7.f5256f == null) {
                            int iM3895d = c0438hw6.m3895d() + iM3894c;
                            c0964vw2.m8057G(iM3895d, c0964vw2.m8070i() + iM3895d);
                            m8573H(i2, c0621mw, c0964vw2);
                        } else if (c0438hw5 == c0438hw7 && c0438hw6.f5256f == null) {
                            int iM3895d2 = iM3894c - c0438hw7.m3895d();
                            c0964vw2.m8057G(iM3895d2 - c0964vw2.m8070i(), iM3895d2);
                            m8573H(i2, c0621mw, c0964vw2);
                        } else if (z2 && !c0964vw2.m8082w()) {
                            m8567B(i2, c0621mw, c0964vw2);
                        }
                    }
                } else if (i3 == 3 && c0964vw2.f13627y >= 0 && c0964vw2.f13626x >= 0 && (c0964vw2.f13599f0 == 8 || (c0964vw2.f13621s == 0 && c0964vw2.f13583V == 0.0f))) {
                    if (!c0964vw2.m8082w() && z2 && !c0964vw2.m8082w()) {
                        m8568C(i2, c0964vw, c0621mw, c0964vw2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (c0964vw instanceof z01) {
            return;
        }
        HashSet<C0438hw> hashSet2 = c0438hwMo8068g2.f5251a;
        if (hashSet2 != null && c0438hwMo8068g2.f5253c) {
            for (C0438hw c0438hw8 : hashSet2) {
                C0964vw c0964vw3 = c0438hw8.f5254d;
                int i4 = i + 1;
                boolean zM8584b2 = m8584b(c0964vw3);
                C0438hw c0438hw9 = c0964vw3.f13570I;
                C0438hw c0438hw10 = c0964vw3.f13572K;
                if (c0964vw3.m8083x() && zM8584b2) {
                    C1001ww.m8361R(c0964vw3, c0621mw, new C0643nh());
                }
                boolean z4 = (c0438hw8 == c0438hw9 && (c0438hw2 = c0438hw10.f5256f) != null && c0438hw2.f5253c) || (c0438hw8 == c0438hw10 && (c0438hw = c0438hw9.f5256f) != null && c0438hw.f5253c);
                int i5 = c0964vw3.f13617o0[1];
                if (i5 != 3 || zM8584b2) {
                    if (!c0964vw3.m8083x()) {
                        if (c0438hw8 == c0438hw9 && c0438hw10.f5256f == null) {
                            int iM3895d3 = c0438hw9.m3895d() + iM3894c2;
                            c0964vw3.m8057G(iM3895d3, c0964vw3.m8070i() + iM3895d3);
                            m8573H(i4, c0621mw, c0964vw3);
                        } else if (c0438hw8 == c0438hw10 && c0438hw9.f5256f == null) {
                            int iM3895d4 = iM3894c2 - c0438hw10.m3895d();
                            c0964vw3.m8057G(iM3895d4 - c0964vw3.m8070i(), iM3895d4);
                            m8573H(i4, c0621mw, c0964vw3);
                        } else if (z4 && !c0964vw3.m8082w()) {
                            m8567B(i4, c0621mw, c0964vw3);
                        }
                    }
                } else if (i5 == 3 && c0964vw3.f13627y >= 0 && c0964vw3.f13626x >= 0 && (c0964vw3.f13599f0 == 8 || (c0964vw3.f13621s == 0 && c0964vw3.f13583V == 0.0f))) {
                    if (!c0964vw3.m8082w() && z4 && !c0964vw3.m8082w()) {
                        m8568C(i4, c0964vw, c0621mw, c0964vw3);
                    }
                }
            }
        }
        C0438hw c0438hwMo8068g3 = c0964vw.mo8068g(6);
        if (c0438hwMo8068g3.f5251a != null && c0438hwMo8068g3.f5253c) {
            int iM3894c3 = c0438hwMo8068g3.m3894c();
            for (C0438hw c0438hw11 : c0438hwMo8068g3.f5251a) {
                C0964vw c0964vw4 = c0438hw11.f5254d;
                int i6 = i + 1;
                boolean zM8584b3 = m8584b(c0964vw4);
                C0438hw c0438hw12 = c0964vw4.f13573L;
                if (c0964vw4.m8083x() && zM8584b3) {
                    C1001ww.m8361R(c0964vw4, c0621mw, new C0643nh());
                }
                if (c0964vw4.f13617o0[z3 ? 1 : 0] != 3 || zM8584b3) {
                    if (!c0964vw4.m8083x()) {
                        if (c0438hw11 == c0438hw12) {
                            int iM3895d5 = c0438hw11.m3895d() + iM3894c3;
                            if (c0964vw4.f13566E) {
                                int i7 = iM3895d5 - c0964vw4.f13587Z;
                                int i8 = c0964vw4.f13582U + i7;
                                c0964vw4.f13586Y = i7;
                                c0964vw4.f13570I.m3900i(i7);
                                c0964vw4.f13572K.m3900i(i8);
                                c0438hw12.m3900i(iM3895d5);
                                z = z3 ? 1 : 0;
                                c0964vw4.f13610l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            m8573H(i6, c0621mw, c0964vw4);
                        }
                        z3 = z;
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        c0964vw.f13614n = z3;
    }

    /* JADX INFO: renamed from: J */
    public static void m8574J(StringBuilder sb, HashMap map) {
        sb.append("{");
        boolean z = true;
        for (String str : map.keySet()) {
            if (!z) {
                sb.append(",");
            }
            String str2 = (String) map.get(str);
            sb.append("\"");
            sb.append(str);
            sb.append("\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append("\"");
                sb.append(str2);
                sb.append("\"");
            }
            z = false;
        }
        sb.append("}");
    }

    /* JADX INFO: renamed from: K */
    public static void m8575K(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: L */
    public static void m8576L(ByteArrayOutputStream byteArrayOutputStream, int i) {
        m8575K(byteArrayOutputStream, i, 2);
    }

    /* JADX INFO: renamed from: M */
    public static ry0 m8577M(ik3 ik3Var) throws GeneralSecurityException {
        pg3 pg3Var;
        x93 x93VarM8772v = y93.m8772v();
        byte[] bArrM7231b = ((sa3) ik3Var.f5640j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        x93VarM8772v.m5854c();
        y93.m8774z((y93) x93VarM8772v.f8956b, gd3VarM3685y);
        ba3 ba3VarM1368v = ca3.m1368v();
        lk3 lk3Var = ik3Var.f5639i;
        int i = lk3Var.f7327b;
        ba3VarM1368v.m5854c();
        ((ca3) ba3VarM1368v.f8956b).zzd = i;
        ca3 ca3Var = (ca3) ba3VarM1368v.m5853b();
        x93VarM8772v.m5854c();
        y93.m8771A((y93) x93VarM8772v.f8956b, ca3Var);
        gd3 gd3VarM1022d = ((y93) x93VarM8772v.m5853b()).m1022d();
        mg3 mg3Var = mg3.f7773d;
        ji3 ji3Var = lk3Var.f7326a;
        if (ji3Var == ji3.f6206i) {
            pg3Var = pg3.f10317c;
        } else {
            if (ji3Var != ji3.f6207j) {
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(ji3Var.f6216b));
            }
            pg3Var = pg3.f10319e;
        }
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.XAesGcmKey", gd3VarM1022d, mg3Var, pg3Var, ik3Var.f5642l);
    }

    /* JADX INFO: renamed from: N */
    public static final sd3 m8578N(Object obj, long j) {
        sd3 sd3Var = (sd3) pe3.m6459d(obj, j);
        if (((cd3) sd3Var).f1661a) {
            return sd3Var;
        }
        ce3 ce3Var = (ce3) sd3Var;
        int i = ce3Var.f1675c;
        ce3 ce3VarM1381d = ce3Var.m1381d(i == 0 ? 10 : i + i);
        pe3.m6465j(obj, j, ce3VarM1381d);
        return ce3VarM1381d;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m8579O(int i) {
        Boolean bool;
        if (i - 1 == 0) {
            return !il3.m4154a();
        }
        if (!il3.m4154a()) {
            return true;
        }
        try {
            bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            il3.f5656a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: P */
    public static za3 m8580P(lk3 lk3Var) throws GeneralSecurityException {
        pg3 pg3Var;
        ji3 ji3Var = lk3Var.f7326a;
        if (ji3Var == ji3.f6206i) {
            pg3Var = pg3.f10317c;
        } else {
            if (ji3Var != ji3.f6207j) {
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(ji3Var.f6216b));
            }
            pg3Var = pg3.f10319e;
        }
        z93 z93VarM133v = aa3.m133v();
        ba3 ba3VarM1368v = ca3.m1368v();
        int i = lk3Var.f7327b;
        ba3VarM1368v.m5854c();
        ((ca3) ba3VarM1368v.f8956b).zzd = i;
        ca3 ca3Var = (ca3) ba3VarM1368v.m5853b();
        z93VarM133v.m5854c();
        aa3.m135y((aa3) z93VarM133v.f8956b, ca3Var);
        return za3.m9098b("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((aa3) z93VarM133v.m5853b()).m1022d(), pg3Var);
    }

    /* JADX INFO: renamed from: Q */
    public static ik3 m8581Q(ry0 ry0Var) throws GeneralSecurityException {
        ji3 ji3Var;
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            pt1.m6581o("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            y93 y93VarM8773w = y93.m8773w(hd3Var, md3.f7734a);
            if (y93VarM8773w.m8775u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (y93VarM8773w.m8777y().mo2674q() != 32) {
                throw new GeneralSecurityException("Only 32 byte key size is accepted");
            }
            pg3 pg3Var = (pg3) ry0Var.f11745e;
            if (pg3Var == pg3.f10317c) {
                ji3Var = ji3.f6206i;
            } else {
                if (pg3Var != pg3.f10319e) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
                }
                ji3Var = ji3.f6207j;
            }
            return ik3.m4142P(lk3.m5097b(ji3Var, y93VarM8773w.m8776x().m1371u()), new z42(sa3.m7230a(y93VarM8773w.m8777y().m3687B())), (Integer) ry0Var.f11746f);
        } catch (vd3 unused) {
            xv2.m8669l("Parsing XAesGcmKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: R */
    public static lk3 m8582R(za3 za3Var) throws GeneralSecurityException {
        ji3 ji3Var;
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            pt1.m6581o("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            aa3 aa3VarM134w = aa3.m134w(hd3Var, md3.f7734a);
            if (aa3VarM134w.m137u() != 0) {
                xv2.m8669l("Only version 0 parameters are accepted");
                return null;
            }
            pg3 pg3Var = (pg3) za3Var.f15364d;
            if (pg3Var == pg3.f10317c) {
                ji3Var = ji3.f6206i;
            } else {
                if (pg3Var != pg3.f10319e) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
                }
                ji3Var = ji3.f6207j;
            }
            return lk3.m5097b(ji3Var, aa3VarM134w.m138x().m1371u());
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0914uj m8583a(int i, EnumC0839sj enumC0839sj, int i2) {
        int i3 = i2 & 2;
        EnumC0839sj enumC0839sj2 = EnumC0839sj.f11980a;
        if (i3 != 0) {
            enumC0839sj = enumC0839sj2;
        }
        if (i == -2) {
            if (enumC0839sj != enumC0839sj2) {
                return new C0814rv(1, enumC0839sj);
            }
            InterfaceC0501jn.f6273h.getClass();
            return new C0914uj(C0465in.f5670b);
        }
        if (i == -1) {
            if (enumC0839sj == enumC0839sj2) {
                return new C0814rv(1, EnumC0839sj.f11981b);
            }
            pt1.m6581o("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return enumC0839sj == enumC0839sj2 ? new C0914uj(0) : new C0814rv(1, enumC0839sj);
        }
        if (i != Integer.MAX_VALUE) {
            return enumC0839sj == enumC0839sj2 ? new C0914uj(i) : new C0814rv(i, enumC0839sj);
        }
        return new C0914uj(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8584b(C0964vw c0964vw) {
        int[] iArr = c0964vw.f13617o0;
        int i = iArr[0];
        int i2 = iArr[1];
        C0964vw c0964vw2 = c0964vw.f13580S;
        C1001ww c1001ww = c0964vw2 != null ? (C1001ww) c0964vw2 : null;
        if (c1001ww != null) {
            int i3 = c1001ww.f13617o0[0];
        }
        if (c1001ww != null) {
            int i4 = c1001ww.f13617o0[1];
        }
        boolean z = i == 1 || c0964vw.mo3382y() || i == 2 || (i == 3 && c0964vw.f13620r == 0 && c0964vw.f13583V == 0.0f && c0964vw.m8077r(0)) || (i == 3 && c0964vw.f13620r == 1 && c0964vw.m8078s(0, c0964vw.m8074o()));
        boolean z2 = i2 == 1 || c0964vw.mo3383z() || i2 == 2 || (i2 == 3 && c0964vw.f13621s == 0 && c0964vw.f13583V == 0.0f && c0964vw.m8077r(1)) || (i2 == 3 && c0964vw.f13621s == 1 && c0964vw.m8078s(1, c0964vw.m8070i()));
        return (c0964vw.f13583V > 0.0f && (z || z2)) || (z && z2);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m8585c(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m8586d(int i, int i2) {
        int i3 = i < 0 ? 5 : 0;
        if (i == 10) {
            i3 |= 1;
        }
        if (i2 < 0) {
            i3 |= 10;
        }
        if (i2 == 10) {
            i3 |= 2;
        }
        return m8596n(i) != m8596n(i2) ? i3 | 16 : i3 | 32;
    }

    /* JADX INFO: renamed from: e */
    public static void m8587e(int i, StringBuilder sb) {
        if (i > 255 ? ho3.m3806j(cu2.f2593I, i) || ho3.m3806j(cu2.f2596J, i) || ho3.m3806j(cu2.f2599K, i) || ho3.m3806j(cu2.f2581E, i) || ho3.m3806j(cu2.f2584F, i) : (i >= 32 && i < 127) || (i >= 161 && i != 173)) {
            if ("\\.+*?()|[]{}^$".indexOf((char) i) >= 0) {
                sb.append('\\');
            }
            sb.appendCodePoint(i);
            return;
        }
        if (i == 12) {
            sb.append("\\f");
            return;
        }
        if (i == 13) {
            sb.append("\\r");
            return;
        }
        if (i == 34) {
            sb.append("\\\"");
            return;
        }
        if (i == 92) {
            sb.append("\\\\");
            return;
        }
        switch (i) {
            case 8:
                sb.append("\\b");
                break;
            case 9:
                sb.append("\\t");
                break;
            case 10:
                sb.append("\\n");
                break;
            default:
                String hexString = Integer.toHexString(i);
                if (i >= 256) {
                    sb.append("\\x{");
                    sb.append(hexString);
                    sb.append('}');
                } else {
                    sb.append("\\x");
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public static FirebaseMessaging m8588f() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = FirebaseMessaging.getInstance(hm0.m3758e());
        }
        firebaseMessaging.getClass();
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: g */
    public static r13 m8589g(C0964vw c0964vw, int i, ArrayList arrayList, r13 r13Var) {
        int i2;
        int i3 = i == 0 ? c0964vw.f13613m0 : c0964vw.f13615n0;
        if (i3 != -1 && (r13Var == null || i3 != r13Var.f11327b)) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                r13 r13Var2 = (r13) arrayList.get(i4);
                if (r13Var2.f11327b == i3) {
                    if (r13Var != null) {
                        r13Var.m6887c(i, r13Var2);
                        arrayList.remove(r13Var);
                    }
                    r13Var = r13Var2;
                    break;
                }
            }
        } else if (i3 != -1) {
            return r13Var;
        }
        if (r13Var == null) {
            if (c0964vw instanceof C0385gg) {
                C0385gg c0385gg = (C0385gg) c0964vw;
                int i5 = 0;
                while (true) {
                    if (i5 >= c0385gg.f4487q0) {
                        i2 = -1;
                        break;
                    }
                    C0964vw c0964vw2 = c0385gg.f4486p0[i5];
                    if ((i == 0 && (i2 = c0964vw2.f13613m0) != -1) || (i == 1 && (i2 = c0964vw2.f13615n0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        r13 r13Var3 = (r13) arrayList.get(i6);
                        if (r13Var3.f11327b == i2) {
                            r13Var = r13Var3;
                            break;
                        }
                    }
                }
            }
            if (r13Var == null) {
                r13Var = new r13();
                r13Var.f11326a = new ArrayList();
                r13Var.f11329d = null;
                r13Var.f11330e = -1;
                int i7 = r13.f11325f;
                r13.f11325f = i7 + 1;
                r13Var.f11327b = i7;
                r13Var.f11328c = i;
            }
            arrayList.add(r13Var);
        }
        ArrayList arrayList2 = r13Var.f11326a;
        if (arrayList2.contains(c0964vw)) {
            return r13Var;
        }
        arrayList2.add(c0964vw);
        if (c0964vw instanceof z01) {
            z01 z01Var = (z01) c0964vw;
            z01Var.f15190s0.m3893b(z01Var.f15191t0 == 0 ? 1 : 0, r13Var, arrayList);
        }
        int i8 = r13Var.f11327b;
        if (i == 0) {
            c0964vw.f13613m0 = i8;
            c0964vw.f13569H.m3893b(i, r13Var, arrayList);
            c0964vw.f13571J.m3893b(i, r13Var, arrayList);
        } else {
            c0964vw.f13615n0 = i8;
            c0964vw.f13570I.m3893b(i, r13Var, arrayList);
            c0964vw.f13573L.m3893b(i, r13Var, arrayList);
            c0964vw.f13572K.m3893b(i, r13Var, arrayList);
        }
        c0964vw.f13576O.m3893b(i, r13Var, arrayList);
        return r13Var;
    }

    /* JADX INFO: renamed from: h */
    public static Drawable m8590h(Context context, int i) {
        return u82.m7657c().m7661d(context, i);
    }

    /* JADX INFO: renamed from: i */
    public static d10 m8591i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        d10 d10VarM2143c;
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        int i2 = 4;
        Object obj = null;
        int i3 = 0;
        if (attributeValue != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i4 = typedValue.type;
            if (i4 >= 28 && i4 <= 31) {
                return new d10(obj, typedValue.data, i2, obj);
            }
            try {
                d10VarM2143c = d10.m2143c(typedArray.getResourceId(i, 0), theme, typedArray.getResources());
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                d10VarM2143c = null;
            }
            if (d10VarM2143c != null) {
                return d10VarM2143c;
            }
        }
        return new d10(obj, i3, i2, obj);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m8592j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: k */
    public static void m8593k(int i, C0621mw c0621mw, C0964vw c0964vw, boolean z) {
        C0438hw c0438hw;
        C0438hw c0438hw2;
        boolean z2;
        C0438hw c0438hw3;
        C0438hw c0438hw4;
        if (c0964vw.f13612m) {
            return;
        }
        if (!(c0964vw instanceof C1001ww) && c0964vw.m8083x() && m8584b(c0964vw)) {
            C1001ww.m8361R(c0964vw, c0621mw, new C0643nh());
        }
        C0438hw c0438hwMo8068g = c0964vw.mo8068g(2);
        C0438hw c0438hwMo8068g2 = c0964vw.mo8068g(4);
        int iM3894c = c0438hwMo8068g.m3894c();
        int iM3894c2 = c0438hwMo8068g2.m3894c();
        HashSet<C0438hw> hashSet = c0438hwMo8068g.f5251a;
        if (hashSet != null && c0438hwMo8068g.f5253c) {
            for (C0438hw c0438hw5 : hashSet) {
                C0964vw c0964vw2 = c0438hw5.f5254d;
                int i2 = i + 1;
                boolean zM8584b = m8584b(c0964vw2);
                C0438hw c0438hw6 = c0964vw2.f13569H;
                C0438hw c0438hw7 = c0964vw2.f13571J;
                if (c0964vw2.m8083x() && zM8584b) {
                    z2 = true;
                    C1001ww.m8361R(c0964vw2, c0621mw, new C0643nh());
                } else {
                    z2 = true;
                }
                boolean z3 = ((c0438hw5 == c0438hw6 && (c0438hw4 = c0438hw7.f5256f) != null && c0438hw4.f5253c) || (c0438hw5 == c0438hw7 && (c0438hw3 = c0438hw6.f5256f) != null && c0438hw3.f5253c)) ? z2 : false;
                int i3 = c0964vw2.f13617o0[0];
                if (i3 != 3 || zM8584b) {
                    if (!c0964vw2.m8083x()) {
                        if (c0438hw5 == c0438hw6 && c0438hw7.f5256f == null) {
                            int iM3895d = c0438hw6.m3895d() + iM3894c;
                            c0964vw2.m8056F(iM3895d, c0964vw2.m8074o() + iM3895d);
                            m8593k(i2, c0621mw, c0964vw2, z);
                        } else if (c0438hw5 == c0438hw7 && c0438hw6.f5256f == null) {
                            int iM3895d2 = iM3894c - c0438hw7.m3895d();
                            c0964vw2.m8056F(iM3895d2 - c0964vw2.m8074o(), iM3895d2);
                            m8593k(i2, c0621mw, c0964vw2, z);
                        } else if (z3 && !c0964vw2.m8081v()) {
                            m8608z(i2, c0621mw, c0964vw2, z);
                        }
                    }
                } else if (i3 == 3 && c0964vw2.f13624v >= 0 && c0964vw2.f13623u >= 0 && (c0964vw2.f13599f0 == 8 || (c0964vw2.f13620r == 0 && c0964vw2.f13583V == 0.0f))) {
                    if (!c0964vw2.m8081v() && z3 && !c0964vw2.m8081v()) {
                        m8566A(i2, c0964vw, c0621mw, c0964vw2, z);
                    }
                }
            }
        }
        if (c0964vw instanceof z01) {
            return;
        }
        HashSet<C0438hw> hashSet2 = c0438hwMo8068g2.f5251a;
        if (hashSet2 != null && c0438hwMo8068g2.f5253c) {
            for (C0438hw c0438hw8 : hashSet2) {
                C0964vw c0964vw3 = c0438hw8.f5254d;
                int i4 = i + 1;
                boolean zM8584b2 = m8584b(c0964vw3);
                C0438hw c0438hw9 = c0964vw3.f13569H;
                C0438hw c0438hw10 = c0964vw3.f13571J;
                if (c0964vw3.m8083x() && zM8584b2) {
                    C1001ww.m8361R(c0964vw3, c0621mw, new C0643nh());
                }
                boolean z4 = (c0438hw8 == c0438hw9 && (c0438hw2 = c0438hw10.f5256f) != null && c0438hw2.f5253c) || (c0438hw8 == c0438hw10 && (c0438hw = c0438hw9.f5256f) != null && c0438hw.f5253c);
                int i5 = c0964vw3.f13617o0[0];
                if (i5 != 3 || zM8584b2) {
                    if (!c0964vw3.m8083x()) {
                        if (c0438hw8 == c0438hw9 && c0438hw10.f5256f == null) {
                            int iM3895d3 = c0438hw9.m3895d() + iM3894c2;
                            c0964vw3.m8056F(iM3895d3, c0964vw3.m8074o() + iM3895d3);
                            m8593k(i4, c0621mw, c0964vw3, z);
                        } else if (c0438hw8 == c0438hw10 && c0438hw9.f5256f == null) {
                            int iM3895d4 = iM3894c2 - c0438hw10.m3895d();
                            c0964vw3.m8056F(iM3895d4 - c0964vw3.m8074o(), iM3895d4);
                            m8593k(i4, c0621mw, c0964vw3, z);
                        } else if (z4 && !c0964vw3.m8081v()) {
                            m8608z(i4, c0621mw, c0964vw3, z);
                        }
                    }
                } else if (i5 == 3 && c0964vw3.f13624v >= 0 && c0964vw3.f13623u >= 0) {
                    if (c0964vw3.f13599f0 == 8 || (c0964vw3.f13620r == 0 && c0964vw3.f13583V == 0.0f)) {
                        if (!c0964vw3.m8081v() && z4 && !c0964vw3.m8081v()) {
                            m8566A(i4, c0964vw, c0621mw, c0964vw3, z);
                        }
                    }
                }
            }
        }
        c0964vw.f13612m = true;
    }

    /* JADX INFO: renamed from: l */
    public static int m8594l(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        pt1.m6581o(hl0.m3740e(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public static void m8595m(Context context) {
        try {
            int i = 0;
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("push_topics", 0);
            if (!sharedPreferences.getBoolean("all_done", false)) {
                m8588f().f2467i.onSuccessTask(new sn0("all", i)).addOnSuccessListener(new ij1(new C0782r(sharedPreferences, 13), 5)).addOnFailureListener(new pt1(4));
            }
            m8600r(context);
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return;
            }
            C0661nz.m5721S(file2, "PUSH", "init failed", th);
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m8596n(int i) {
        if (65 <= i && i <= 90) {
            return true;
        }
        if (97 > i || i > 122) {
            return (48 <= i && i <= 57) || i == 95;
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m8597o(int i) {
        if (48 <= i && i <= 57) {
            return true;
        }
        if (65 > i || i > 90) {
            return 97 <= i && i <= 122;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static TypedArray m8598p(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX INFO: renamed from: q */
    public static void m8599q(Context context, String str) {
        context.getClass();
        str.getClass();
        if (al2.m260O(str)) {
            return;
        }
        try {
            int i = 0;
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("push_topics", 0);
            sharedPreferences.edit().putLong("launch_".concat(str), System.currentTimeMillis()).apply();
            if (!sharedPreferences.getBoolean("sub_".concat(str), false)) {
                FirebaseMessaging firebaseMessagingM8588f = m8588f();
                Pattern patternCompile = Pattern.compile("[^a-zA-Z0-9-_.~%]");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(str).replaceAll("_");
                strReplaceAll.getClass();
                firebaseMessagingM8588f.f2467i.onSuccessTask(new sn0(strReplaceAll, i)).addOnSuccessListener(new ij1(new v12(sharedPreferences, str, 0), 4)).addOnFailureListener(new sn0(str, 5));
            }
            m8600r(context);
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return;
            }
            C0661nz.m5721S(file2, "PUSH", "onGameLaunched failed", th);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m8600r(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("push_topics", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, ?> all = sharedPreferences.getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            key.getClass();
            if (il2.m4153G(key, "launch_", false)) {
                Long l = value instanceof Long ? (Long) value : null;
                if (l != null && jCurrentTimeMillis - l.longValue() > 604800000) {
                    String strM267V = al2.m267V(key, "launch_");
                    FirebaseMessaging firebaseMessagingM8588f = m8588f();
                    Pattern patternCompile = Pattern.compile("[^a-zA-Z0-9-_.~%]");
                    patternCompile.getClass();
                    String strReplaceAll = patternCompile.matcher(strM267V).replaceAll("_");
                    strReplaceAll.getClass();
                    int i = 7;
                    firebaseMessagingM8588f.f2467i.onSuccessTask(new sn0(strReplaceAll, 1)).addOnSuccessListener(new ij1(new v12(sharedPreferences, strM267V, 1), i)).addOnFailureListener(new sn0(strM267V, i));
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static byte[] m8601s(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                C0933v1.m7860g(hl0.m3740e(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m8602t(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    public static long m8603u(InputStream inputStream, int i) {
        byte[] bArrM8601s = m8601s(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrM8601s[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    /* JADX INFO: renamed from: v */
    public static void m8604v(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: w */
    public static void m8605w(Context context) {
        int i = 0;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("push_topics", 0);
        Set<String> setKeySet = sharedPreferences.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            str.getClass();
            if (il2.m4153G(str, "launch_", false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            str2.getClass();
            arrayList2.add(al2.m267V(str2, "launch_"));
        }
        sharedPreferences.edit().clear().apply();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            sharedPreferences.edit().putLong(li2.m5067h("launch_", (String) obj3), System.currentTimeMillis()).apply();
        }
        m8595m(context);
        m8569D(context);
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj4 = arrayList2.get(i);
            i++;
            m8599q(context, (String) obj4);
        }
    }

    /* JADX INFO: renamed from: x */
    public static e62 m8606x(e62 e62Var) {
        ArrayList arrayList;
        if (e62Var == null) {
            return null;
        }
        int i = 0;
        switch (li2.m5079t(e62Var.f3347a)) {
            case 12:
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                e62 e62Var2 = e62Var;
                int i2 = 0;
                while (true) {
                    e62[] e62VarArr = e62Var.f3349c;
                    if (i2 >= e62VarArr.length) {
                        return e62Var2;
                    }
                    e62 e62Var3 = e62VarArr[i2];
                    e62 e62VarM8606x = m8606x(e62Var3);
                    if (e62Var2 == e62Var && e62VarM8606x != e62Var3) {
                        e62Var2 = new e62();
                        e62Var2.f3347a = e62Var.f3347a;
                        e62Var2.f3348b = e62Var.f3348b;
                        e62Var2.f3349c = e62Var.f3349c;
                        e62Var2.f3351e = e62Var.f3351e;
                        e62Var2.f3352f = e62Var.f3352f;
                        e62Var2.f3353g = e62Var.f3353g;
                        e62Var2.f3354h = e62Var.f3354h;
                        e62Var2.f3355i = e62Var.f3355i;
                        e62Var2.f3350d = null;
                        e62[] e62VarArr2 = e62Var.f3349c;
                        e62Var2.f3349c = cw1.m2025C(e62VarArr2, 0, e62VarArr2.length);
                    }
                    if (e62Var2 != e62Var) {
                        e62Var2.f3349c[i2] = e62VarM8606x;
                    }
                    i2++;
                }
                break;
            case 13:
            case NativeBridge.STR_DF_PROJECT /* 14 */:
            case 15:
                return m8607y(e62Var.f3347a, e62Var.f3348b, m8606x(e62Var.f3349c[0]), e62Var);
            case 16:
                if (e62Var.f3351e == 0 && e62Var.f3352f == 0) {
                    return new e62(2);
                }
                e62 e62VarM8606x2 = m8606x(e62Var.f3349c[0]);
                int i3 = e62Var.f3352f;
                int i4 = e62Var.f3351e;
                if (i3 == -1) {
                    if (i4 == 0) {
                        return m8607y(14, e62Var.f3348b, e62VarM8606x2, null);
                    }
                    if (i4 == 1) {
                        return m8607y(15, e62Var.f3348b, e62VarM8606x2, null);
                    }
                    e62 e62Var4 = new e62(18);
                    ArrayList arrayList2 = new ArrayList();
                    while (i < e62Var.f3351e - 1) {
                        arrayList2.add(e62VarM8606x2);
                        i++;
                    }
                    arrayList2.add(m8607y(15, e62Var.f3348b, e62VarM8606x2, null));
                    e62Var4.f3349c = (e62[]) arrayList2.toArray(new e62[arrayList2.size()]);
                    return e62Var4;
                }
                if (i4 == 1 && i3 == 1) {
                    return e62VarM8606x2;
                }
                if (i4 > 0) {
                    arrayList = new ArrayList();
                    while (i < e62Var.f3351e) {
                        arrayList.add(e62VarM8606x2);
                        i++;
                    }
                } else {
                    arrayList = null;
                }
                if (e62Var.f3352f > e62Var.f3351e) {
                    e62 e62VarM8607y = m8607y(16, e62Var.f3348b, e62VarM8606x2, null);
                    for (int i5 = e62Var.f3351e + 1; i5 < e62Var.f3352f; i5++) {
                        e62 e62Var5 = new e62(18);
                        e62Var5.f3349c = new e62[]{e62VarM8606x2, e62VarM8607y};
                        e62VarM8607y = m8607y(16, e62Var.f3348b, e62Var5, null);
                    }
                    if (arrayList == null) {
                        return e62VarM8607y;
                    }
                    arrayList.add(e62VarM8607y);
                }
                if (arrayList == null) {
                    return new e62(1);
                }
                e62 e62Var6 = new e62(18);
                e62Var6.f3349c = (e62[]) arrayList.toArray(new e62[arrayList.size()]);
                return e62Var6;
            default:
                return e62Var;
        }
    }

    /* JADX INFO: renamed from: y */
    public static e62 m8607y(int i, int i2, e62 e62Var, e62 e62Var2) {
        int i3 = e62Var.f3347a;
        if (i3 == 2 || (i == i3 && (i2 & 32) == (e62Var.f3348b & 32))) {
            return e62Var;
        }
        if (e62Var2 != null && e62Var2.f3347a == i && (e62Var2.f3348b & 32) == (i2 & 32) && e62Var == e62Var2.f3349c[0]) {
            return e62Var2;
        }
        e62 e62Var3 = new e62(i);
        e62Var3.f3348b = i2;
        e62Var3.f3349c = new e62[]{e62Var};
        return e62Var3;
    }

    /* JADX INFO: renamed from: z */
    public static void m8608z(int i, C0621mw c0621mw, C0964vw c0964vw, boolean z) {
        float f = c0964vw.f13593c0;
        C0438hw c0438hw = c0964vw.f13569H;
        int iM3894c = c0438hw.f5256f.m3894c();
        C0438hw c0438hw2 = c0964vw.f13571J;
        int iM3894c2 = c0438hw2.f5256f.m3894c();
        int iM3895d = c0438hw.m3895d() + iM3894c;
        int iM3895d2 = iM3894c2 - c0438hw2.m3895d();
        if (iM3894c == iM3894c2) {
            f = 0.5f;
        } else {
            iM3894c = iM3895d;
            iM3894c2 = iM3895d2;
        }
        int iM8074o = c0964vw.m8074o();
        int i2 = (iM3894c2 - iM3894c) - iM8074o;
        if (iM3894c > iM3894c2) {
            i2 = (iM3894c - iM3894c2) - iM8074o;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iM3894c;
        int i4 = i3 + iM8074o;
        if (iM3894c > iM3894c2) {
            i4 = i3 - iM8074o;
        }
        c0964vw.m8056F(i3, i4);
        m8593k(i + 1, c0621mw, c0964vw, z);
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo590I(Object obj, Object obj2);
}
