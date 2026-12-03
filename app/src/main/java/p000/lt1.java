package p000;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public final class lt1 implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final lt1 f7447a = new lt1();

    /* JADX INFO: renamed from: b */
    public static final Pattern f7448b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: a */
    public static List m5142a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX INFO: renamed from: b */
    public static boolean m5143b(String str, X509Certificate x509Certificate) {
        boolean z;
        boolean z2;
        String str2;
        char[] cArr;
        char c;
        int i;
        char c2;
        boolean z3 = false;
        boolean z4 = true;
        if (f7448b.matcher(str).matches()) {
            List listM5142a = m5142a(x509Certificate, 7);
            int size = listM5142a.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (str.equalsIgnoreCase((String) listM5142a.get(i2))) {
                    return true;
                }
            }
            return false;
        }
        String strM3812p = ho3.m3812p(str);
        char c3 = 2;
        List listM5142a2 = m5142a(x509Certificate, 2);
        int size2 = listM5142a2.size();
        int i3 = 0;
        boolean z5 = false;
        while (i3 < size2) {
            if (m5144c(strM3812p, (String) listM5142a2.get(i3))) {
                return true;
            }
            i3++;
            z5 = true;
        }
        if (!z5) {
            wa0 wa0Var = new wa0(x509Certificate.getSubjectX500Principal());
            wa0Var.f13790c = 0;
            wa0Var.f13791d = 0;
            wa0Var.f13792e = 0;
            wa0Var.f13793f = 0;
            String str3 = wa0Var.f13788a;
            wa0Var.f13794g = str3.toCharArray();
            String strM8218c = wa0Var.m8218c();
            String str4 = null;
            if (strM8218c == null) {
                z = z3;
            } else {
                while (true) {
                    int i4 = wa0Var.f13790c;
                    int i5 = wa0Var.f13789b;
                    if (i4 == i5) {
                        break;
                    }
                    char c4 = wa0Var.f13794g[i4];
                    char c5 = c3;
                    z = z3;
                    if (c4 == '\"') {
                        z2 = z4;
                        int i6 = i4 + 1;
                        wa0Var.f13790c = i6;
                        wa0Var.f13791d = i6;
                        wa0Var.f13792e = i6;
                        while (true) {
                            int i7 = wa0Var.f13790c;
                            if (i7 == i5) {
                                C0933v1.m7860g("Unexpected end of DN: ".concat(str3));
                                return z;
                            }
                            char[] cArr2 = wa0Var.f13794g;
                            char c6 = cArr2[i7];
                            if (c6 == '\"') {
                                wa0Var.f13790c = i7 + 1;
                                while (true) {
                                    int i8 = wa0Var.f13790c;
                                    if (i8 >= i5 || wa0Var.f13794g[i8] != ' ') {
                                        break;
                                    }
                                    wa0Var.f13790c = i8 + 1;
                                }
                                char[] cArr3 = wa0Var.f13794g;
                                int i9 = wa0Var.f13791d;
                                str2 = new String(cArr3, i9, wa0Var.f13792e - i9);
                                break;
                            }
                            int i10 = wa0Var.f13792e;
                            if (c6 == '\\') {
                                cArr2[i10] = wa0Var.m8217b();
                            } else {
                                cArr2[i10] = c6;
                            }
                            wa0Var.f13790c++;
                            wa0Var.f13792e++;
                        }
                    } else if (c4 == '#') {
                        z2 = z4;
                        if (i4 + 4 >= i5) {
                            C0933v1.m7860g("Unexpected end of DN: ".concat(str3));
                            return z;
                        }
                        wa0Var.f13791d = i4;
                        wa0Var.f13790c = i4 + 1;
                        while (true) {
                            int i11 = wa0Var.f13790c;
                            if (i11 == i5 || (c = (cArr = wa0Var.f13794g)[i11]) == '+' || c == ',' || c == ';') {
                                wa0Var.f13792e = i11;
                                break;
                            }
                            if (c == ' ') {
                                wa0Var.f13792e = i11;
                                wa0Var.f13790c = i11 + 1;
                                while (true) {
                                    int i12 = wa0Var.f13790c;
                                    if (i12 >= i5 || wa0Var.f13794g[i12] != ' ') {
                                        break;
                                    }
                                    wa0Var.f13790c = i12 + 1;
                                }
                            } else {
                                if (c >= 'A' && c <= 'F') {
                                    cArr[i11] = (char) (c + ' ');
                                }
                                wa0Var.f13790c = i11 + 1;
                            }
                        }
                        int i13 = wa0Var.f13792e;
                        int i14 = wa0Var.f13791d;
                        int i15 = i13 - i14;
                        if (i15 < 5 || (i15 & 1) == 0) {
                            C0933v1.m7860g("Unexpected end of DN: ".concat(str3));
                            return z;
                        }
                        int i16 = i15 / 2;
                        byte[] bArr = new byte[i16];
                        int i17 = i14 + 1;
                        for (?? r12 = z; r12 < i16; r12++) {
                            bArr[r12] = (byte) wa0Var.m8216a(i17);
                            i17 += 2;
                        }
                        str2 = new String(wa0Var.f13794g, wa0Var.f13791d, i15);
                    } else if (c4 == '+' || c4 == ',' || c4 == ';') {
                        z2 = z4;
                        str2 = "";
                    } else {
                        wa0Var.f13791d = i4;
                        wa0Var.f13792e = i4;
                        while (true) {
                            int i18 = wa0Var.f13790c;
                            char[] cArr4 = wa0Var.f13794g;
                            if (i18 >= i5) {
                                int i19 = wa0Var.f13791d;
                                str2 = new String(cArr4, i19, wa0Var.f13792e - i19);
                                z2 = z4;
                            } else {
                                char c7 = cArr4[i18];
                                if (c7 != ' ') {
                                    if (c7 != ';') {
                                        if (c7 == '\\') {
                                            z2 = z4;
                                            int i20 = wa0Var.f13792e;
                                            wa0Var.f13792e = i20 + 1;
                                            cArr4[i20] = wa0Var.m8217b();
                                            wa0Var.f13790c++;
                                        } else if (c7 != '+' && c7 != ',') {
                                            int i21 = wa0Var.f13792e;
                                            z2 = z4;
                                            wa0Var.f13792e = i21 + 1;
                                            cArr4[i21] = c7;
                                            wa0Var.f13790c = i18 + 1;
                                        }
                                        z4 = z2;
                                    }
                                    z2 = z4;
                                    int i22 = wa0Var.f13791d;
                                    str2 = new String(cArr4, i22, wa0Var.f13792e - i22);
                                } else {
                                    z2 = z4;
                                    int i23 = wa0Var.f13792e;
                                    wa0Var.f13793f = i23;
                                    wa0Var.f13790c = i18 + 1;
                                    wa0Var.f13792e = i23 + 1;
                                    cArr4[i23] = ' ';
                                    while (true) {
                                        i = wa0Var.f13790c;
                                        if (i >= i5) {
                                            break;
                                        }
                                        char[] cArr5 = wa0Var.f13794g;
                                        if (cArr5[i] != ' ') {
                                            break;
                                        }
                                        int i24 = wa0Var.f13792e;
                                        wa0Var.f13792e = i24 + 1;
                                        cArr5[i24] = ' ';
                                        wa0Var.f13790c = i + 1;
                                    }
                                    if (i == i5 || (c2 = wa0Var.f13794g[i]) == ',' || c2 == '+' || c2 == ';') {
                                        char[] cArr6 = wa0Var.f13794g;
                                        int i25 = wa0Var.f13791d;
                                        str2 = new String(cArr6, i25, wa0Var.f13793f - i25);
                                    } else {
                                        z4 = z2;
                                    }
                                }
                            }
                        }
                    }
                    if ("cn".equalsIgnoreCase(strM8218c)) {
                        str4 = str2;
                    } else {
                        int i26 = wa0Var.f13790c;
                        if (i26 < i5) {
                            char c8 = wa0Var.f13794g[i26];
                            if (c8 != ',' && c8 != ';' && c8 != '+') {
                                C0933v1.m7860g("Malformed DN: ".concat(str3));
                                return z;
                            }
                            wa0Var.f13790c = i26 + 1;
                            strM8218c = wa0Var.m8218c();
                            if (strM8218c == null) {
                                C0933v1.m7860g("Malformed DN: ".concat(str3));
                                return z;
                            }
                            c3 = c5;
                            z3 = z;
                            z4 = z2;
                        }
                    }
                }
                z = z3;
            }
            return str4 != null ? m5144c(strM3812p, str4) : z;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5144c(String str, String str2) {
        if (str == null || str.length() == 0 || str.startsWith(".") || str.endsWith("..") || str2 == null || str2.length() == 0 || str2.startsWith(".") || str2.endsWith("..")) {
            return false;
        }
        if (!str.endsWith(".")) {
            str = str.concat(".");
        }
        if (!str2.endsWith(".")) {
            str2 = str2.concat(".");
        }
        String strM3812p = ho3.m3812p(str2);
        if (!strM3812p.contains("*")) {
            return str.equals(strM3812p);
        }
        if (!strM3812p.startsWith("*.") || strM3812p.indexOf(42, 1) != -1 || str.length() < strM3812p.length() || "*.".equals(strM3812p)) {
            return false;
        }
        String strSubstring = strM3812p.substring(1);
        if (!str.endsWith(strSubstring)) {
            return false;
        }
        int length = str.length() - strSubstring.length();
        return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                int i3 = 0;
                while (i < length2) {
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 2048) {
                        i3 += (127 - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i) == cCharAt2) {
                                pt1.m6581o(hl0.m3740e(i, "Unpaired surrogate at index "));
                                return false;
                            }
                            i++;
                        }
                    }
                    i++;
                }
                i2 += i3;
                break;
            }
            i2 += (127 - cCharAt) >>> 31;
            i++;
        }
        if (i2 < length) {
            xv2.m8663f(((long) i2) + 4294967296L);
            return false;
        }
        if (i2 == str.length()) {
            try {
                return m5143b(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
