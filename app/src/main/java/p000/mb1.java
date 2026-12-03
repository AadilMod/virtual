package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class mb1 {

    /* JADX INFO: renamed from: c */
    public static final kj2 f7698c = new kj2(10);

    /* JADX INFO: renamed from: d */
    public static final Object f7699d = new Object();

    /* JADX INFO: renamed from: e */
    public static final char[] f7700e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: f */
    public static final so3 f7701f = new so3(hj3.class, new rk3(2));

    /* JADX INFO: renamed from: g */
    public static final qo3 f7702g = new qo3("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new sk3(2));

    /* JADX INFO: renamed from: h */
    public static final ao3 f7703h = new ao3(dj3.class, new tk3(2));

    /* JADX INFO: renamed from: i */
    public static final yn3 f7704i = new yn3("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new uk3(2));

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7705a;

    /* JADX INFO: renamed from: b */
    public final SideSheetBehavior f7706b;

    public /* synthetic */ mb1(SideSheetBehavior sideSheetBehavior, int i) {
        this.f7705a = i;
        this.f7706b = sideSheetBehavior;
    }

    /* JADX INFO: renamed from: A */
    public static void m5284A(String str) {
        C0961vt c0961vt = new C0961vt(hl0.m3742g("lateinit property ", str, " has not been initialized"), 9);
        m5315w(c0961vt, mb1.class.getName());
        throw c0961vt;
    }

    /* JADX INFO: renamed from: B */
    public static Integer m5285B(String str) {
        boolean z;
        if (str.length() > 11 || str.length() == 0) {
            return null;
        }
        int i = 0;
        if (str.charAt(0) == '-') {
            z = true;
            if (str.length() == 1) {
                return null;
            }
            i = 1;
        } else {
            z = false;
        }
        long j = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            j = (j * 10) + ((long) (cCharAt - '0'));
            i++;
        }
        if (!z) {
            if (j > 2147483647L) {
                return null;
            }
            return Integer.valueOf((int) j);
        }
        long j2 = -j;
        if (j2 < -2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j2);
    }

    /* JADX INFO: renamed from: D */
    public static final Object m5286D(InterfaceC1113zx interfaceC1113zx, Object obj, Object obj2, ju0 ju0Var, InterfaceC0659nx interfaceC0659nx) {
        Object objInvoke;
        Object objM7899x = v41.m7899x(interfaceC1113zx, obj2);
        try {
            aj2 aj2Var = new aj2(interfaceC0659nx, interfaceC1113zx);
            if (ju0Var == null) {
                objInvoke = xx0.m8691u(ju0Var, obj, aj2Var);
            } else {
                lt2.m5162g(2, ju0Var);
                objInvoke = ju0Var.invoke(obj, aj2Var);
            }
            v41.m7896s(interfaceC1113zx, objM7899x);
            if (objInvoke == EnumC0475iy.f5865a) {
                interfaceC0659nx.getClass();
            }
            return objInvoke;
        } catch (Throwable th) {
            v41.m7896s(interfaceC1113zx, objM7899x);
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    public static ry0 m5287E(dj3 dj3Var) {
        rr3 rr3VarM7345v = sr3.m7345v();
        byte[] bArrM7231b = ((sa3) dj3Var.f3020j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        rr3VarM7345v.m5854c();
        sr3.m7347y((sr3) rr3VarM7345v.f8956b, gd3VarM3685y);
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((sr3) rr3VarM7345v.m5853b()).m1022d(), mg3.f7773d, m5295M(dj3Var.f3019i.f5013a), dj3Var.f3022l);
    }

    /* JADX INFO: renamed from: F */
    public static Status m5288F(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(17499, null, null, null);
        }
        String[] strArrSplit = str.split(":", 2);
        strArrSplit[0] = strArrSplit[0].trim();
        if (strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            strArrSplit[1] = str2.trim();
        }
        List listAsList = Arrays.asList(strArrSplit);
        return listAsList.size() > 1 ? m5291I((String) listAsList.get(0), (String) listAsList.get(1)) : m5291I((String) listAsList.get(0), null);
    }

    /* JADX INFO: renamed from: G */
    public static byte[] m5289G(byte[] bArr, byte[] bArr2) {
        long jM5290H = m5290H(bArr, 0) & 67108863;
        int i = 3;
        long jM5290H2 = m5290H(bArr, 3) >> 2;
        long jM5290H3 = m5290H(bArr, 6) >> 4;
        long jM5290H4 = m5290H(bArr, 9) >> 6;
        long jM5290H5 = m5290H(bArr, 12) >> 8;
        byte[] bArr3 = new byte[17];
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        int i2 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = ((j10 >> 26) * 5) + j5;
                long j13 = j12 >> 26;
                long j14 = j12 & 67108863;
                long j15 = j14 + 5;
                long j16 = (j2 & 67108863) + j13;
                long j17 = j16 + (j15 >> 26);
                long j18 = j7 + (j17 >> 26);
                long j19 = j9 + (j18 >> 26);
                long j20 = (j11 + (j19 >> 26)) - 67108864;
                long j21 = j20 >> 63;
                long j22 = ~j21;
                long j23 = (j16 & j21) | (j17 & 67108863 & j22);
                long j24 = (j7 & j21) | (j18 & 67108863 & j22);
                long j25 = (j9 & j21) | (j19 & 67108863 & j22);
                long jM5290H6 = m5290H(bArr, 16) + (((j15 & 67108863 & j22) | (j14 & j21) | (j23 << 26)) & 4294967295L);
                long jM5290H7 = m5290H(bArr, 20);
                long jM5290H8 = m5290H(bArr, 24);
                long jM5290H9 = m5290H(bArr, 28) + (((j25 >> 18) | (((j11 & j21) | (j20 & j22)) << 8)) & 4294967295L);
                byte[] bArr4 = new byte[16];
                m5293K(bArr4, jM5290H6 & 4294967295L, 0);
                long j26 = jM5290H7 + (((j23 >> 6) | (j24 << 20)) & 4294967295L) + (jM5290H6 >> 32);
                m5293K(bArr4, j26 & 4294967295L, 4);
                long j27 = jM5290H8 + (((j25 << 14) | (j24 >> 12)) & 4294967295L) + (j26 >> 32);
                m5293K(bArr4, j27 & 4294967295L, 8);
                m5293K(bArr4, (jM5290H9 + (j27 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long j28 = jM5290H5 & 1048575;
            long j29 = jM5290H4 & 66076671;
            long j30 = jM5290H3 & 67092735;
            long j31 = jM5290H2 & 67108611;
            long j32 = j28 * 5;
            long j33 = j29 * 5;
            long j34 = j30 * 5;
            long jM5290H10 = j5 + (m5290H(bArr3, 0) & 67108863);
            long jM5290H11 = j2 + ((m5290H(bArr3, i) >> 2) & 67108863);
            long jM5290H12 = j + ((m5290H(bArr3, 6) >> 4) & 67108863);
            long jM5290H13 = j3 + (m5290H(bArr3, 9) >> 6);
            long jM5290H14 = j4 + ((m5290H(bArr3, 12) >> 8) | ((long) (bArr3[16] << 24)));
            long j35 = jM5290H14 * jM5290H;
            long j36 = (j31 * 5 * jM5290H14) + (jM5290H13 * j34) + (jM5290H12 * j33) + (jM5290H11 * j32) + (jM5290H10 * jM5290H);
            long j37 = (j34 * jM5290H14) + (jM5290H13 * j33) + (jM5290H12 * j32) + (jM5290H10 * j31) + (jM5290H11 * jM5290H) + (j36 >> 26);
            long j38 = j33 * jM5290H14;
            long j39 = j38 + (jM5290H13 * j32) + (jM5290H11 * j31) + (jM5290H10 * j30) + (jM5290H12 * jM5290H) + (j37 >> 26);
            long j40 = (jM5290H14 * j32) + (jM5290H12 * j31) + (jM5290H11 * j30) + (jM5290H10 * j29) + (jM5290H13 * jM5290H) + (j39 >> 26);
            long j41 = jM5290H13 * j31;
            long j42 = j41 + (jM5290H12 * j30) + (jM5290H11 * j29) + (jM5290H10 * j28) + j35 + (j40 >> 26);
            long j43 = j42 & 67108863;
            long j44 = ((j42 >> 26) * 5) + (j36 & 67108863);
            j5 = j44 & 67108863;
            j2 = (j37 & 67108863) + (j44 >> 26);
            i2 += 16;
            j3 = j40 & 67108863;
            jM5290H2 = jM5290H2;
            i = 3;
            j4 = j43;
            j = j39 & 67108863;
        }
    }

    /* JADX INFO: renamed from: H */
    public static long m5290H(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((long) (((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16))) & 4294967295L;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0222  */
    /* JADX WARN: Code duplicated, block: B:154:0x0252  */
    /* JADX WARN: Code duplicated, block: B:166:0x0280  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:241:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX INFO: renamed from: I */
    public static Status m5291I(String str, String str2) {
        int i;
        switch (str) {
            case "USER_CANCELLED":
                i = 18001;
                break;
            case "INVALID_RECIPIENT_EMAIL":
                i = 17033;
                break;
            case "WEB_CONTEXT_ALREADY_PRESENTED":
                i = 17057;
                break;
            case "INTERNAL_SUCCESS_SIGN_OUT":
                i = 17091;
                break;
            case "INVALID_IDP_RESPONSE":
                i = 17004;
                break;
            case "DYNAMIC_LINK_NOT_ACTIVATED":
                i = 17068;
                break;
            case "QUOTA_EXCEEDED":
                i = 17052;
                break;
            case "WEB_NETWORK_REQUEST_FAILED":
                i = 17061;
                break;
            case "INVALID_RECAPTCHA_VERSION":
                i = 17206;
                break;
            case "RECAPTCHA_NOT_ENABLED":
                i = 17200;
                break;
            case "EXPIRED_OOB_CODE":
                i = 17029;
                break;
            case "UNAUTHORIZED_DOMAIN":
                i = 17038;
                break;
            case "INVALID_OOB_CODE":
                i = 17030;
                break;
            case "MISSING_EMAIL":
                i = 17034;
                break;
            case "INVALID_CODE":
                i = 17044;
                break;
            case "INVALID_HOSTING_LINK_DOMAIN":
                i = 17214;
                break;
            case "TOKEN_EXPIRED":
                i = 17021;
                break;
            case "INVALID_TENANT_ID":
                i = 17079;
                break;
            case "ALTERNATE_CLIENT_IDENTIFIER_REQUIRED":
                i = 18002;
                break;
            case "INVALID_SESSION_INFO":
                i = 17046;
                break;
            case "SECOND_FACTOR_EXISTS":
                i = 17087;
                break;
            case "INVALID_EMAIL":
                i = 17008;
                break;
            case "ADMIN_ONLY_OPERATION":
                i = 17085;
                break;
            case "MISSING_OR_INVALID_NONCE":
                i = 17094;
                break;
            case "INVALID_CERT_HASH":
                i = 17064;
                break;
            case "NO_SUCH_PROVIDER":
                i = 17016;
                break;
            case "MFA_ENROLLMENT_NOT_FOUND":
                i = 17084;
                break;
            case "MISSING_PASSWORD":
                i = 17035;
                break;
            case "CREDENTIAL_TOO_OLD_LOGIN_AGAIN":
                i = 17014;
                break;
            case "TIMEOUT":
                i = 17020;
                break;
            case "INVALID_REQ_TYPE":
                i = 17207;
                break;
            case "INVALID_LOGIN_CREDENTIALS":
                i = 17004;
                break;
            case "INVALID_RECAPTCHA_ACTION":
                i = 17203;
                break;
            case "OPERATION_NOT_ALLOWED":
                i = 17006;
                break;
            case "WEB_INTERNAL_ERROR":
                i = 17062;
                break;
            case "SECOND_FACTOR_LIMIT_EXCEEDED":
                i = 17088;
                break;
            case "MISSING_MFA_ENROLLMENT_ID":
                i = 17082;
                break;
            case "USER_NOT_FOUND":
                i = 17011;
                break;
            case "CAPTCHA_CHECK_FAILED":
                i = 17056;
                break;
            case "WEAK_PASSWORD":
                i = 17026;
                break;
            case "EMAIL_NOT_FOUND":
                i = 17011;
                break;
            case "UNSUPPORTED_FIRST_FACTOR":
                i = 17089;
                break;
            case "INVALID_SENDER":
                i = 17032;
                break;
            case "MISSING_PHONE_NUMBER":
                i = 17041;
                break;
            case "INVALID_DYNAMIC_LINK_DOMAIN":
                i = 17074;
                break;
            case "MISSING_MFA_PENDING_CREDENTIAL":
                i = 17081;
                break;
            case "UNSUPPORTED_PASSTHROUGH_OPERATION":
                i = 17095;
                break;
            case "EMAIL_EXISTS":
                i = 17007;
                break;
            case "INVALID_ID_TOKEN":
                i = 17017;
                break;
            case "WEB_STORAGE_UNSUPPORTED":
                i = 17065;
                break;
            case "MISSING_CLIENT_TYPE":
                i = 17204;
                break;
            case "MISSING_RECAPTCHA_VERSION":
                i = 17205;
                break;
            case "PASSWORD_LOGIN_DISABLED":
                i = 17006;
                break;
            case "UNVERIFIED_EMAIL":
                i = 17086;
                break;
            case "REJECTED_CREDENTIAL":
                i = 17075;
                break;
            case "INVALID_MFA_PENDING_CREDENTIAL":
                i = 17083;
                break;
            case "INVALID_VERIFICATION_PROOF":
                i = 17049;
                break;
            case "INVALID_PROVIDER_ID":
                i = 17071;
                break;
            case "CREDENTIAL_MISMATCH":
                i = 17002;
                break;
            case "WEB_CONTEXT_CANCELED":
                i = 17058;
                break;
            case "REQUIRES_SECOND_FACTOR_AUTH":
                i = 17078;
                break;
            case "MISSING_CLIENT_IDENTIFIER":
                i = 17093;
                break;
            case "INVALID_MESSAGE_PAYLOAD":
                i = 17031;
                break;
            case "RESET_PASSWORD_EXCEED_LIMIT":
                i = 17010;
                break;
            case "INVALID_PENDING_TOKEN":
                i = 17004;
                break;
            case "INVALID_CUSTOM_TOKEN":
                i = 17000;
                break;
            case "INVALID_PASSWORD":
                i = 17009;
                break;
            case "<<Network Error>>":
                i = 17020;
                break;
            case "INVALID_RECAPTCHA_TOKEN":
                i = 17202;
                break;
            case "SESSION_EXPIRED":
                i = 17051;
                break;
            case "MISSING_CODE":
                i = 17043;
                break;
            case "FEDERATED_USER_ID_ALREADY_LINKED":
                i = 17025;
                break;
            case "MISSING_RECAPTCHA_TOKEN":
                i = 17201;
                break;
            case "INVALID_IDENTIFIER":
                i = 17008;
                break;
            case "USER_DISABLED":
                i = 17005;
                break;
            case "INVALID_PHONE_NUMBER":
                i = 17042;
                break;
            case "INVALID_APP_CREDENTIAL":
                i = 17028;
                break;
            case "TOO_MANY_ATTEMPTS_TRY_LATER":
                i = 17010;
                break;
            case "PASSWORD_DOES_NOT_MEET_REQUIREMENTS":
                i = 17211;
                break;
            case "MISSING_CONTINUE_URI":
                i = 17040;
                break;
            case "MISSING_SESSION_INFO":
                i = 17045;
                break;
            case "EMAIL_CHANGE_NEEDS_VERIFICATION":
                i = 17090;
                break;
            case "UNSUPPORTED_TENANT_OPERATION":
                i = 17073;
                break;
            default:
                i = 17499;
                break;
        }
        if (i != 17499) {
            return new Status(i, str2, null, null);
        }
        if (str2 == null) {
            return new Status(17499, str, null, null);
        }
        return new Status(17499, str + ':' + str2, null, null);
    }

    /* JADX INFO: renamed from: J */
    public static dj3 m5292J(ry0 ry0Var) throws GeneralSecurityException {
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            pt1.m6581o("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            sr3 sr3VarM7346w = sr3.m7346w(hd3Var, md3.f7734a);
            if (sr3VarM7346w.m7348u() == 0) {
                return dj3.m2271P(m5296N((pg3) ry0Var.f11745e), new z42(sa3.m7230a(sr3VarM7346w.m7349x().m3687B())), (Integer) ry0Var.f11746f);
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (vd3 unused) {
            xv2.m8669l("Parsing ChaCha20Poly1305Key failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m5293K(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }

    /* JADX INFO: renamed from: L */
    public static hj3 m5294L(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            pt1.m6581o("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            tr3.m7590v(hd3Var, md3.f7734a);
            return new hj3(m5296N((pg3) za3Var.f15364d));
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: M */
    public static pg3 m5295M(ji3 ji3Var) throws GeneralSecurityException {
        if (ji3Var == ji3.f6203f) {
            return pg3.f10317c;
        }
        if (ji3Var == ji3.f6204g) {
            return pg3.f10320f;
        }
        if (ji3Var == ji3.f6205h) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(ji3Var.f6216b));
    }

    /* JADX INFO: renamed from: N */
    public static ji3 m5296N(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return ji3.f6203f;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return ji3.f6204g;
        }
        if (pg3Var == pg3.f10319e) {
            return ji3.f6205h;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: a */
    public static final void m5297a(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace('.', '/');
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5298b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static int m5299c(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: d */
    public static int m5300d(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: e */
    public static lz0 m5301e(Bundle bundle) throws mz0 {
        bundle.getClass();
        try {
            String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            string.getClass();
            string2.getClass();
            return new lz0(string, string2, string3, string4, string5, uri, string6);
        } catch (Exception e) {
            throw new mz0(e);
        }
    }

    /* JADX INFO: renamed from: f */
    public static v82 m5302f(String str) {
        List list;
        int length = str.length();
        boolean z = false;
        iw2.m4271v(length >= 2, "Invalid path \"%s\"", str);
        if (length == 2) {
            if (str.charAt(0) == 1 && str.charAt(1) == 1) {
                z = true;
            }
            iw2.m4271v(z, "Non-empty path \"%s\" had length 2", str);
            list = Collections.EMPTY_LIST;
        } else {
            int length2 = str.length() - 2;
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < length) {
                int iIndexOf = str.indexOf(1, i);
                if (iIndexOf < 0 || iIndexOf > length2) {
                    pt1.m6581o(hl0.m3742g("Invalid encoded resource path: \"", str, "\""));
                    return null;
                }
                int i2 = iIndexOf + 1;
                char cCharAt = str.charAt(i2);
                if (cCharAt == 1) {
                    String strSubstring = str.substring(i, iIndexOf);
                    if (sb.length() != 0) {
                        sb.append(strSubstring);
                        strSubstring = sb.toString();
                        sb.setLength(0);
                    }
                    arrayList.add(strSubstring);
                } else if (cCharAt == 16) {
                    sb.append(str.substring(i, iIndexOf));
                    sb.append((char) 0);
                } else {
                    if (cCharAt != 17) {
                        pt1.m6581o(hl0.m3742g("Invalid encoded resource path: \"", str, "\""));
                        return null;
                    }
                    sb.append(str.substring(i, i2));
                }
                i = iIndexOf + 2;
            }
            list = arrayList;
        }
        return v82.m7941y(list);
    }

    /* JADX INFO: renamed from: g */
    public static String m5303g(double d) {
        StringBuilder sb = new StringBuilder(16);
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        for (int i = 7; i >= 0; i--) {
            int i2 = (int) ((jDoubleToLongBits >>> (i * 8)) & 255);
            char[] cArr = f7700e;
            sb.append(cArr[(i2 >> 4) & 15]);
            sb.append(cArr[i2 & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m5304h(AbstractC0836sg abstractC0836sg) {
        StringBuilder sb = new StringBuilder();
        int size = abstractC0836sg.f11958a.size();
        for (int i = 0; i < size; i++) {
            if (sb.length() > 0) {
                sb.append((char) 1);
                sb.append((char) 1);
            }
            String strM7282v = abstractC0836sg.m7282v(i);
            int length = strM7282v.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = strM7282v.charAt(i2);
                if (cCharAt == 0) {
                    sb.append((char) 1);
                    sb.append((char) 16);
                } else if (cCharAt != 1) {
                    sb.append(cCharAt);
                } else {
                    sb.append((char) 1);
                    sb.append((char) 17);
                }
            }
        }
        sb.append((char) 1);
        sb.append((char) 1);
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public static void m5305i(String str, Bundle bundle) {
        if (bundle.containsKey(str)) {
            return;
        }
        pt1.m6581o("Bundle must contain ".concat(str));
    }

    /* JADX INFO: renamed from: j */
    public static int m5306j(double d, long j) {
        if (Double.isNaN(d) || d < -9.223372036854776E18d) {
            return -1;
        }
        if (d >= 9.223372036854776E18d) {
            return 1;
        }
        int iCompare = Long.compare((long) d, j);
        return iCompare != 0 ? iCompare : m5307k(d, j);
    }

    /* JADX INFO: renamed from: k */
    public static int m5307k(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        if (d > d2) {
            return 1;
        }
        if (d == d2) {
            return 0;
        }
        if (Double.isNaN(d2)) {
            return !Double.isNaN(d) ? 1 : 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public static String m5308l(int i) {
        return li2.m5066g("activity with result code: ", i, " indicating not RESULT_OK");
    }

    /* JADX INFO: renamed from: p */
    public static SharedPreferences m5309p(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* JADX INFO: renamed from: r */
    public static void m5310r(String str, boolean z) {
        if (z) {
            return;
        }
        Log.w("FirebaseDatabase", "Assertion failed: ".concat(str));
    }

    /* JADX INFO: renamed from: s */
    public static void m5311s(boolean z) {
        m5310r("", z);
    }

    /* JADX INFO: renamed from: t */
    public static li1 m5312t(Object obj, Object obj2) {
        li1 li1VarM5059d = (li1) obj;
        li1 li1Var = (li1) obj2;
        if (!li1Var.isEmpty()) {
            if (!li1VarM5059d.f7278a) {
                li1VarM5059d = li1VarM5059d.m5059d();
            }
            li1VarM5059d.m5058c();
            if (!li1Var.isEmpty()) {
                li1VarM5059d.putAll(li1Var);
            }
        }
        return li1VarM5059d;
    }

    /* JADX INFO: renamed from: u */
    public static void m5313u(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* JADX INFO: renamed from: v */
    public static zv1 m5314v(String str) {
        String strSubstring;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme == null) {
                throw new IllegalArgumentException("Database URL does not specify a URL scheme");
            }
            String host = uri.getHost();
            if (host == null) {
                throw new IllegalArgumentException("Database URL does not specify a valid host");
            }
            String queryParameter = uri.getQueryParameter("ns");
            if (queryParameter == null) {
                queryParameter = host.split("\\.", -1)[0].toLowerCase(Locale.US);
            }
            m72 m72Var = new m72();
            m72Var.f7650a = host.toLowerCase(Locale.US);
            int port = uri.getPort();
            if (port != -1) {
                m72Var.f7651b = scheme.equals("https") || scheme.equals("wss");
                m72Var.f7650a += ":" + port;
            } else {
                m72Var.f7651b = true;
            }
            m72Var.f7652c = queryParameter;
            int iIndexOf = str.indexOf("//");
            if (iIndexOf == -1) {
                throw new v30("Firebase Database URL is missing URL scheme");
            }
            String strSubstring2 = str.substring(iIndexOf + 2);
            int iIndexOf2 = strSubstring2.indexOf("/");
            if (iIndexOf2 != -1) {
                int iIndexOf3 = strSubstring2.indexOf("?");
                strSubstring = iIndexOf3 != -1 ? strSubstring2.substring(iIndexOf2 + 1, iIndexOf3) : strSubstring2.substring(iIndexOf2 + 1);
            } else {
                strSubstring = "";
            }
            String strReplace = strSubstring.replace("+", " ");
            ex2.m2855b(strReplace);
            zv1 zv1Var = new zv1();
            zv1Var.f15750b = new iw1(strReplace);
            zv1Var.f15749a = m72Var;
            return zv1Var;
        } catch (Exception e) {
            throw new v30("Invalid Firebase Database url specified: ".concat(str), e);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m5315w(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    /* JADX INFO: renamed from: x */
    public static void m5316x(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            AbstractC0334f2.m2886f(window, z);
        } else {
            if (i >= 30) {
                AbstractC0334f2.m2885e(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m5317y(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (UnsupportedEncodingException unused) {
            pt1.m6575i("UTF-8 encoding is required for Firebase Database to run!");
            return null;
        } catch (NoSuchAlgorithmException e) {
            C0933v1.m7863j("Missing SHA-1 MessageDigest provider.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static String m5318z(String str) {
        String strReplace = str.indexOf(92) != -1 ? str.replace("\\", "\\\\") : str;
        if (str.indexOf(34) != -1) {
            strReplace = strReplace.replace("\"", "\\\"");
        }
        return "\"" + strReplace + '\"';
    }

    /* JADX INFO: renamed from: C */
    public final void m5319C(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.f7705a) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m5320m() {
        int i = this.f7705a;
        SideSheetBehavior sideSheetBehavior = this.f7706b;
        switch (i) {
            case 0:
                return Math.max(0, sideSheetBehavior.f2145n + sideSheetBehavior.f2146o);
            default:
                return Math.max(0, (sideSheetBehavior.f2144m - sideSheetBehavior.f2143l) - sideSheetBehavior.f2146o);
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m5321n() {
        int i = this.f7705a;
        SideSheetBehavior sideSheetBehavior = this.f7706b;
        switch (i) {
            case 0:
                return (-sideSheetBehavior.f2143l) - sideSheetBehavior.f2146o;
            default:
                return sideSheetBehavior.f2144m;
        }
    }

    /* JADX INFO: renamed from: o */
    public final int m5322o(View view) {
        int i = this.f7705a;
        SideSheetBehavior sideSheetBehavior = this.f7706b;
        switch (i) {
            case 0:
                return view.getRight() + sideSheetBehavior.f2146o;
            default:
                return view.getLeft() - sideSheetBehavior.f2146o;
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m5323q() {
        switch (this.f7705a) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }
}
