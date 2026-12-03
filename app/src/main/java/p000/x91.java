package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class x91 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final StringReader f14285a;

    /* JADX INFO: renamed from: n */
    public long f14292n;

    /* JADX INFO: renamed from: o */
    public int f14293o;

    /* JADX INFO: renamed from: p */
    public String f14294p;

    /* JADX INFO: renamed from: q */
    public int[] f14295q;

    /* JADX INFO: renamed from: s */
    public String[] f14297s;

    /* JADX INFO: renamed from: t */
    public int[] f14298t;

    /* JADX INFO: renamed from: b */
    public final char[] f14286b = new char[1024];

    /* JADX INFO: renamed from: c */
    public int f14287c = 0;

    /* JADX INFO: renamed from: d */
    public int f14288d = 0;

    /* JADX INFO: renamed from: e */
    public int f14289e = 0;

    /* JADX INFO: renamed from: f */
    public int f14290f = 0;

    /* JADX INFO: renamed from: m */
    public int f14291m = 0;

    /* JADX INFO: renamed from: r */
    public int f14296r = 1;

    public x91(StringReader stringReader) {
        int[] iArr = new int[32];
        this.f14295q = iArr;
        iArr[0] = 6;
        this.f14297s = new String[32];
        this.f14298t = new int[32];
        this.f14285a = stringReader;
    }

    /* JADX INFO: renamed from: A */
    public final String m8501A() {
        return " at line " + (this.f14289e + 1) + " column " + ((this.f14287c - this.f14290f) + 1) + " path " + m8512x();
    }

    /* JADX INFO: renamed from: B */
    public final int m8502B(boolean z) throws IOException {
        int i = this.f14287c;
        int i2 = this.f14288d;
        while (true) {
            if (i == i2) {
                this.f14287c = i;
                if (!m8511w(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(m8501A()));
                    }
                    return -1;
                }
                i = this.f14287c;
                i2 = this.f14288d;
            }
            int i3 = i + 1;
            char c = this.f14286b[i];
            if (c == '\n') {
                this.f14289e++;
                this.f14290f = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    if (c != '#') {
                        this.f14287c = i3;
                        return c;
                    }
                    this.f14287c = i3;
                    m8509f();
                    throw null;
                }
                this.f14287c = i3;
                if (i3 == i2) {
                    this.f14287c = i;
                    boolean zM8511w = m8511w(2);
                    this.f14287c++;
                    if (!zM8511w) {
                        return c;
                    }
                }
                m8509f();
                throw null;
            }
            i = i3;
        }
    }

    /* JADX INFO: renamed from: C */
    public final String m8503C(char c) throws C0323es {
        int i;
        char[] cArr;
        int i2;
        StringBuilder sb = null;
        do {
            int i3 = this.f14287c;
            int i4 = this.f14288d;
            while (true) {
                int i5 = i4;
                i = i3;
                while (true) {
                    cArr = this.f14286b;
                    if (i3 < i5) {
                        int i6 = i3 + 1;
                        char c2 = cArr[i3];
                        if (c2 == c) {
                            this.f14287c = i6;
                            int i7 = (i6 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i7);
                            }
                            sb.append(cArr, i, i7);
                            return sb.toString();
                        }
                        char c3 = '\n';
                        if (c2 == '\\') {
                            this.f14287c = i6;
                            int i8 = i6 - i;
                            int i9 = i8 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i8 * 2, 16));
                            }
                            sb.append(cArr, i, i9);
                            if (this.f14287c == this.f14288d && !m8511w(1)) {
                                m8507G("Unterminated escape sequence");
                                throw null;
                            }
                            int i10 = this.f14287c;
                            int i11 = i10 + 1;
                            this.f14287c = i11;
                            char c4 = cArr[i10];
                            if (c4 != '\n') {
                                if (c4 != '\"' && c4 != '\'' && c4 != '/' && c4 != '\\') {
                                    if (c4 == 'b') {
                                        c3 = '\b';
                                    } else if (c4 == 'f') {
                                        c3 = '\f';
                                    } else if (c4 == 'n') {
                                        continue;
                                    } else if (c4 == 'r') {
                                        c3 = '\r';
                                    } else if (c4 == 't') {
                                        c3 = '\t';
                                    } else {
                                        if (c4 != 'u') {
                                            m8507G("Invalid escape sequence");
                                            throw null;
                                        }
                                        if (i10 + 5 > this.f14288d && !m8511w(4)) {
                                            m8507G("Unterminated escape sequence");
                                            throw null;
                                        }
                                        int i12 = this.f14287c;
                                        int i13 = i12 + 4;
                                        int i14 = 0;
                                        while (i12 < i13) {
                                            char c5 = cArr[i12];
                                            int i15 = i14 << 4;
                                            if (c5 >= '0' && c5 <= '9') {
                                                i2 = c5 - '0';
                                            } else if (c5 >= 'a' && c5 <= 'f') {
                                                i2 = c5 - 'W';
                                            } else {
                                                if (c5 < 'A' || c5 > 'F') {
                                                    m8507G("Malformed Unicode escape \\u".concat(new String(cArr, this.f14287c, 4)));
                                                    throw null;
                                                }
                                                i2 = c5 - '7';
                                            }
                                            i14 = i2 + i15;
                                            i12++;
                                        }
                                        this.f14287c += 4;
                                        c3 = (char) i14;
                                    }
                                }
                                sb.append(c3);
                                i3 = this.f14287c;
                                i4 = this.f14288d;
                            } else {
                                this.f14289e++;
                                this.f14290f = i11;
                            }
                            c3 = c4;
                            sb.append(c3);
                            i3 = this.f14287c;
                            i4 = this.f14288d;
                        } else {
                            if (c2 == '\n') {
                                this.f14289e++;
                                this.f14290f = i6;
                            }
                            i3 = i6;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i3 - i) * 2, 16));
            }
            sb.append(cArr, i, i3 - i);
            this.f14287c = i3;
        } while (m8511w(1));
        m8507G("Unterminated string");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX INFO: renamed from: D */
    public final String m8504D() throws C0323es {
        char[] cArr;
        int i;
        String string;
        int i2 = 0;
        StringBuilder sb = null;
        do {
            int i3 = 0;
            while (true) {
                int i4 = this.f14287c + i3;
                int i5 = this.f14288d;
                cArr = this.f14286b;
                if (i4 < i5) {
                    char c = cArr[i4];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i3++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m8509f();
                        throw null;
                    }
                    i2 = i3;
                } else if (i3 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i3, 16));
                    }
                    sb.append(cArr, this.f14287c, i3);
                    this.f14287c += i3;
                } else if (!m8511w(i3 + 1)) {
                    i2 = i3;
                }
                i = this.f14287c;
                if (sb == null) {
                    string = new String(cArr, i, i2);
                } else {
                    sb.append(cArr, i, i2);
                    string = sb.toString();
                }
                this.f14287c += i2;
                return string;
            }
        } while (m8511w(1));
        i = this.f14287c;
        if (sb == null) {
            string = new String(cArr, i, i2);
        } else {
            sb.append(cArr, i, i2);
            string = sb.toString();
        }
        this.f14287c += i2;
        return string;
    }

    /* JADX INFO: renamed from: E */
    public final int m8505E() throws IOException {
        int iM8510g = this.f14291m;
        if (iM8510g == 0) {
            iM8510g = m8510g();
        }
        switch (iM8510g) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return 5;
            case 15:
            case 16:
                return 7;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m8506F(int i) throws C0323es {
        int i2 = this.f14296r;
        if (i2 - 1 >= 255) {
            throw new C0323es("Nesting limit 255 reached".concat(m8501A()));
        }
        int[] iArr = this.f14295q;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f14295q = Arrays.copyOf(iArr, i3);
            this.f14298t = Arrays.copyOf(this.f14298t, i3);
            this.f14297s = (String[]) Arrays.copyOf(this.f14297s, i3);
        }
        int[] iArr2 = this.f14295q;
        int i4 = this.f14296r;
        this.f14296r = i4 + 1;
        iArr2[i4] = i;
    }

    /* JADX INFO: renamed from: G */
    public final void m8507G(String str) throws C0323es {
        throw new C0323es(str + m8501A() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("malformed-json"));
    }

    /* JADX INFO: renamed from: H */
    public final IllegalStateException m8508H(String str) {
        String str2;
        String str3 = m8505E() == 9 ? "adapter-not-null-safe" : "unexpected-json-structure";
        StringBuilder sbM5073n = li2.m5073n("Expected ", str, " but was ");
        switch (m8505E()) {
            case 1:
                str2 = "BEGIN_ARRAY";
                break;
            case 2:
                str2 = "END_ARRAY";
                break;
            case 3:
                str2 = "BEGIN_OBJECT";
                break;
            case 4:
                str2 = "END_OBJECT";
                break;
            case 5:
                str2 = "NAME";
                break;
            case 6:
                str2 = "STRING";
                break;
            case 7:
                str2 = "NUMBER";
                break;
            case 8:
                str2 = "BOOLEAN";
                break;
            case 9:
                str2 = "NULL";
                break;
            case 10:
                str2 = "END_DOCUMENT";
                break;
            default:
                str2 = "null";
                break;
        }
        sbM5073n.append(str2);
        sbM5073n.append(m8501A());
        sbM5073n.append("\nSee ");
        sbM5073n.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str3));
        return new IllegalStateException(sbM5073n.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f14291m = 0;
        this.f14295q[0] = 8;
        this.f14296r = 1;
        this.f14285a.close();
    }

    /* JADX INFO: renamed from: f */
    public final void m8509f() throws C0323es {
        m8507G("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0141 A[PHI: r1 r4
      0x0141: PHI (r1v30 int) = (r1v29 int), (r1v44 int) binds: [B:94:0x012a, B:101:0x013d] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r4v6 int) = (r4v5 int), (r4v7 int) binds: [B:94:0x012a, B:101:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x0149  */
    /* JADX WARN: Code duplicated, block: B:106:0x014d  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:170:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:173:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:178:0x01fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:181:0x0206  */
    /* JADX WARN: Code duplicated, block: B:183:0x020c  */
    /* JADX WARN: Code duplicated, block: B:236:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0133  */
    /* JADX INFO: renamed from: g */
    public final int m8510g() throws IOException {
        int iM8502B;
        String str;
        String str2;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        char c2;
        int i7;
        int[] iArr = this.f14295q;
        int i8 = this.f14296r - 1;
        int i9 = iArr[i8];
        int i10 = 0;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iM8502B2 = m8502B(true);
            if (iM8502B2 != 44) {
                if (iM8502B2 == 59) {
                    m8509f();
                    throw null;
                }
                if (iM8502B2 == 93) {
                    this.f14291m = 4;
                    return 4;
                }
                m8507G("Unterminated array");
                throw null;
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iM8502B = m8502B(true)) != 44) {
                    if (iM8502B == 59) {
                        m8509f();
                        throw null;
                    }
                    if (iM8502B == 125) {
                        this.f14291m = 2;
                        return 2;
                    }
                    m8507G("Unterminated object");
                    throw null;
                }
                int iM8502B3 = m8502B(true);
                if (iM8502B3 == 34) {
                    this.f14291m = 13;
                    return 13;
                }
                if (iM8502B3 == 39) {
                    m8509f();
                    throw null;
                }
                if (iM8502B3 != 125) {
                    m8509f();
                    throw null;
                }
                if (i9 != 5) {
                    this.f14291m = 2;
                    return 2;
                }
                m8507G("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iM8502B4 = m8502B(true);
                if (iM8502B4 != 58) {
                    if (iM8502B4 != 61) {
                        m8507G("Expected ':'");
                        throw null;
                    }
                    m8509f();
                    throw null;
                }
            } else if (i9 == 6) {
                iArr[i8] = 7;
            } else {
                if (i9 == 7) {
                    if (m8502B(false) == -1) {
                        this.f14291m = 17;
                        return 17;
                    }
                    m8509f();
                    throw null;
                }
                if (i9 == 8) {
                    C0933v1.m7860g("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iM8502B5 = m8502B(true);
        if (iM8502B5 == 34) {
            this.f14291m = 9;
            return 9;
        }
        if (iM8502B5 == 39) {
            m8509f();
            throw null;
        }
        if (iM8502B5 != 44 && iM8502B5 != 59) {
            if (iM8502B5 == 91) {
                this.f14291m = 3;
                return 3;
            }
            if (iM8502B5 != 93) {
                if (iM8502B5 == 123) {
                    this.f14291m = 1;
                    return 1;
                }
                int i11 = this.f14287c - 1;
                this.f14287c = i11;
                char[] cArr = this.f14286b;
                char c3 = cArr[i11];
                if (c3 == 't' || c3 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i = 5;
                } else {
                    if (c3 != 'f' && c3 != 'F') {
                        if (c3 == 'n' || c3 == 'N') {
                            str = "null";
                            str2 = "NULL";
                            i = 7;
                        } else {
                            i = 0;
                            i2 = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        i3 = this.f14287c;
                        i4 = this.f14288d;
                        int i12 = 1;
                        i5 = i2;
                        i6 = i5;
                        int i13 = i6;
                        long j = 0;
                        while (true) {
                            if (i3 + i5 != i4) {
                                c2 = cArr[i3 + i5];
                                if (c2 != '+') {
                                    if (c2 != 'E' || c2 == 'e') {
                                        if (i6 != 2 || i6 == 4) {
                                            i6 = 5;
                                            i5++;
                                        }
                                    } else if (c2 == '-') {
                                        if (i6 == 0) {
                                            i6 = 1;
                                            i13 = 1;
                                        } else {
                                            if (i6 != 5) {
                                            }
                                            i6 = 6;
                                        }
                                        i5++;
                                    } else if (c2 != '.') {
                                        if (c2 >= '0' && c2 <= '9') {
                                            if (i6 == 1 || i6 == 0) {
                                                j = -(c2 - '0');
                                                i6 = 2;
                                            } else if (i6 == 2) {
                                                if (j != 0) {
                                                    long j2 = (10 * j) - ((long) (c2 - '0'));
                                                    i12 &= (j > -922337203685477580L || (j == -922337203685477580L && j2 < j)) ? 1 : i2;
                                                    j = j2;
                                                }
                                            } else if (i6 == 3) {
                                                i6 = 4;
                                            } else if (i6 == 5 || i6 == 6) {
                                                i6 = 7;
                                            }
                                            i5++;
                                        } else if (!m8514z(c2)) {
                                            if (i6 != 2 && i12 != 0 && ((j != Long.MIN_VALUE || i13 != 0) && (j != 0 || i13 == 0))) {
                                                if (i13 == 0) {
                                                    j = -j;
                                                }
                                                this.f14292n = j;
                                                this.f14287c += i5;
                                                i7 = 15;
                                                this.f14291m = 15;
                                            } else if (i6 != 2 || i6 == 4 || i6 == 7) {
                                                this.f14293o = i5;
                                                i7 = 16;
                                                this.f14291m = 16;
                                            }
                                        }
                                    } else if (i6 == 2) {
                                        i6 = 3;
                                        i5++;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (m8514z(cArr[this.f14287c])) {
                                        m8509f();
                                        throw null;
                                    }
                                    m8507G("Expected value");
                                    throw null;
                                }
                                if (i6 != 5) {
                                }
                                i6 = 6;
                                i5++;
                            } else if (i5 != cArr.length) {
                                if (!m8511w(i5 + 1)) {
                                    i3 = this.f14287c;
                                    i4 = this.f14288d;
                                    c2 = cArr[i3 + i5];
                                    if (c2 != '+') {
                                        if (c2 != 'E') {
                                            if (i6 != 2) {
                                            }
                                            i6 = 5;
                                            i5++;
                                        } else {
                                            if (i6 != 2) {
                                            }
                                            i6 = 5;
                                            i5++;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (m8514z(cArr[this.f14287c])) {
                                            m8507G("Expected value");
                                            throw null;
                                        }
                                        m8509f();
                                        throw null;
                                    }
                                    if (i6 != 5) {
                                    }
                                    i6 = 6;
                                    i5++;
                                }
                                if (i6 != 2) {
                                    if (i6 != 2) {
                                    }
                                    this.f14293o = i5;
                                    i7 = 16;
                                    this.f14291m = 16;
                                } else {
                                    if (i6 != 2) {
                                    }
                                    this.f14293o = i5;
                                    i7 = 16;
                                    this.f14291m = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (m8514z(cArr[this.f14287c])) {
                                    m8507G("Expected value");
                                    throw null;
                                }
                                m8509f();
                                throw null;
                            }
                            i7 = i2;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (m8514z(cArr[this.f14287c])) {
                                m8507G("Expected value");
                                throw null;
                            }
                            m8509f();
                            throw null;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i = 6;
                }
                int length = str.length();
                int i14 = 0;
                while (true) {
                    int i15 = this.f14287c;
                    i2 = i10;
                    int i16 = this.f14288d;
                    if (i14 >= length) {
                        if ((i15 + length >= i16 && !m8511w(length + 1)) || !m8514z(cArr[this.f14287c + length])) {
                            this.f14287c += length;
                            this.f14291m = i;
                            break;
                        }
                        break;
                    }
                    if ((i15 + i14 < i16 || m8511w(i14 + 1)) && ((c = cArr[this.f14287c + i14]) == str.charAt(i14) || c == str2.charAt(i14))) {
                        i14++;
                        i10 = i2;
                    }
                    i = i2;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                i3 = this.f14287c;
                i4 = this.f14288d;
                int i17 = 1;
                i5 = i2;
                i6 = i5;
                int i18 = i6;
                long j3 = 0;
                while (true) {
                    if (i3 + i5 != i4) {
                        c2 = cArr[i3 + i5];
                        if (c2 != '+') {
                            if (c2 != 'E') {
                                if (i6 != 2) {
                                }
                                i6 = 5;
                                i5++;
                            } else {
                                if (i6 != 2) {
                                }
                                i6 = 5;
                                i5++;
                            }
                            if (i7 != 0) {
                                return i7;
                            }
                            if (m8514z(cArr[this.f14287c])) {
                                m8507G("Expected value");
                                throw null;
                            }
                            m8509f();
                            throw null;
                        }
                        if (i6 != 5) {
                        }
                        i6 = 6;
                        i5++;
                    } else if (i5 != cArr.length) {
                        if (!m8511w(i5 + 1)) {
                            i3 = this.f14287c;
                            i4 = this.f14288d;
                            c2 = cArr[i3 + i5];
                            if (c2 != '+') {
                                if (c2 != 'E') {
                                    if (i6 != 2) {
                                    }
                                    i6 = 5;
                                    i5++;
                                } else {
                                    if (i6 != 2) {
                                    }
                                    i6 = 5;
                                    i5++;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (m8514z(cArr[this.f14287c])) {
                                    m8507G("Expected value");
                                    throw null;
                                }
                                m8509f();
                                throw null;
                            }
                            if (i6 != 5) {
                            }
                            i6 = 6;
                            i5++;
                        }
                        if (i6 != 2) {
                            if (i6 != 2) {
                            }
                            this.f14293o = i5;
                            i7 = 16;
                            this.f14291m = 16;
                        } else {
                            if (i6 != 2) {
                            }
                            this.f14293o = i5;
                            i7 = 16;
                            this.f14291m = 16;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        if (m8514z(cArr[this.f14287c])) {
                            m8507G("Expected value");
                            throw null;
                        }
                        m8509f();
                        throw null;
                    }
                    i7 = i2;
                    if (i7 != 0) {
                        return i7;
                    }
                    if (m8514z(cArr[this.f14287c])) {
                        m8507G("Expected value");
                        throw null;
                    }
                    m8509f();
                    throw null;
                }
            }
            if (i9 == 1) {
                this.f14291m = 4;
                return 4;
            }
        }
        if (i9 == 1 || i9 == 2) {
            m8509f();
            throw null;
        }
        m8507G("Unexpected value");
        throw null;
    }

    public final String toString() {
        return x91.class.getSimpleName().concat(m8501A());
    }

    /* JADX INFO: renamed from: w */
    public final boolean m8511w(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.f14290f;
        int i5 = this.f14287c;
        this.f14290f = i4 - i5;
        int i6 = this.f14288d;
        char[] cArr = this.f14286b;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f14288d = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f14288d = 0;
        }
        this.f14287c = 0;
        do {
            int i8 = this.f14288d;
            int i9 = this.f14285a.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.f14288d + i9;
            this.f14288d = i2;
            if (this.f14289e == 0 && (i3 = this.f14290f) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f14287c++;
                this.f14290f = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final String m8512x() {
        StringBuilder sb = new StringBuilder("$");
        for (int i = 0; i < this.f14296r; i++) {
            int i2 = this.f14295q[i];
            switch (i2) {
                case 1:
                case 2:
                    int i3 = this.f14298t[i];
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.f14297s[i];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    C0933v1.m7857d(hl0.m3740e(i2, "Unknown scope value: "));
                    return null;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m8513y() throws IOException {
        int iM8510g = this.f14291m;
        if (iM8510g == 0) {
            iM8510g = m8510g();
        }
        return (iM8510g == 2 || iM8510g == 4 || iM8510g == 17) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m8514z(char c) throws C0323es {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m8509f();
        throw null;
    }
}
