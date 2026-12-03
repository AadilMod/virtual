package p000;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.aadil.virtual.R;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class k61 {

    /* JADX INFO: renamed from: A */
    public static boolean f6605A = false;

    /* JADX INFO: renamed from: B */
    public static Method f6606B = null;

    /* JADX INFO: renamed from: C */
    public static boolean f6607C = false;

    /* JADX INFO: renamed from: D */
    public static Field f6608D;

    /* JADX INFO: renamed from: a */
    public static Context f6609a;

    /* JADX INFO: renamed from: b */
    public static Boolean f6610b;

    /* JADX INFO: renamed from: c */
    public static final uw2 f6611c = new uw2(25);

    /* JADX INFO: renamed from: d */
    public static final uw2 f6612d = new uw2(26);

    /* JADX INFO: renamed from: e */
    public static final C0488ja f6613e = new C0488ja(22);

    /* JADX INFO: renamed from: f */
    public static final C0488ja f6614f = new C0488ja(23);

    /* JADX INFO: renamed from: g */
    public static final wf1 f6615g = new wf1(0);

    /* JADX INFO: renamed from: h */
    public static final uw2 f6616h = new uw2(29);

    /* JADX INFO: renamed from: i */
    public static final wf1 f6617i = new wf1(1);

    /* JADX INFO: renamed from: j */
    public static final wf1 f6618j = new wf1(2);

    /* JADX INFO: renamed from: k */
    public static final uw2 f6619k = new uw2(27);

    /* JADX INFO: renamed from: l */
    public static final uw2 f6620l = new uw2(28);

    /* JADX INFO: renamed from: m */
    public static final C0488ja f6621m = new C0488ja(24);

    /* JADX INFO: renamed from: n */
    public static final C0488ja f6622n = new C0488ja(25);

    /* JADX INFO: renamed from: o */
    public static final wf1 f6623o = new wf1(19);

    /* JADX INFO: renamed from: p */
    public static final wf1 f6624p = new wf1(20);

    /* JADX INFO: renamed from: q */
    public static final wf1 f6625q = new wf1(24);

    /* JADX INFO: renamed from: r */
    public static final wf1 f6626r = new wf1(25);

    /* JADX INFO: renamed from: s */
    public static final wf1 f6627s = new wf1(26);

    /* JADX INFO: renamed from: t */
    public static final wf1 f6628t = new wf1(21);

    /* JADX INFO: renamed from: u */
    public static final wf1 f6629u = new wf1(22);

    /* JADX INFO: renamed from: v */
    public static final wf1 f6630v = new wf1(23);

    /* JADX INFO: renamed from: w */
    public static final so3 f6631w = new so3(cj3.class, new rk3(1));

    /* JADX INFO: renamed from: x */
    public static final qo3 f6632x = new qo3("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new sk3(1));

    /* JADX INFO: renamed from: y */
    public static final ao3 f6633y = new ao3(ti3.class, new tk3(1));

    /* JADX INFO: renamed from: z */
    public static final yn3 f6634z = new yn3("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new uk3(1));

    /* JADX INFO: renamed from: A */
    public static za3 m4653A(cj3 cj3Var) throws GeneralSecurityException {
        pg3 pg3VarM4658F = m4658F(cj3Var.f1724b);
        lr3 lr3VarM5420w = mr3.m5420w();
        int i = cj3Var.f1723a;
        lr3VarM5420w.m5854c();
        ((mr3) lr3VarM5420w.f8956b).zzd = i;
        return za3.m9098b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((mr3) lr3VarM5420w.m5853b()).m1022d(), pg3VarM4658F);
    }

    /* JADX INFO: renamed from: B */
    public static ti3 m4654B(ry0 ry0Var) throws GeneralSecurityException {
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            pt1.m6581o("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            kr3 kr3VarM4858w = kr3.m4858w(hd3Var, md3.f7734a);
            if (kr3VarM4858w.m4860u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            int iMo2674q = kr3VarM4858w.m4861x().mo2674q();
            if (iMo2674q != 16 && iMo2674q != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(iMo2674q)));
            }
            cj3 cj3Var = new cj3(iMo2674q, m4659G((pg3) ry0Var.f11745e));
            za3 za3Var = new za3(9, false);
            za3Var.f15362b = cj3Var;
            za3Var.f15363c = new z42(sa3.m7230a(kr3VarM4858w.m4861x().m3687B()));
            za3Var.f15364d = (Integer) ry0Var.f11746f;
            return za3Var.m9104g();
        } catch (vd3 unused) {
            xv2.m8669l("Parsing AesGcmSivKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static int m4655C(int i, int i2, C0379ga c0379ga, byte[] bArr) throws vd3 {
        int iM4661I = m4661I(bArr, i, c0379ga);
        int i3 = c0379ga.f4408a;
        if (i3 < 0) {
            xv2.m8666i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 <= i2 - iM4661I) {
            return iM4661I;
        }
        xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    /* JADX INFO: renamed from: D */
    public static cj3 m4656D(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            pt1.m6581o("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            mr3 mr3VarM5421x = mr3.m5421x(hd3Var, md3.f7734a);
            if (mr3VarM5421x.m5424v() != 0) {
                xv2.m8669l("Only version 0 parameters are accepted");
                return null;
            }
            int iM5423u = mr3VarM5421x.m5423u();
            if (iM5423u == 16 || iM5423u == 32) {
                return new cj3(iM5423u, m4659G((pg3) za3Var.f15364d));
            }
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(iM5423u)));
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: E */
    public static int m4657E(fe3 fe3Var, int i, byte[] bArr, int i2, int i3, sd3 sd3Var, C0379ga c0379ga) throws vd3 {
        qd3 qd3VarZze = fe3Var.zze();
        fe3 fe3Var2 = fe3Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        C0379ga c0379ga2 = c0379ga;
        int iM4665M = m4665M(qd3VarZze, fe3Var2, bArr2, i2, i4, c0379ga2);
        fe3Var2.zzf(qd3VarZze);
        c0379ga2.f4410c = qd3VarZze;
        ce3 ce3Var = (ce3) sd3Var;
        ce3Var.add(qd3VarZze);
        while (iM4665M < i4) {
            C0379ga c0379ga3 = c0379ga2;
            int i5 = i4;
            int iM4661I = m4661I(bArr2, iM4665M, c0379ga3);
            if (i != c0379ga3.f4408a) {
                break;
            }
            byte[] bArr3 = bArr2;
            fe3 fe3Var3 = fe3Var2;
            qd3 qd3VarZze2 = fe3Var3.zze();
            iM4665M = m4665M(qd3VarZze2, fe3Var3, bArr3, iM4661I, i5, c0379ga3);
            fe3Var2 = fe3Var3;
            bArr2 = bArr3;
            i4 = i5;
            c0379ga2 = c0379ga3;
            fe3Var2.zzf(qd3VarZze2);
            c0379ga2.f4410c = qd3VarZze2;
            ce3Var.add(qd3VarZze2);
        }
        return iM4665M;
    }

    /* JADX INFO: renamed from: F */
    public static pg3 m4658F(ii3 ii3Var) throws GeneralSecurityException {
        if (ii3Var == ii3.f5590n) {
            return pg3.f10317c;
        }
        if (ii3Var == ii3.f5591o) {
            return pg3.f10320f;
        }
        if (ii3Var == ii3.f5592p) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ii3Var)));
    }

    /* JADX INFO: renamed from: G */
    public static ii3 m4659G(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return ii3.f5590n;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return ii3.f5591o;
        }
        if (pg3Var == pg3.f10319e) {
            return ii3.f5592p;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: H */
    public static int m4660H(int i, byte[] bArr, int i2, int i3, ke3 ke3Var, C0379ga c0379ga) throws vd3 {
        if ((i >>> 3) == 0) {
            xv2.m8666i("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM4663K = m4663K(bArr, i2, c0379ga);
            ke3Var.m4740c(i, Long.valueOf(c0379ga.f4409b));
            return iM4663K;
        }
        if (i4 == 1) {
            ke3Var.m4740c(i, Long.valueOf(m4666N(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM4655C = m4655C(i2, bArr.length, c0379ga, bArr);
            int i5 = c0379ga.f4408a;
            if (i5 == 0) {
                ke3Var.m4740c(i, hd3.f4940b);
            } else {
                ke3Var.m4740c(i, hd3.m3685y(bArr, iM4655C, i5));
            }
            return iM4655C + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                ke3Var.m4740c(i, Integer.valueOf(m4687z(bArr, i2)));
                return i2 + 4;
            }
            xv2.m8666i("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        ke3 ke3VarM4738b = ke3.m4738b();
        int i7 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i7;
        if (i7 >= 100) {
            xv2.m8666i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i8 = 0;
        while (i2 < i3) {
            int iM4661I = m4661I(bArr, i2, c0379ga);
            int i9 = c0379ga.f4408a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iM4661I;
                break;
            }
            i2 = m4660H(i9, bArr, iM4661I, i3, ke3VarM4738b, c0379ga);
            i8 = i9;
        }
        c0379ga.f4411d--;
        if (i2 > i3 || i8 != i6) {
            xv2.m8666i("Failed to parse the message.");
            return 0;
        }
        ke3Var.m4740c(i, ke3VarM4738b);
        return i2;
    }

    /* JADX INFO: renamed from: I */
    public static int m4661I(byte[] bArr, int i, C0379ga c0379ga) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m4662J(b, i2, c0379ga, bArr);
        }
        c0379ga.f4408a = b;
        return i2;
    }

    /* JADX INFO: renamed from: J */
    public static int m4662J(int i, int i2, C0379ga c0379ga, byte[] bArr) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            c0379ga.f4408a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            c0379ga.f4408a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            c0379ga.f4408a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            c0379ga.f4408a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                c0379ga.f4408a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m4663K(byte[] bArr, int i, C0379ga c0379ga) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            c0379ga.f4409b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        c0379ga.f4409b = j2;
        return i3;
    }

    /* JADX INFO: renamed from: L */
    public static int m4664L(Object obj, fe3 fe3Var, byte[] bArr, int i, int i2, int i3, C0379ga c0379ga) throws vd3 {
        zd3 zd3Var = (zd3) fe3Var;
        int i4 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i4;
        if (i4 >= 100) {
            xv2.m8666i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iM9133t = zd3Var.m9133t(obj, bArr, i, i2, i3, c0379ga);
        c0379ga.f4411d--;
        c0379ga.f4410c = obj;
        return iM9133t;
    }

    /* JADX INFO: renamed from: M */
    public static int m4665M(Object obj, fe3 fe3Var, byte[] bArr, int i, int i2, C0379ga c0379ga) throws vd3 {
        int iM4655C = m4655C(i, i2, c0379ga, bArr);
        int i3 = c0379ga.f4408a;
        int i4 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i4;
        if (i4 >= 100) {
            xv2.m8666i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i5 = i3 + iM4655C;
        fe3Var.mo175a(obj, bArr, iM4655C, i5, c0379ga);
        c0379ga.f4411d--;
        c0379ga.f4410c = obj;
        return i5;
    }

    /* JADX INFO: renamed from: N */
    public static long m4666N(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: a */
    public static rr1 m4667a(Object obj, rr1 rr1Var) {
        HashMap map;
        try {
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                if (map2.containsKey(".priority")) {
                    rr1Var = cy0.m2062C(null, map2.get(".priority"));
                }
                if (map2.containsKey(".value")) {
                    obj = map2.get(".value");
                }
            }
            if (obj == null) {
                return jf0.f6169e;
            }
            if (obj instanceof String) {
                return new vk2((String) obj, rr1Var);
            }
            if (obj instanceof Long) {
                return new eg1((Long) obj, rr1Var);
            }
            if (obj instanceof Integer) {
                return new eg1(Long.valueOf(((Integer) obj).intValue()), rr1Var);
            }
            if (obj instanceof Double) {
                return new ec0((Double) obj, rr1Var);
            }
            if (obj instanceof Boolean) {
                return new C0950vi((Boolean) obj, rr1Var);
            }
            if (!(obj instanceof Map) && !(obj instanceof List)) {
                throw new v30("Failed to parse node with class " + obj.getClass().toString());
            }
            if (obj instanceof Map) {
                Map map3 = (Map) obj;
                if (map3.containsKey(".sv")) {
                    return new g60(map3, rr1Var);
                }
                map = new HashMap(map3.size());
                for (String str : map3.keySet()) {
                    if (!str.startsWith(".")) {
                        rr1 rr1VarM4667a = m4667a(map3.get(str), jf0.f6169e);
                        if (!rr1VarM4667a.isEmpty()) {
                            map.put(C1067yo.m8899c(str), rr1VarM4667a);
                        }
                    }
                }
            } else {
                List list = (List) obj;
                map = new HashMap(list.size());
                for (int i = 0; i < list.size(); i++) {
                    String str2 = "" + i;
                    rr1 rr1VarM4667a2 = m4667a(list.get(i), jf0.f6169e);
                    if (!rr1VarM4667a2.isEmpty()) {
                        map.put(C1067yo.m8899c(str2), rr1VarM4667a2);
                    }
                }
            }
            return map.isEmpty() ? jf0.f6169e : new C0247cp(cy0.m2082l(map), rr1Var);
        } catch (ClassCastException e) {
            throw new v30("Failed to parse node", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:189:0x028c  */
    /* JADX WARN: Code duplicated, block: B:206:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:208:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:210:0x02de  */
    /* JADX WARN: Code duplicated, block: B:233:0x0370  */
    /* JADX WARN: Code duplicated, block: B:235:0x038c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0391  */
    /* JADX WARN: Code duplicated, block: B:241:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:251:0x0422  */
    /* JADX WARN: Code duplicated, block: B:409:0x0698  */
    /* JADX WARN: Code duplicated, block: B:412:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:413:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:416:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:417:0x06af  */
    /* JADX WARN: Code duplicated, block: B:419:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:421:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:424:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:426:0x06c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:436:0x06e3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0114  */
    /* JADX INFO: renamed from: b */
    public static void m4668b(C1001ww c1001ww, ed1 ed1Var, ArrayList arrayList, int i) {
        int i2;
        C0024an[] c0024anArr;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        C0964vw c0964vw;
        ed1 ed1Var2;
        C0964vw c0964vw2;
        mi2 mi2Var;
        C0438hw c0438hw;
        mi2 mi2Var2;
        C0964vw c0964vw3;
        int i6;
        C0438hw[] c0438hwArr;
        C0438hw c0438hw2;
        mi2 mi2Var3;
        int i7;
        C0438hw[] c0438hwArr2;
        int i8;
        C0438hw c0438hw3;
        C0438hw c0438hw4;
        mi2 mi2Var4;
        C0438hw c0438hw5;
        mi2 mi2Var5;
        int size;
        ArrayList arrayList2;
        int i9;
        int i10;
        float f;
        int i11;
        mi2 mi2Var6;
        mi2 mi2Var7;
        mi2 mi2Var8;
        mi2 mi2Var9;
        C0979wa c0979waM2664l;
        float f2;
        C0438hw c0438hw6;
        C0964vw c0964vw4;
        int i12;
        int i13;
        C0964vw c0964vw5;
        C1001ww c1001ww2 = c1001ww;
        if (i == 0) {
            i2 = c1001ww2.f14133y0;
            c0024anArr = c1001ww2.f14114B0;
            i3 = 0;
        } else {
            i2 = c1001ww2.f14134z0;
            c0024anArr = c1001ww2.f14113A0;
            i3 = 2;
        }
        int i14 = i2;
        C0024an[] c0024anArr2 = c0024anArr;
        int i15 = 0;
        while (i15 < i14) {
            C0024an c0024an = c0024anArr2[i15];
            boolean z4 = c0024an.f352q;
            C0964vw c0964vw6 = c0024an.f336a;
            C0438hw[] c0438hwArr3 = c0964vw6.f13577P;
            int i16 = 3;
            int i17 = 8;
            float f3 = 0.0f;
            if (z4) {
                i4 = i15;
            } else {
                int i18 = c0024an.f347l;
                int i19 = i18 * 2;
                C0964vw c0964vw7 = c0964vw6;
                C0964vw c0964vw8 = c0964vw7;
                boolean z5 = false;
                while (!z5) {
                    c0024an.f344i++;
                    C0964vw[] c0964vwArr = c0964vw7.f13611l0;
                    C0438hw[] c0438hwArr4 = c0964vw7.f13577P;
                    c0964vwArr[i18] = null;
                    c0964vw7.f13609k0[i18] = null;
                    if (c0964vw7.f13599f0 != i17) {
                        c0964vw7.m8069h(i18);
                        c0438hwArr4[i19].m3895d();
                        int i20 = i19 + 1;
                        c0438hwArr4[i20].m3895d();
                        c0438hwArr4[i19].m3895d();
                        c0438hwArr4[i20].m3895d();
                        if (c0024an.f337b == null) {
                            c0024an.f337b = c0964vw7;
                        }
                        c0024an.f339d = c0964vw7;
                        int i21 = c0964vw7.f13617o0[i18];
                        if (i21 == i16) {
                            int i22 = c0964vw7.f13622t[i18];
                            if (i22 == 0 || i22 == i16 || i22 == 2) {
                                c0024an.f345j++;
                                float f4 = c0964vw7.f13607j0[i18];
                                if (f4 > 0.0f) {
                                    c0024an.f346k += f4;
                                }
                                i13 = i18;
                                if (c0964vw7.f13599f0 != 8 && i21 == 3 && (i22 == 0 || i22 == 3)) {
                                    if (f4 < 0.0f) {
                                        c0024an.f349n = true;
                                    } else {
                                        c0024an.f350o = true;
                                    }
                                    if (c0024an.f343h == null) {
                                        c0024an.f343h = new ArrayList();
                                    }
                                    c0024an.f343h.add(c0964vw7);
                                }
                                if (c0024an.f341f == null) {
                                    c0024an.f341f = c0964vw7;
                                }
                                C0964vw c0964vw9 = c0024an.f342g;
                                if (c0964vw9 != null) {
                                    c0964vw9.f13609k0[i13] = c0964vw7;
                                }
                                c0024an.f342g = c0964vw7;
                            } else {
                                i15 = i15;
                                i13 = i18;
                            }
                            if (i13 == 0) {
                                if (c0964vw7.f13620r == 0 && c0964vw7.f13623u == 0) {
                                    int i23 = c0964vw7.f13624v;
                                }
                            } else if (c0964vw7.f13621s == 0 && c0964vw7.f13626x == 0) {
                                int i24 = c0964vw7.f13627y;
                            }
                        } else {
                            i15 = i15;
                            i13 = i18;
                        }
                    } else {
                        i15 = i15;
                        i13 = i18;
                    }
                    C0964vw c0964vw10 = c0964vw8;
                    if (c0964vw10 != c0964vw7) {
                        c0964vw10.f13611l0[i13] = c0964vw7;
                    }
                    C0438hw c0438hw7 = c0438hwArr4[i19 + 1].f5256f;
                    if (c0438hw7 != null) {
                        c0964vw5 = c0438hw7.f5254d;
                        C0438hw c0438hw8 = c0964vw5.f13577P[i19].f5256f;
                        if (c0438hw8 == null || c0438hw8.f5254d != c0964vw7) {
                            c0964vw5 = null;
                        }
                    } else {
                        c0964vw5 = null;
                    }
                    if (c0964vw5 == null) {
                        c0964vw5 = c0964vw7;
                        z5 = true;
                    }
                    c0964vw8 = c0964vw7;
                    i18 = i13;
                    i16 = 3;
                    i17 = 8;
                    c0964vw7 = c0964vw5;
                    i15 = i15;
                }
                i4 = i15;
                int i25 = i18;
                C0964vw c0964vw11 = c0024an.f337b;
                if (c0964vw11 != null) {
                    c0964vw11.f13577P[i19].m3895d();
                }
                C0964vw c0964vw12 = c0024an.f339d;
                if (c0964vw12 != null) {
                    c0964vw12.f13577P[i19 + 1].m3895d();
                }
                c0024an.f338c = c0964vw7;
                if (i25 == 0 && c0024an.f348m) {
                    c0024an.f340e = c0964vw7;
                } else {
                    c0024an.f340e = c0964vw6;
                }
                c0024an.f351p = c0024an.f350o && c0024an.f349n;
            }
            c0024an.f352q = true;
            if (arrayList == 0 || arrayList.contains(c0964vw6)) {
                C0964vw c0964vw13 = c0024an.f338c;
                C0964vw c0964vw14 = c0024an.f337b;
                C0964vw c0964vw15 = c0024an.f339d;
                C0964vw c0964vw16 = c0024an.f340e;
                float f5 = c0024an.f346k;
                int[] iArr = c1001ww2.f13617o0;
                C0438hw[] c0438hwArr5 = c1001ww2.f13577P;
                boolean z6 = iArr[i] == 2;
                if (i == 0) {
                    int i26 = c0964vw16.f13603h0;
                    boolean z7 = i26 == 0;
                    boolean z8 = i26 == 1;
                    z = i26 == 2;
                    z3 = z8;
                    z2 = z7;
                } else {
                    int i27 = c0964vw16.f13605i0;
                    boolean z9 = i27 == 0;
                    boolean z10 = i27 == 1;
                    z = i27 == 2;
                    z2 = z9;
                    z3 = z10;
                }
                boolean z11 = false;
                while (!z11) {
                    C0438hw[] c0438hwArr6 = c0964vw6.f13577P;
                    int[] iArr2 = c0964vw6.f13617o0;
                    C0438hw c0438hw9 = c0438hwArr6[i3];
                    int i28 = z ? 1 : 4;
                    int iM3895d = c0438hw9.m3895d();
                    boolean z12 = z6;
                    boolean z13 = z;
                    boolean z14 = iArr2[i] == 3 && c0964vw6.f13622t[i] == 0;
                    C0438hw c0438hw10 = c0438hw9.f5256f;
                    if (c0438hw10 != null && c0964vw6 != c0964vw6) {
                        iM3895d = c0438hw10.m3895d() + iM3895d;
                    }
                    int i29 = iM3895d;
                    if (z13 && c0964vw6 != c0964vw6 && c0964vw6 != c0964vw14) {
                        i28 = 8;
                    }
                    C0964vw c0964vw17 = c0964vw6;
                    C0438hw c0438hw11 = c0438hw9.f5256f;
                    if (c0438hw11 != null) {
                        boolean z15 = z14;
                        mi2 mi2Var10 = c0438hw9.f5259i;
                        mi2 mi2Var11 = c0438hw11.f5259i;
                        if (c0964vw6 == c0964vw14) {
                            ed1Var.m2658f(mi2Var10, mi2Var11, i29, 6);
                        } else {
                            ed1Var.m2658f(mi2Var10, mi2Var11, i29, 8);
                        }
                        if (z15 && !z13) {
                            i28 = 5;
                        }
                        ed1Var.m2657e(c0438hw9.f5259i, c0438hw9.f5256f.f5259i, i29, (c0964vw6 == c0964vw14 && z13 && c0964vw6.f13579R[i]) ? 5 : i28);
                    }
                    if (z12) {
                        if (c0964vw6.f13599f0 == 8 || iArr2[i] != 3) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                            ed1Var.m2658f(c0438hwArr6[i3 + 1].f5259i, c0438hwArr6[i3].f5259i, 0, 5);
                        }
                        ed1Var.m2658f(c0438hwArr6[i3].f5259i, c0438hwArr5[i3].f5259i, i12, 8);
                    }
                    C0438hw c0438hw12 = c0438hwArr6[i3 + 1].f5256f;
                    if (c0438hw12 != null) {
                        c0964vw4 = c0438hw12.f5254d;
                        C0438hw c0438hw13 = c0964vw4.f13577P[i3].f5256f;
                        if (c0438hw13 == null || c0438hw13.f5254d != c0964vw6) {
                            c0964vw4 = null;
                        }
                    } else {
                        c0964vw4 = null;
                    }
                    if (c0964vw4 != null) {
                        c0964vw6 = c0964vw4;
                    } else {
                        z11 = true;
                    }
                    c0964vw6 = c0964vw17;
                    z6 = z12;
                    z = z13;
                }
                boolean z16 = z6;
                boolean z17 = z;
                if (c0964vw15 != null) {
                    int i30 = i3 + 1;
                    if (c0964vw13.f13577P[i30].f5256f != null) {
                        C0438hw c0438hw14 = c0964vw15.f13577P[i30];
                        if (c0964vw15.f13617o0[i] == 3 && c0964vw15.f13622t[i] == 0 && !z17) {
                            C0438hw c0438hw15 = c0438hw14.f5256f;
                            if (c0438hw15.f5254d == c1001ww2) {
                                ed1Var.m2657e(c0438hw14.f5259i, c0438hw15.f5259i, -c0438hw14.m3895d(), 5);
                            } else if (z17) {
                                c0438hw6 = c0438hw14.f5256f;
                                if (c0438hw6.f5254d == c1001ww2) {
                                    ed1Var.m2657e(c0438hw14.f5259i, c0438hw6.f5259i, -c0438hw14.m3895d(), 4);
                                }
                            }
                        } else if (z17) {
                            c0438hw6 = c0438hw14.f5256f;
                            if (c0438hw6.f5254d == c1001ww2) {
                                ed1Var.m2657e(c0438hw14.f5259i, c0438hw6.f5259i, -c0438hw14.m3895d(), 4);
                            }
                        }
                        ed1Var.m2659g(c0438hw14.f5259i, c0964vw13.f13577P[i30].f5256f.f5259i, -c0438hw14.m3895d(), 6);
                    }
                }
                if (z16) {
                    int i31 = i3 + 1;
                    mi2 mi2Var12 = c0438hwArr5[i31].f5259i;
                    C0438hw c0438hw16 = c0964vw13.f13577P[i31];
                    ed1Var.m2658f(mi2Var12, c0438hw16.f5259i, c0438hw16.m3895d(), 8);
                }
                ArrayList arrayList3 = c0024an.f343h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (c0024an.f349n && !c0024an.f351p) {
                        f5 = c0024an.f345j;
                    }
                    C0964vw c0964vw18 = null;
                    float f6 = 0.0f;
                    int i32 = 0;
                    while (i32 < size) {
                        C0964vw c0964vw19 = (C0964vw) arrayList3.get(i32);
                        float[] fArr = c0964vw19.f13607j0;
                        C0438hw[] c0438hwArr7 = c0964vw19.f13577P;
                        float f7 = fArr[i];
                        if (f7 >= f3) {
                            arrayList2 = arrayList3;
                            i9 = size;
                            if (f7 == f3) {
                                ed1Var.m2657e(c0438hwArr7[i3 + 1].f5259i, c0438hwArr7[i3].f5259i, 0, 8);
                                i10 = i14;
                                f = f3;
                                f6 = f6;
                                i11 = i32;
                            } else {
                                float f8 = f6;
                                if (c0964vw18 != null) {
                                    C0438hw[] c0438hwArr8 = c0964vw18.f13577P;
                                    mi2Var6 = c0438hwArr8[i3].f5259i;
                                    int i33 = i3 + 1;
                                    mi2Var7 = c0438hwArr8[i33].f5259i;
                                    mi2Var8 = c0438hwArr7[i3].f5259i;
                                    mi2Var9 = c0438hwArr7[i33].f5259i;
                                    c0979waM2664l = ed1Var.m2664l();
                                    f2 = f3;
                                    c0979waM2664l.f13784b = f2;
                                    f = f2;
                                    if (f5 != f2 || f8 == f7) {
                                        i11 = i32;
                                        i10 = i14;
                                        c0979waM2664l.f13786d.m5828g(mi2Var6, 1.0f);
                                        c0979waM2664l.f13786d.m5828g(mi2Var7, -1.0f);
                                        c0979waM2664l.f13786d.m5828g(mi2Var9, 1.0f);
                                        c0979waM2664l.f13786d.m5828g(mi2Var8, -1.0f);
                                    } else {
                                        C0673oa c0673oa = c0979waM2664l.f13786d;
                                        if (f8 == f) {
                                            i11 = i32;
                                            c0673oa.m5828g(mi2Var6, 1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var7, -1.0f);
                                            i10 = i14;
                                        } else {
                                            i11 = i32;
                                            i10 = i14;
                                            if (f7 == f3) {
                                                c0673oa.m5828g(mi2Var8, 1.0f);
                                                c0979waM2664l.f13786d.m5828g(mi2Var9, -1.0f);
                                            } else {
                                                float f9 = (f8 / f5) / (f7 / f5);
                                                c0673oa.m5828g(mi2Var6, 1.0f);
                                                c0979waM2664l.f13786d.m5828g(mi2Var7, -1.0f);
                                                c0979waM2664l.f13786d.m5828g(mi2Var9, f9);
                                                c0979waM2664l.f13786d.m5828g(mi2Var8, -f9);
                                            }
                                        }
                                    }
                                    ed1Var.m2655c(c0979waM2664l);
                                } else {
                                    i10 = i14;
                                    f = f3;
                                    i11 = i32;
                                }
                                f6 = f7;
                                c0964vw18 = c0964vw19;
                            }
                        } else {
                            if (c0024an.f351p) {
                                arrayList2 = arrayList3;
                                i9 = size;
                                ed1Var.m2657e(c0438hwArr7[i3 + 1].f5259i, c0438hwArr7[i3].f5259i, 0, 4);
                            } else {
                                f7 = 1.0f;
                                arrayList2 = arrayList3;
                                i9 = size;
                                if (f7 == f3) {
                                    ed1Var.m2657e(c0438hwArr7[i3 + 1].f5259i, c0438hwArr7[i3].f5259i, 0, 8);
                                } else {
                                    float f10 = f6;
                                    if (c0964vw18 != null) {
                                        C0438hw[] c0438hwArr9 = c0964vw18.f13577P;
                                        mi2Var6 = c0438hwArr9[i3].f5259i;
                                        int i34 = i3 + 1;
                                        mi2Var7 = c0438hwArr9[i34].f5259i;
                                        mi2Var8 = c0438hwArr7[i3].f5259i;
                                        mi2Var9 = c0438hwArr7[i34].f5259i;
                                        c0979waM2664l = ed1Var.m2664l();
                                        f2 = f3;
                                        c0979waM2664l.f13784b = f2;
                                        f = f2;
                                        if (f5 != f2) {
                                            i11 = i32;
                                            i10 = i14;
                                            c0979waM2664l.f13786d.m5828g(mi2Var6, 1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var7, -1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var9, 1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var8, -1.0f);
                                        } else {
                                            i11 = i32;
                                            i10 = i14;
                                            c0979waM2664l.f13786d.m5828g(mi2Var6, 1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var7, -1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var9, 1.0f);
                                            c0979waM2664l.f13786d.m5828g(mi2Var8, -1.0f);
                                        }
                                        ed1Var.m2655c(c0979waM2664l);
                                    } else {
                                        i10 = i14;
                                        f = f3;
                                        i11 = i32;
                                    }
                                    f6 = f7;
                                    c0964vw18 = c0964vw19;
                                }
                            }
                            i10 = i14;
                            f = f3;
                            f6 = f6;
                            i11 = i32;
                        }
                        i32 = i11 + 1;
                        i14 = i10;
                        arrayList3 = arrayList2;
                        size = i9;
                        f3 = f;
                    }
                }
                i5 = i14;
                if (c0964vw14 == null || !(c0964vw14 == c0964vw15 || z17)) {
                    c0964vw = c0964vw15;
                    if (z2 && c0964vw14 != null) {
                        int i35 = c0024an.f345j;
                        boolean z18 = i35 > 0 && c0024an.f344i == i35;
                        C0964vw c0964vw20 = c0964vw14;
                        C0964vw c0964vw21 = c0964vw20;
                        while (true) {
                            C0438hw[] c0438hwArr10 = c0964vw21.f13577P;
                            if (c0964vw20 == null) {
                                break;
                            }
                            C0438hw[] c0438hwArr11 = c0964vw20.f13577P;
                            C0964vw c0964vw22 = c0964vw20.f13611l0[i];
                            while (true) {
                                if (c0964vw22 == null) {
                                    i6 = 8;
                                    break;
                                }
                                i6 = 8;
                                if (c0964vw22.f13599f0 != 8) {
                                    break;
                                } else {
                                    c0964vw22 = c0964vw22.f13611l0[i];
                                }
                            }
                            if (c0964vw22 != null || c0964vw20 == c0964vw) {
                                C0438hw c0438hw17 = c0438hwArr11[i3];
                                mi2 mi2Var13 = c0438hw17.f5259i;
                                C0438hw c0438hw18 = c0438hw17.f5256f;
                                mi2 mi2Var14 = c0438hw18 != null ? c0438hw18.f5259i : null;
                                if (c0964vw21 != c0964vw20) {
                                    mi2Var14 = c0438hwArr10[i3 + 1].f5259i;
                                } else if (c0964vw20 == c0964vw14) {
                                    C0438hw c0438hw19 = c0438hwArr3[i3].f5256f;
                                    mi2Var14 = c0438hw19 != null ? c0438hw19.f5259i : null;
                                }
                                int iM3895d2 = c0438hw17.m3895d();
                                int i36 = i3 + 1;
                                int iM3895d3 = c0438hwArr11[i36].m3895d();
                                if (c0964vw22 != null) {
                                    c0438hw2 = c0964vw22.f13577P[i3];
                                    c0438hwArr = c0438hwArr10;
                                    mi2Var3 = c0438hw2.f5259i;
                                } else {
                                    c0438hwArr = c0438hwArr10;
                                    c0438hw2 = c0964vw13.f13577P[i36].f5256f;
                                    mi2Var3 = c0438hw2 != null ? c0438hw2.f5259i : null;
                                }
                                mi2 mi2Var15 = c0438hwArr11[i36].f5259i;
                                if (c0438hw2 != null) {
                                    iM3895d3 += c0438hw2.m3895d();
                                }
                                int iM3895d4 = c0438hwArr[i36].m3895d() + iM3895d2;
                                if (mi2Var13 == null || mi2Var14 == null || mi2Var3 == null || mi2Var15 == null) {
                                    i7 = 8;
                                } else {
                                    if (c0964vw20 == c0964vw14) {
                                        iM3895d4 = c0964vw14.f13577P[i3].m3895d();
                                    }
                                    int i37 = iM3895d4;
                                    if (c0964vw20 == c0964vw) {
                                        iM3895d3 = c0964vw.f13577P[i36].m3895d();
                                    }
                                    i7 = 8;
                                    ed1Var.m2654b(mi2Var13, mi2Var14, i37, 0.5f, mi2Var3, mi2Var15, iM3895d3, z18 ? 8 : 5);
                                }
                            } else {
                                i7 = i6;
                            }
                            if (c0964vw20.f13599f0 != i7) {
                                c0964vw21 = c0964vw20;
                            }
                            c0964vw20 = c0964vw22;
                            c0964vw21 = c0964vw21;
                        }
                    } else {
                        int i38 = 8;
                        if (z3 && c0964vw14 != null) {
                            int i39 = c0024an.f345j;
                            boolean z19 = i39 > 0 && c0024an.f344i == i39;
                            C0964vw c0964vw23 = c0964vw14;
                            C0964vw c0964vw24 = c0964vw23;
                            while (true) {
                                C0438hw[] c0438hwArr12 = c0964vw23.f13577P;
                                if (c0964vw24 == null) {
                                    break;
                                }
                                C0438hw[] c0438hwArr13 = c0964vw24.f13577P;
                                C0964vw c0964vw25 = c0964vw24.f13611l0[i];
                                while (c0964vw25 != null && c0964vw25.f13599f0 == i38) {
                                    c0964vw25 = c0964vw25.f13611l0[i];
                                }
                                if (c0964vw24 == c0964vw14 || c0964vw24 == c0964vw || c0964vw25 == null) {
                                    c0964vw2 = c0964vw23;
                                } else {
                                    if (c0964vw25 == c0964vw) {
                                        c0964vw25 = null;
                                    }
                                    C0438hw c0438hw20 = c0438hwArr13[i3];
                                    mi2 mi2Var16 = c0438hw20.f5259i;
                                    int i40 = i3 + 1;
                                    mi2 mi2Var17 = c0438hwArr12[i40].f5259i;
                                    int iM3895d5 = c0438hw20.m3895d();
                                    int iM3895d6 = c0438hwArr13[i40].m3895d();
                                    if (c0964vw25 != null) {
                                        c0438hw = c0964vw25.f13577P[i3];
                                        mi2Var = c0438hw.f5259i;
                                        c0964vw2 = c0964vw23;
                                        C0438hw c0438hw21 = c0438hw.f5256f;
                                        mi2Var2 = c0438hw21 != null ? c0438hw21.f5259i : null;
                                    } else {
                                        c0964vw2 = c0964vw23;
                                        C0438hw c0438hw22 = c0964vw.f13577P[i3];
                                        mi2Var = c0438hw22 != null ? c0438hw22.f5259i : null;
                                        mi2 mi2Var18 = c0438hwArr13[i40].f5259i;
                                        c0438hw = c0438hw22;
                                        mi2Var2 = mi2Var18;
                                    }
                                    if (c0438hw != null) {
                                        iM3895d6 += c0438hw.m3895d();
                                    }
                                    int iM3895d7 = c0438hwArr12[i40].m3895d() + iM3895d5;
                                    C0964vw c0964vw26 = c0964vw25;
                                    int i41 = iM3895d6;
                                    int i42 = z19 ? 8 : 4;
                                    if (mi2Var16 == null || mi2Var17 == null || mi2Var == null || mi2Var2 == null) {
                                        c0964vw3 = c0964vw26;
                                    } else {
                                        mi2 mi2Var19 = mi2Var;
                                        c0964vw3 = c0964vw26;
                                        ed1Var.m2654b(mi2Var16, mi2Var17, iM3895d7, 0.5f, mi2Var19, mi2Var2, i41, i42);
                                    }
                                    c0964vw25 = c0964vw3;
                                }
                                if (c0964vw24.f13599f0 != 8) {
                                    c0964vw2 = c0964vw24;
                                }
                                c0964vw24 = c0964vw25;
                                i38 = 8;
                                c0964vw23 = c0964vw2;
                            }
                            ed1Var2 = ed1Var;
                            C0438hw c0438hw23 = c0964vw14.f13577P[i3];
                            C0438hw c0438hw24 = c0438hwArr3[i3].f5256f;
                            int i43 = i3 + 1;
                            C0438hw c0438hw25 = c0964vw.f13577P[i43];
                            C0438hw c0438hw26 = c0964vw13.f13577P[i43].f5256f;
                            if (c0438hw24 != null) {
                                if (c0964vw14 != c0964vw) {
                                    ed1Var2.m2657e(c0438hw23.f5259i, c0438hw24.f5259i, c0438hw23.m3895d(), 5);
                                } else if (c0438hw26 != null) {
                                    ed1Var2.m2654b(c0438hw23.f5259i, c0438hw24.f5259i, c0438hw23.m3895d(), 0.5f, c0438hw25.f5259i, c0438hw26.f5259i, c0438hw25.m3895d(), 5);
                                }
                            }
                            if (c0438hw26 != null && c0964vw14 != c0964vw) {
                                ed1Var2.m2657e(c0438hw25.f5259i, c0438hw26.f5259i, -c0438hw25.m3895d(), 5);
                            }
                        }
                        if ((z2 || z3) && c0964vw14 != null && c0964vw14 != c0964vw) {
                            c0438hwArr2 = c0964vw14.f13577P;
                            C0438hw c0438hw27 = c0438hwArr2[i3];
                            if (c0964vw == null) {
                                c0964vw = c0964vw14;
                            }
                            C0438hw[] c0438hwArr14 = c0964vw.f13577P;
                            i8 = i3 + 1;
                            c0438hw3 = c0438hwArr14[i8];
                            c0438hw4 = c0438hw27.f5256f;
                            if (c0438hw4 != null) {
                                mi2Var4 = c0438hw4.f5259i;
                            } else {
                                mi2Var4 = null;
                            }
                            c0438hw5 = c0438hw3.f5256f;
                            if (c0438hw5 != null) {
                                mi2Var5 = c0438hw5.f5259i;
                            } else {
                                mi2Var5 = null;
                            }
                            if (c0964vw13 != c0964vw) {
                                C0438hw c0438hw28 = c0964vw13.f13577P[i8].f5256f;
                                mi2Var5 = c0438hw28 != null ? c0438hw28.f5259i : null;
                            }
                            if (c0964vw14 == c0964vw) {
                                c0438hw3 = c0438hwArr2[i8];
                            }
                            if (mi2Var4 == null && mi2Var5 != null) {
                                ed1Var2.m2654b(c0438hw27.f5259i, mi2Var4, c0438hw27.m3895d(), 0.5f, mi2Var5, c0438hw3.f5259i, c0438hwArr14[i8].m3895d(), 5);
                            }
                        }
                    }
                } else {
                    C0438hw c0438hw29 = c0438hwArr3[i3];
                    int i44 = i3 + 1;
                    C0438hw c0438hw30 = c0964vw13.f13577P[i44];
                    C0438hw c0438hw31 = c0438hw29.f5256f;
                    mi2 mi2Var20 = c0438hw31 != null ? c0438hw31.f5259i : null;
                    C0438hw c0438hw32 = c0438hw30.f5256f;
                    mi2 mi2Var21 = c0438hw32 != null ? c0438hw32.f5259i : null;
                    C0438hw c0438hw33 = c0964vw14.f13577P[i3];
                    if (c0964vw15 != null) {
                        c0438hw30 = c0964vw15.f13577P[i44];
                    }
                    if (mi2Var20 == null || mi2Var21 == null) {
                        c0964vw = c0964vw15;
                    } else {
                        float f11 = i == 0 ? c0964vw16.f13593c0 : c0964vw16.f13595d0;
                        int iM3895d8 = c0438hw33.m3895d();
                        int iM3895d9 = c0438hw30.m3895d();
                        mi2 mi2Var22 = c0438hw33.f5259i;
                        mi2 mi2Var23 = c0438hw30.f5259i;
                        mi2 mi2Var24 = mi2Var20;
                        c0964vw = c0964vw15;
                        ed1Var.m2654b(mi2Var22, mi2Var24, iM3895d8, f11, mi2Var21, mi2Var23, iM3895d9, 7);
                    }
                }
                ed1Var2 = ed1Var;
                if (z2) {
                    c0438hwArr2 = c0964vw14.f13577P;
                    C0438hw c0438hw210 = c0438hwArr2[i3];
                    if (c0964vw == null) {
                        c0964vw = c0964vw14;
                    }
                    C0438hw[] c0438hwArr15 = c0964vw.f13577P;
                    i8 = i3 + 1;
                    c0438hw3 = c0438hwArr15[i8];
                    c0438hw4 = c0438hw210.f5256f;
                    if (c0438hw4 != null) {
                        mi2Var4 = c0438hw4.f5259i;
                    } else {
                        mi2Var4 = null;
                    }
                    c0438hw5 = c0438hw3.f5256f;
                    if (c0438hw5 != null) {
                        mi2Var5 = c0438hw5.f5259i;
                    } else {
                        mi2Var5 = null;
                    }
                    if (c0964vw13 != c0964vw) {
                        C0438hw c0438hw211 = c0964vw13.f13577P[i8].f5256f;
                        mi2Var5 = c0438hw211 != null ? c0438hw211.f5259i : null;
                    }
                    if (c0964vw14 == c0964vw) {
                        c0438hw3 = c0438hwArr2[i8];
                    }
                    if (mi2Var4 == null) {
                    }
                } else {
                    c0438hwArr2 = c0964vw14.f13577P;
                    C0438hw c0438hw212 = c0438hwArr2[i3];
                    if (c0964vw == null) {
                        c0964vw = c0964vw14;
                    }
                    C0438hw[] c0438hwArr16 = c0964vw.f13577P;
                    i8 = i3 + 1;
                    c0438hw3 = c0438hwArr16[i8];
                    c0438hw4 = c0438hw212.f5256f;
                    if (c0438hw4 != null) {
                        mi2Var4 = c0438hw4.f5259i;
                    } else {
                        mi2Var4 = null;
                    }
                    c0438hw5 = c0438hw3.f5256f;
                    if (c0438hw5 != null) {
                        mi2Var5 = c0438hw5.f5259i;
                    } else {
                        mi2Var5 = null;
                    }
                    if (c0964vw13 != c0964vw) {
                        C0438hw c0438hw213 = c0964vw13.f13577P[i8].f5256f;
                        mi2Var5 = c0438hw213 != null ? c0438hw213.f5259i : null;
                    }
                    if (c0964vw14 == c0964vw) {
                        c0438hw3 = c0438hwArr2[i8];
                    }
                    if (mi2Var4 == null) {
                    }
                }
            } else {
                i5 = i14;
            }
            i15 = i4 + 1;
            c1001ww2 = c1001ww;
            i14 = i5;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public static final ChronoUnit m4669c(String str) {
        switch (str.hashCode()) {
            case -1074026988:
                if (str.equals("minute")) {
                    return ChronoUnit.MINUTES;
                }
                break;
            case -906279820:
                if (str.equals("second")) {
                    return ChronoUnit.SECONDS;
                }
                break;
            case -368353224:
                if (str.equals("microsecond")) {
                    return ChronoUnit.MICROS;
                }
                break;
            case 99228:
                if (str.equals("day")) {
                    return ChronoUnit.DAYS;
                }
                break;
            case 3208676:
                if (str.equals("hour")) {
                    return ChronoUnit.HOURS;
                }
                break;
            case 1942410881:
                if (str.equals("millisecond")) {
                    return ChronoUnit.MILLIS;
                }
                break;
        }
        pt1.m6581o("Unexpected timestamp unit: ".concat(str));
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static AbstractC0746q1 m4670d(String str, Bundle bundle) throws mr1 {
        bundle.getClass();
        try {
            switch (str.hashCode()) {
                case -1678407252:
                    if (str.equals("androidx.credentials.TYPE_DIGITAL_CREDENTIAL")) {
                        try {
                            Object obj = bundle.get("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                            obj.getClass();
                            return obj instanceof byte[] ? new j90(new String((byte[]) obj, AbstractC0077bo.f1357a), bundle, 0) : new j90((String) obj, bundle, 0);
                        } catch (Exception unused) {
                            throw new pt0();
                        }
                    }
                    throw new pt0();
                case -1072734346:
                    if (str.equals("androidx.credentials.TYPE_RESTORE_CREDENTIAL")) {
                        String string = bundle.getString("androidx.credentials.BUNDLE_KEY_GET_RESTORE_CREDENTIAL_RESPONSE");
                        if (string == null) {
                            throw new mr1("The device does not contain a restore credential.");
                        }
                        j90 j90Var = new j90("androidx.credentials.TYPE_RESTORE_CREDENTIAL", bundle);
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                                return j90Var;
                            } catch (Exception unused2) {
                            }
                        }
                        throw new IllegalArgumentException("authenticationResponseJson must not be empty, and must be a valid JSON");
                    }
                    throw new pt0();
                case -543568185:
                    if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                        try {
                            String string2 = bundle.getString("androidx.credentials.BUNDLE_KEY_ID");
                            String string3 = bundle.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                            string2.getClass();
                            string3.getClass();
                            return new j90(string3, bundle, 1);
                        } catch (Exception unused3) {
                            throw new pt0();
                        }
                    }
                    throw new pt0();
                case -95037569:
                    if (str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                        try {
                            String string4 = bundle.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                            string4.getClass();
                            return new j90(string4, bundle, 2);
                        } catch (Exception unused4) {
                            throw new pt0();
                        }
                    }
                    throw new pt0();
                default:
                    throw new pt0();
            }
        } catch (pt0 unused5) {
            return new g10(str, bundle);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m4671e(InputStream inputStream, BitmapFactory.Options options, t31 t31Var) throws Throwable {
        boolean zMo5787b;
        Bitmap bitmap = null;
        if (Build.VERSION.SDK_INT == 34 && yx0.m8960a(options)) {
            try {
                zMo5787b = t31Var.mo5787b();
                Log.isLoggable("GlideBitmapFactory", 2);
            } catch (IOException unused) {
                Log.isLoggable("GlideBitmapFactory", 2);
                zMo5787b = false;
            }
            if (zMo5787b) {
                f40.m2925d("", options.inPreferredConfig == Bitmap.Config.HARDWARE);
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    if (bitmapDecodeStream == null) {
                        if (bitmapDecodeStream != null) {
                            bitmapDecodeStream.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        return null;
                    }
                    try {
                        Bitmap bitmapM4682r = m4682r(bitmapDecodeStream);
                        bitmapDecodeStream.recycle();
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        return bitmapM4682r;
                    } catch (Throwable th) {
                        th = th;
                        bitmap = bitmapDecodeStream;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4672f(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = fz2.f4305a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = ez2.f3725d;
            ez2 ez2Var = (ez2) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (ez2Var == null) {
                ez2Var = new ez2();
                ez2Var.f3726a = null;
                ez2Var.f3727b = null;
                ez2Var.f3728c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, ez2Var);
            }
            WeakReference weakReference2 = ez2Var.f3728c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                ez2Var.f3728c = new WeakReference(keyEvent);
                if (ez2Var.f3727b == null) {
                    ez2Var.f3727b = new SparseArray();
                }
                SparseArray sparseArray = ez2Var.f3727b;
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    qm0.m6792b();
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4673g(oa1 oa1Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (oa1Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return oa1Var.mo5183d(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f6605A) {
                            try {
                                f6606B = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f6605A = true;
                        }
                        Method method = f6606B;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (fz2.m3203c(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!f6607C) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f6608D = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    f6607C = true;
                }
                Field field = f6608D;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                        onKeyListener = null;
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (fz2.m3203c(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && fz2.m3203c(view, keyEvent)) || oa1Var.mo5183d(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m4674i(Context context) {
        boolean z;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (mb1.m5309p(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            z = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (Build.VERSION.SDK_INT < 29) {
            Tasks.forResult(null);
            return;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        new po0(context, z, taskCompletionSource).run();
        taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: j */
    public static Object m4675j(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            qm0.m6797h(e);
            return null;
        } catch (InvocationTargetException e2) {
            qm0.m6797h(e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m4676l(int i, long j) {
        return j >= -62135596800L && j <= 253402300799L && i >= 0 && ((long) i) < 1000000000;
    }

    /* JADX INFO: renamed from: m */
    public static final er2 m4677m(er2 er2Var, long j) {
        if (j == 0) {
            return er2Var;
        }
        return rx2.m7113J(er2Var.m2797w(), Math.subtractExact(er2Var.m2798x(), j));
    }

    /* JADX INFO: renamed from: n */
    public static final er2 m4678n(er2 er2Var, long j, long j2) {
        if (j2 == 0) {
            return m4677m(er2Var, j);
        }
        long jM2797w = ((long) er2Var.m2797w()) - j2;
        return rx2.m7113J((int) (jM2797w % 1000000000), Math.subtractExact(er2Var.m2798x(), Math.subtractExact(j, jM2797w / 1000000000)));
    }

    /* JADX INFO: renamed from: o */
    public static void m4679o(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + cls.getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e) {
                m4684v(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                m4684v(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                m4684v(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                m4684v(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final er2 m4680p(er2 er2Var, long j) {
        if (j == 0) {
            return er2Var;
        }
        return rx2.m7113J(er2Var.m2797w(), Math.addExact(er2Var.m2798x(), j));
    }

    /* JADX INFO: renamed from: q */
    public static final er2 m4681q(er2 er2Var, long j, long j2) {
        if (j2 == 0) {
            return m4680p(er2Var, j);
        }
        long jM2797w = ((long) er2Var.m2797w()) + j2;
        return rx2.m7113J((int) (jM2797w % 1000000000), Math.addExact(Math.addExact(er2Var.m2798x(), j), jM2797w / 1000000000));
    }

    /* JADX INFO: renamed from: r */
    public static Bitmap m4682r(Bitmap bitmap) {
        Gainmap gainmap = bitmap.getGainmap();
        if (gainmap != null) {
            Bitmap.Config config = gainmap.getGainmapContents().getConfig();
            Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
            if (config == config2) {
                ColorMatrixColorFilter colorMatrixColorFilter = vx0.f13636a;
                Bitmap gainmapContents = gainmap.getGainmapContents();
                if (gainmapContents.getConfig() == config2) {
                    f40.m2925d("", gainmapContents.getConfig() == config2);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(gainmapContents.getWidth(), gainmapContents.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setColorFilter(vx0.f13636a);
                    canvas.drawBitmap(gainmapContents, 0.0f, 0.0f, paint);
                    canvas.setBitmap(null);
                    Gainmap gainmapM4772z = AbstractC0530kf.m4772z(bitmapCreateBitmap);
                    float[] ratioMin = gainmap.getRatioMin();
                    gainmapM4772z.setRatioMin(ratioMin[0], ratioMin[1], ratioMin[2]);
                    float[] ratioMax = gainmap.getRatioMax();
                    gainmapM4772z.setRatioMax(ratioMax[0], ratioMax[1], ratioMax[2]);
                    float[] gamma = gainmap.getGamma();
                    gainmapM4772z.setGamma(gamma[0], gamma[1], gamma[2]);
                    float[] epsilonSdr = gainmap.getEpsilonSdr();
                    gainmapM4772z.setEpsilonSdr(epsilonSdr[0], epsilonSdr[1], epsilonSdr[2]);
                    float[] epsilonHdr = gainmap.getEpsilonHdr();
                    gainmapM4772z.setEpsilonHdr(epsilonHdr[0], epsilonHdr[1], epsilonHdr[2]);
                    gainmapM4772z.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
                    gainmapM4772z.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
                    gainmap = gainmapM4772z;
                }
                bitmap.setGainmap(gainmap);
            }
        }
        return bitmap.copy(Bitmap.Config.HARDWARE, false);
    }

    /* JADX INFO: renamed from: u */
    public static Set m4683u(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return lf0.f7215a;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            setSingleton.getClass();
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(ui1.m7721R(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: v */
    public static void m4684v(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    /* JADX INFO: renamed from: x */
    public static ry0 m4685x(ti3 ti3Var) {
        jr3 jr3VarM4857v = kr3.m4857v();
        byte[] bArrM7231b = ((sa3) ti3Var.f12405j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        jr3VarM4857v.m5854c();
        kr3.m4859y((kr3) jr3VarM4857v.f8956b, gd3VarM3685y);
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((kr3) jr3VarM4857v.m5853b()).m1022d(), mg3.f7773d, m4658F(ti3Var.f12404i.f1724b), ti3Var.f12407l);
    }

    /* JADX INFO: renamed from: y */
    public static final byte[] m4686y(byte[] bArr, byte[] bArr2, int i, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        if (bArr.length != 12) {
            xv2.m8669l("iv is wrong size");
            return null;
        }
        int length = bArr2.length;
        if (length < i + 16) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        GCMParameterSpec gCMParameterSpecM6779a = qk3.m6779a(bArr, 0, 12);
        Cipher cipher = (Cipher) qk3.f11035a.get();
        cipher.init(2, secretKeySpec, gCMParameterSpecM6779a);
        return cipher.doFinal(bArr2, i, length - i);
    }

    /* JADX INFO: renamed from: z */
    public static int m4687z(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: h */
    public abstract InputFilter[] mo4688h(InputFilter[] inputFilterArr);

    /* JADX INFO: renamed from: k */
    public abstract boolean mo4689k();

    /* JADX INFO: renamed from: s */
    public abstract void mo4690s(boolean z);

    /* JADX INFO: renamed from: t */
    public abstract void mo4691t(boolean z);

    /* JADX INFO: renamed from: w */
    public abstract TransformationMethod mo4692w(TransformationMethod transformationMethod);
}
