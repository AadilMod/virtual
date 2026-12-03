package p000;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class l51 {

    /* JADX INFO: renamed from: a */
    public static final C1029xn f7078a = new C1029xn('.');

    /* JADX INFO: renamed from: b */
    public static final C1029xn f7079b = new C1029xn(':');

    static {
        mg3 mg3Var = new mg3(7);
        byte[] bArrM4960b = m4960b("127.0.0.1", mg3Var);
        if (bArrM4960b == null) {
            Locale locale = Locale.ROOT;
            pt1.m6581o("'127.0.0.1' is not an IP string literal.");
            return;
        }
        mg3 mg3Var2 = new mg3(7);
        byte[] bArrM4960b2 = m4960b("0.0.0.0", mg3Var2);
        if (bArrM4960b2 != null) {
        } else {
            Locale locale2 = Locale.ROOT;
            pt1.m6581o("'0.0.0.0' is not an IP string literal.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static InetAddress m4959a(String str, byte[] bArr) {
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            if (str == null) {
                return byAddress;
            }
            wx0.m8383g("Unexpected state, scope should only appear for ipv6", byAddress instanceof Inet6Address);
            Inet6Address inet6Address = (Inet6Address) byAddress;
            int length = str.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (i <= 214748364) {
                    int i3 = i * 10;
                    int iDigit = Character.digit(str.charAt(i2), 10);
                    if (iDigit >= 0) {
                        i = i3 + iDigit;
                    }
                }
                i = -1;
            }
            if (i != -1) {
                return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), i);
            }
            try {
                NetworkInterface byName = NetworkInterface.getByName(str);
                if (byName != null) {
                    return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), byName);
                }
                Locale locale = Locale.ROOT;
                throw new IllegalArgumentException("No such interface: '" + str + "'");
            } catch (SocketException e) {
                e = e;
                throw new IllegalArgumentException("No such interface: " + str, e);
            } catch (UnknownHostException e2) {
                e = e2;
                throw new IllegalArgumentException("No such interface: " + str, e);
            }
        } catch (UnknownHostException e3) {
            C0933v1.m7857d(e3);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0151 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0088 A[PHI: r13
      0x0088: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v14 java.lang.String) binds: [B:22:0x0039, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x0119 A[Catch: NumberFormatException -> 0x0166, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x011f A[Catch: NumberFormatException -> 0x0166, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c A[Catch: NumberFormatException -> 0x0166, LOOP:3: B:83:0x012a->B:84:0x012c, LOOP_END, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0132 A[Catch: NumberFormatException -> 0x0166, TryCatch #0 {NumberFormatException -> 0x0166, blocks: (B:71:0x010b, B:75:0x0113, B:77:0x0119, B:79:0x011f, B:80:0x0123, B:84:0x012c, B:93:0x014e, B:85:0x0132, B:91:0x013c, B:92:0x014a, B:94:0x0151, B:95:0x0156), top: B:105:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX INFO: renamed from: b */
    public static byte[] m4960b(String str, mg3 mg3Var) {
        int i;
        int iM3369g;
        int i2;
        int i3;
        ByteBuffer byteBufferAllocate;
        int iIndexOf;
        int i4;
        int i5;
        int i6 = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            i = 1;
            if (i6 >= str.length()) {
                i6 = -1;
                break;
            }
            char cCharAt = str.charAt(i6);
            if (cCharAt == '.') {
                z = true;
            } else {
                if (cCharAt != ':') {
                    if (cCharAt == '%') {
                        break;
                    }
                    if (Character.digit(cCharAt, 16) == -1) {
                    }
                    return null;
                }
                if (z) {
                    return null;
                }
                z2 = true;
            }
            i6++;
        }
        if (z2) {
            if (z) {
                int iLastIndexOf = str.lastIndexOf(58) + 1;
                String strSubstring = str.substring(0, iLastIndexOf);
                byte[] bArrM4962d = m4962d(str.substring(iLastIndexOf));
                str = bArrM4962d == null ? null : strSubstring + Integer.toHexString(((bArrM4962d[0] & 255) << 8) | (bArrM4962d[1] & 255)) + ":" + Integer.toHexString((bArrM4962d[3] & 255) | ((bArrM4962d[2] & 255) << 8));
                if (str != null) {
                    if (i6 != -1) {
                        if (mg3Var != null) {
                            mg3Var.f7790b = str.substring(i6 + 1);
                        }
                        str = str.substring(0, i6);
                    }
                    iM3369g = f7079b.m3369g(str);
                    if (iM3369g >= 2 && iM3369g <= 8) {
                        int i7 = iM3369g + 1;
                        i2 = 8 - i7;
                        boolean z3 = false;
                        for (i3 = 0; i3 < str.length() - 1; i3++) {
                            if (str.charAt(i3) != ':' && str.charAt(i3 + 1) == ':') {
                                if (!z3) {
                                    int i8 = i2 + 1;
                                    if (i3 == 0) {
                                        i8 = i2 + 2;
                                    }
                                    if (i3 == str.length() - 2) {
                                        i8++;
                                    }
                                    i2 = i8;
                                    z3 = true;
                                }
                            }
                        }
                        if ((str.charAt(0) == ':' || str.charAt(1) == ':') && ((str.charAt(str.length() - 1) != ':' || str.charAt(str.length() - 2) == ':') && ((!z3 || i2 > 0) && (z3 || i7 == 8)))) {
                            byteBufferAllocate = ByteBuffer.allocate(16);
                            try {
                                if (str.charAt(0) != ':') {
                                    i = 0;
                                }
                                while (i < str.length()) {
                                    iIndexOf = str.indexOf(58, i);
                                    if (iIndexOf == -1) {
                                        iIndexOf = str.length();
                                    }
                                    if (str.charAt(i) == ':') {
                                        for (i5 = 0; i5 < i2; i5++) {
                                            byteBufferAllocate.putShort((short) 0);
                                        }
                                    } else {
                                        i4 = iIndexOf - i;
                                        if (i4 > 0 || i4 > 4) {
                                            throw new NumberFormatException();
                                        }
                                        int iDigit = 0;
                                        while (i < iIndexOf) {
                                            iDigit = (iDigit << 4) | Character.digit(str.charAt(i), 16);
                                            i++;
                                        }
                                        byteBufferAllocate.putShort((short) iDigit);
                                    }
                                    i = iIndexOf + 1;
                                }
                                return byteBufferAllocate.array();
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if (i6 != -1) {
                    if (mg3Var != null) {
                        mg3Var.f7790b = str.substring(i6 + 1);
                    }
                    str = str.substring(0, i6);
                }
                iM3369g = f7079b.m3369g(str);
                if (iM3369g >= 2) {
                    int i9 = iM3369g + 1;
                    i2 = 8 - i9;
                    boolean z4 = false;
                    while (i3 < str.length() - 1) {
                        if (str.charAt(i3) != ':') {
                        }
                    }
                    if (str.charAt(0) == ':') {
                        byteBufferAllocate = ByteBuffer.allocate(16);
                        if (str.charAt(0) != ':') {
                            i = 0;
                        }
                        while (i < str.length()) {
                            iIndexOf = str.indexOf(58, i);
                            if (iIndexOf == -1) {
                                iIndexOf = str.length();
                            }
                            if (str.charAt(i) == ':') {
                                i4 = iIndexOf - i;
                                if (i4 > 0) {
                                }
                                throw new NumberFormatException();
                            }
                            while (i5 < i2) {
                                byteBufferAllocate.putShort((short) 0);
                            }
                            i = iIndexOf + 1;
                        }
                        return byteBufferAllocate.array();
                    }
                    byteBufferAllocate = ByteBuffer.allocate(16);
                    if (str.charAt(0) != ':') {
                        i = 0;
                    }
                    while (i < str.length()) {
                        iIndexOf = str.indexOf(58, i);
                        if (iIndexOf == -1) {
                            iIndexOf = str.length();
                        }
                        if (str.charAt(i) == ':') {
                            i4 = iIndexOf - i;
                            if (i4 > 0) {
                            }
                            throw new NumberFormatException();
                        }
                        while (i5 < i2) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                        i = iIndexOf + 1;
                    }
                    return byteBufferAllocate.array();
                }
            }
        } else if (z && i6 == -1) {
            return m4962d(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static byte m4961c(int i, int i2, String str) {
        int i3 = i2 - i;
        if (i3 <= 0 || i3 > 3) {
            throw new NumberFormatException();
        }
        if (i3 > 1 && str.charAt(i) == '0') {
            throw new NumberFormatException();
        }
        int i4 = 0;
        while (i < i2) {
            int i5 = i4 * 10;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i4 = i5 + iDigit;
            i++;
        }
        if (i4 <= 255) {
            return (byte) i4;
        }
        throw new NumberFormatException();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m4962d(String str) {
        if (f7078a.m3369g(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int iIndexOf = str.indexOf(46, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i2] = m4961c(i, iIndexOf, str);
                i = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }
}
