package p000;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ov2 {

    /* JADX INFO: renamed from: h */
    public static final BitSet f9977h = BitSet.valueOf(new long[]{287948901175001088L});

    /* JADX INFO: renamed from: i */
    public static final BitSet f9978i = BitSet.valueOf(new long[]{0, 576460743847706622L});

    /* JADX INFO: renamed from: j */
    public static final BitSet f9979j = BitSet.valueOf(new long[]{288063250384289792L, 576460743847706622L});

    /* JADX INFO: renamed from: k */
    public static final BitSet f9980k = BitSet.valueOf(new long[]{288054454291267584L, 5188146764422578174L});

    /* JADX INFO: renamed from: l */
    public static final BitSet f9981l;

    /* JADX INFO: renamed from: m */
    public static final BitSet f9982m;

    /* JADX INFO: renamed from: n */
    public static final BitSet f9983n;

    /* JADX INFO: renamed from: o */
    public static final BitSet f9984o;

    /* JADX INFO: renamed from: p */
    public static final BitSet f9985p;

    /* JADX INFO: renamed from: q */
    public static final BitSet f9986q;

    /* JADX INFO: renamed from: r */
    public static final char[] f9987r;

    /* JADX INFO: renamed from: a */
    public final String f9988a;

    /* JADX INFO: renamed from: b */
    public final String f9989b;

    /* JADX INFO: renamed from: c */
    public final String f9990c;

    /* JADX INFO: renamed from: d */
    public final String f9991d;

    /* JADX INFO: renamed from: e */
    public final String f9992e;

    /* JADX INFO: renamed from: f */
    public final String f9993f;

    /* JADX INFO: renamed from: g */
    public final String f9994g;

    static {
        BitSet.valueOf(new long[]{-8935000888854970368L, 671088641});
        BitSet.valueOf(new long[]{2882338748320710656L});
        BitSet.valueOf(new long[]{-6052662140534259712L, 671088641});
        f9981l = BitSet.valueOf(new long[]{3170393202611978240L, 5188146764422578174L});
        f9982m = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578174L});
        f9983n = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578175L});
        f9984o = BitSet.valueOf(new long[]{3458764316252045312L, 5188146764422578175L});
        BitSet bitSetValueOf = BitSet.valueOf(new long[]{-5764607720602730496L, 5188146764422578175L});
        f9985p = bitSetValueOf;
        f9986q = bitSetValueOf;
        f9987r = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public ov2(C0925uu c0925uu) {
        String str = (String) c0925uu.f12994a;
        wx0.m8388l(str, "scheme");
        this.f9988a = str;
        this.f9989b = (String) c0925uu.f12998e;
        String str2 = (String) c0925uu.f12999f;
        this.f9990c = str2;
        this.f9991d = (String) c0925uu.f13000m;
        String str3 = (String) c0925uu.f12995b;
        this.f9992e = str3;
        this.f9993f = (String) c0925uu.f12996c;
        this.f9994g = (String) c0925uu.f12997d;
        if (str2 == null) {
            if (str3.startsWith("//")) {
                pt1.m6581o("No authority -- Path cannot start with '//'");
                throw null;
            }
        } else {
            if (str3.isEmpty() || str3.startsWith("/")) {
                return;
            }
            pt1.m6581o("Has authority -- Non-empty path must start with '/'");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6353a(String str, BitSet bitSet) {
        if (str == null) {
            return null;
        }
        CharsetEncoder charsetEncoderNewEncoder = StandardCharsets.UTF_8.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        try {
            ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str));
            StringBuilder sb = new StringBuilder();
            while (byteBufferEncode.hasRemaining()) {
                byte b = byteBufferEncode.get();
                int i = b & 255;
                if (bitSet.get(i)) {
                    sb.append((char) i);
                } else {
                    sb.append('%');
                    char[] cArr = f9987r;
                    sb.append(cArr[(b & 240) >> 4]);
                    sb.append(cArr[b & 15]);
                }
            }
            return sb.toString();
        } catch (MalformedInputException e) {
            throw new IllegalArgumentException("Malformed input", e);
        } catch (CharacterCodingException e2) {
            throw new C0961vt(10, e2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static ov2 m6354c(String str) {
        int i;
        C0925uu c0925uu = new C0925uu();
        int length = str.length();
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 < length) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == ':') {
                    break;
                }
                if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    i2++;
                }
            }
            i2 = -1;
            break;
        }
        if (i2 < 0) {
            pt1.m6581o("Missing required scheme.");
            return null;
        }
        c0925uu.m7811o(str.substring(0, i2));
        int i3 = i2 + 1;
        int i4 = i2 + 2;
        if (i4 < length && str.charAt(i3) == '/' && str.charAt(i4) == '/') {
            int i5 = i2 + 3;
            i3 = i5;
            while (i3 < length) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                    break;
                }
                i3++;
            }
            String strSubstring = str.substring(i5, i3);
            int iIndexOf = strSubstring.indexOf(64);
            if (iIndexOf >= 0) {
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                m6356e(strSubstring2, "userInfo", f9982m, null);
                c0925uu.f12998e = strSubstring2;
            } else {
                c0925uu.f12998e = null;
            }
            int i6 = iIndexOf >= 0 ? iIndexOf + 1 : 0;
            for (int length2 = strSubstring.length() - 1; length2 >= i6; length2--) {
                char cCharAt3 = strSubstring.charAt(length2);
                if (cCharAt3 == ':') {
                    i = length2;
                    break;
                }
                if (cCharAt3 == ']' || !f9977h.get(cCharAt3)) {
                    break;
                }
            }
            if (i < 0) {
                c0925uu.m7810n(strSubstring.substring(i6));
                c0925uu.f13000m = null;
            } else {
                c0925uu.m7810n(strSubstring.substring(i6, i));
                String strSubstring3 = strSubstring.substring(i + 1);
                if (!strSubstring3.isEmpty()) {
                    try {
                        Integer.parseInt(strSubstring3);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid port", e);
                    }
                }
                c0925uu.f13000m = strSubstring3;
            }
        }
        int i7 = i3;
        while (i7 < length) {
            char cCharAt4 = str.charAt(i7);
            if (cCharAt4 == '?' || cCharAt4 == '#') {
                break;
            }
            i7++;
        }
        String strSubstring4 = str.substring(i3, i7);
        m6355d(strSubstring4, null);
        c0925uu.f12995b = strSubstring4;
        if (i7 < length && str.charAt(i7) == '?') {
            int i8 = i7 + 1;
            int i9 = i8;
            while (i9 < length && str.charAt(i9) != '#') {
                i9++;
            }
            String strSubstring5 = str.substring(i8, i9);
            m6356e(strSubstring5, "query", f9985p, null);
            c0925uu.f12996c = strSubstring5;
            i7 = i9;
        }
        if (i7 < length && str.charAt(i7) == '#') {
            String strSubstring6 = str.substring(i7 + 1);
            m6356e(strSubstring6, "fragment", f9986q, null);
            c0925uu.f12997d = strSubstring6;
        }
        return c0925uu.m7805i();
    }

    /* JADX INFO: renamed from: d */
    public static void m6355d(String str, C0477j c0477j) {
        String strSubstring;
        int length;
        int iStartsWith = str.startsWith("/");
        while (iStartsWith < str.length()) {
            int iIndexOf = str.indexOf(47, iStartsWith);
            if (iIndexOf >= 0) {
                strSubstring = str.substring(iStartsWith, iIndexOf);
                length = iIndexOf + 1;
            } else {
                strSubstring = str.substring(iStartsWith);
                length = str.length();
            }
            if (c0477j != null) {
                c0477j.m4318d(m6357f(strSubstring));
            } else {
                m6356e(strSubstring, "path segment", f9983n, null);
            }
            iStartsWith = length;
        }
        if (!str.endsWith("/") || c0477j == null) {
            return;
        }
        c0477j.m4318d("");
    }

    /* JADX INFO: renamed from: e */
    public static void m6356e(String str, String str2, BitSet bitSet, ByteBuffer byteBuffer) {
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '%') {
                int i2 = i + 2;
                if (i2 >= str.length()) {
                    throw new IllegalArgumentException("Invalid percent-encoding at index " + i + " of " + str2 + ": " + ((Object) str));
                }
                int iDigit = Character.digit(str.charAt(i + 1), 16);
                int iDigit2 = Character.digit(str.charAt(i2), 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    throw new IllegalArgumentException("Invalid hex digit in " + str2 + " at index " + i + " of: " + ((Object) str));
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) ((iDigit << 4) | iDigit2));
                }
                i = i2;
            } else {
                if (bitSet != null && !bitSet.get(cCharAt)) {
                    throw new IllegalArgumentException("Invalid character in " + str2 + " at index " + i);
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) cCharAt);
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m6357f(String str) {
        if (str == null || str.indexOf(37) == -1) {
            return str;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        m6356e(str, "input", null, byteBufferAllocate);
        byteBufferAllocate.flip();
        try {
            CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            return charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(byteBufferAllocate).toString();
        } catch (CharacterCodingException e) {
            throw new C0961vt(10, e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6358b(StringBuilder sb) {
        String str = this.f9989b;
        if (str != null) {
            sb.append(str);
            sb.append('@');
        }
        String str2 = this.f9990c;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f9991d;
        if (str3 != null) {
            sb.append(':');
            sb.append(str3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ov2)) {
            return false;
        }
        ov2 ov2Var = (ov2) obj;
        return Objects.equals(this.f9988a, ov2Var.f9988a) && Objects.equals(this.f9989b, ov2Var.f9989b) && Objects.equals(this.f9990c, ov2Var.f9990c) && Objects.equals(this.f9991d, ov2Var.f9991d) && Objects.equals(this.f9992e, ov2Var.f9992e) && Objects.equals(this.f9993f, ov2Var.f9993f) && Objects.equals(this.f9994g, ov2Var.f9994g);
    }

    public final int hashCode() {
        return Objects.hash(this.f9988a, this.f9989b, this.f9990c, this.f9991d, this.f9992e, this.f9993f, this.f9994g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9988a);
        sb.append(':');
        if (this.f9990c != null) {
            sb.append("//");
            m6358b(sb);
        }
        sb.append(this.f9992e);
        String str = this.f9993f;
        if (str != null) {
            sb.append('?');
            sb.append(str);
        }
        String str2 = this.f9994g;
        if (str2 != null) {
            sb.append('#');
            sb.append(str2);
        }
        return sb.toString();
    }
}
