package p000;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kw1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f6982a;

    /* JADX INFO: renamed from: b */
    public final transient n32 f6983b;

    public kw1(String str, n32 n32Var) {
        if (str == null) {
            C0933v1.m7865l("pattern is null");
            throw null;
        }
        this.f6982a = str;
        this.f6983b = n32Var;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0220  */
    /* JADX WARN: Code duplicated, block: B:158:0x028b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0297  */
    /* JADX WARN: Code duplicated, block: B:193:0x033f  */
    /* JADX WARN: Code duplicated, block: B:195:0x034b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0356 A[PHI: r8
      0x0356: PHI (r8v8 int) = (r8v7 int), (r8v10 int) binds: [B:194:0x0349, B:192:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x0361  */
    /* JADX WARN: Code duplicated, block: B:199:0x036c  */
    /* JADX WARN: Code duplicated, block: B:284:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:287:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:288:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:297:0x0524  */
    /* JADX WARN: Code duplicated, block: B:299:0x0528  */
    /* JADX WARN: Code duplicated, block: B:301:0x052c  */
    /* JADX WARN: Code duplicated, block: B:303:0x0535  */
    /* JADX WARN: Code duplicated, block: B:304:0x0538  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static kw1 m4892a(String str) {
        int i;
        e62 e62Var;
        int i2;
        int i3;
        int iM7702o;
        int i4;
        int i5;
        char c;
        int iM2029q;
        int iM2029q2;
        e62 e62VarM2046o;
        C0955vn c0955vn;
        int i6;
        C0955vn c0955vn2;
        int i7;
        int i8;
        int iM2031s;
        int i9;
        int i10;
        int i11;
        int iM7702o2;
        cw1 cw1Var = new cw1(str, 212);
        aw1 aw1Var = (aw1) cw1Var.f2741e;
        int i12 = cw1Var.f2738b;
        int i13 = i12 & 2;
        String str2 = (String) cw1Var.f2740d;
        int i14 = 1;
        if (i13 != 0) {
            e62Var = new e62(3);
            e62Var.f3348b = i12;
            int length = str2.length();
            int[] iArr = new int[str2.codePointCount(0, length)];
            int iCharCount = 0;
            int i15 = 0;
            while (iCharCount < length) {
                int iCodePointAt = str2.codePointAt(iCharCount);
                iArr[i15] = iCodePointAt;
                iCharCount += Character.charCount(iCodePointAt);
                i15++;
            }
            e62Var.f3350d = iArr;
            i = 1;
        } else {
            ug1 ug1Var = new ug1(11, str2);
            int i16 = -1;
            int i17 = -1;
            short s = -1;
            while (true) {
                boolean zM7699k = ug1Var.m7699k();
                HashMap map = cw1Var.f2737a;
                if (zM7699k) {
                    int iM7701n = ug1Var.m7701n();
                    int i18 = 16;
                    if (iM7701n == 36) {
                        i2 = i14;
                        if ((cw1Var.f2738b & 16) != 0) {
                            cw1Var.m2047p(10).f3348b |= 256;
                        } else {
                            cw1Var.m2047p(8);
                        }
                        ug1Var.m7705r(i2);
                    } else if (iM7701n != 46) {
                        if (iM7701n == 63) {
                            i2 = i14;
                            i3 = ug1Var.f12785b;
                            iM7702o = ug1Var.m7702o();
                            if (iM7702o != 42) {
                                i18 = 14;
                            } else if (iM7702o != 43) {
                                if (iM7702o != 63) {
                                    i4 = 0;
                                }
                                cw1Var.m2032A(i4, i16, s, i3, ug1Var, i17);
                                s = s;
                            } else {
                                i18 = 15;
                            }
                            i4 = i18;
                            cw1Var.m2032A(i4, i16, s, i3, ug1Var, i17);
                            s = s;
                        } else if (iM7701n != 94) {
                            char c2 = 2;
                            if (iM7701n == 91) {
                                i2 = i14;
                                char c3 = '\b';
                                int i19 = ug1Var.f12785b;
                                ug1Var.m7705r(i2);
                                e62 e62VarM2046o2 = cw1Var.m2046o(4);
                                e62VarM2046o2.f3348b = cw1Var.f2738b;
                                C0955vn c0955vn3 = new C0955vn(0);
                                if (ug1Var.m7699k() && ug1Var.m7697i('^')) {
                                    ug1Var.m7705r(i2);
                                    if ((4 & cw1Var.f2738b) == 0) {
                                        c0955vn3.m8012d(10, 10);
                                    }
                                    i5 = -1;
                                } else {
                                    i5 = i2;
                                }
                                int i20 = i2;
                                while (true) {
                                    char c4 = c2;
                                    if (ug1Var.m7699k()) {
                                        c = c3;
                                        if (ug1Var.m7701n() == 93 && i20 == 0) {
                                            ug1Var.m7705r(i2);
                                            c0955vn3.m8014f();
                                            if (i5 < 0) {
                                                int i21 = 0;
                                                int i22 = 0;
                                                for (int i23 = 0; i23 < c0955vn3.f13456b; i23 += 2) {
                                                    int[] iArr2 = c0955vn3.f13457c;
                                                    int i24 = iArr2[i23];
                                                    int i25 = iArr2[i23 + 1];
                                                    int i26 = i24 - i2;
                                                    if (i22 <= i26) {
                                                        iArr2[i21] = i22;
                                                        iArr2[i21 + 1] = i26;
                                                        i21 += 2;
                                                    }
                                                    i22 = i25 + 1;
                                                }
                                                c0955vn3.f13456b = i21;
                                                if (i22 <= 1114111) {
                                                    int i27 = i21 + 2;
                                                    int[] iArr3 = c0955vn3.f13457c;
                                                    if (iArr3.length < i27) {
                                                        int i28 = i21 * 2;
                                                        if (i27 < i28) {
                                                            i27 = i28;
                                                        }
                                                        int[] iArr4 = new int[i27];
                                                        System.arraycopy(iArr3, 0, iArr4, 0, i21);
                                                        c0955vn3.f13457c = iArr4;
                                                    }
                                                    int[] iArr5 = c0955vn3.f13457c;
                                                    int i29 = c0955vn3.f13456b;
                                                    int i30 = i29 + 1;
                                                    c0955vn3.f13456b = i30;
                                                    iArr5[i29] = i22;
                                                    c0955vn3.f13456b = i29 + 2;
                                                    iArr5[i30] = 1114111;
                                                }
                                            }
                                            e62VarM2046o2.f3350d = c0955vn3.m8017j();
                                            cw1Var.m2052x(e62VarM2046o2);
                                        }
                                    } else {
                                        c = c3;
                                    }
                                    if (ug1Var.m7699k() && ug1Var.m7697i('-') && (cw1Var.f2738b & 64) == 0 && i20 == 0) {
                                        String strM7704q = ug1Var.m7704q();
                                        if (strM7704q.equals("-") || !strM7704q.startsWith("-]")) {
                                            ug1Var.f12785b = i19;
                                            throw new C0961vt("invalid character class range", ug1Var.m7704q());
                                        }
                                    }
                                    int i31 = ug1Var.f12785b;
                                    if (ug1Var.m7698j("[:")) {
                                        String strM7704q2 = ug1Var.m7704q();
                                        int iIndexOf = strM7704q2.indexOf(":]");
                                        if (iIndexOf < 0) {
                                            ug1Var.f12785b = i31;
                                            if (cw1Var.m2049u(ug1Var, c0955vn3)) {
                                                continue;
                                            } else {
                                                ug1Var.f12785b = i31;
                                                iM2029q = cw1.m2029q(i19, ug1Var);
                                                if (ug1Var.m7699k()) {
                                                    iM2029q2 = iM2029q;
                                                } else {
                                                    iM2029q2 = iM2029q;
                                                }
                                                if ((cw1Var.f2738b & i2) == 0) {
                                                    c0955vn3.m8012d(iM2029q, iM2029q2);
                                                } else {
                                                    c0955vn3.m8010b(iM2029q, iM2029q2);
                                                }
                                            }
                                        } else {
                                            String strSubstring = strM7704q2.substring(0, iIndexOf + 2);
                                            ug1Var.f12785b = strSubstring.length() + ug1Var.f12785b;
                                            C0992wn c0992wn = (C0992wn) C0992wn.f13976d.get(strSubstring);
                                            if (c0992wn == null) {
                                                throw new C0961vt("invalid character class range", strSubstring);
                                            }
                                            c0955vn3.m8011c(c0992wn, (cw1Var.f2738b & i2) != 0 ? i2 : false);
                                        }
                                    } else if (cw1Var.m2049u(ug1Var, c0955vn3) && !cw1Var.m2048t(ug1Var, c0955vn3)) {
                                        ug1Var.f12785b = i31;
                                        iM2029q = cw1.m2029q(i19, ug1Var);
                                        if (ug1Var.m7699k() || !ug1Var.m7697i('-')) {
                                            iM2029q2 = iM2029q;
                                        } else {
                                            ug1Var.m7705r(i2);
                                            if (ug1Var.m7699k() && ug1Var.m7697i(']')) {
                                                ug1Var.m7705r(-1);
                                                iM2029q2 = iM2029q;
                                            } else {
                                                iM2029q2 = cw1.m2029q(i19, ug1Var);
                                                if (iM2029q2 < iM2029q) {
                                                    throw new C0961vt("invalid character class range", ug1Var.m7695g(i31));
                                                }
                                            }
                                        }
                                        if ((cw1Var.f2738b & i2) == 0) {
                                            c0955vn3.m8012d(iM2029q, iM2029q2);
                                        } else {
                                            c0955vn3.m8010b(iM2029q, iM2029q2);
                                        }
                                    }
                                    c3 = c;
                                    c2 = c4;
                                    i20 = 0;
                                }
                            } else if (iM7701n == 92) {
                                i2 = i14;
                                int i32 = ug1Var.f12785b;
                                ug1Var.m7705r(i2);
                                if ((cw1Var.f2738b & 64) == 0 || !ug1Var.m7699k()) {
                                    e62VarM2046o = cw1Var.m2046o(4);
                                    e62VarM2046o.f3348b = cw1Var.f2738b;
                                    if (!ug1Var.m7698j("\\p") || ug1Var.m7698j("\\P")) {
                                        i6 = 0;
                                        c0955vn = new C0955vn(0);
                                        if (cw1Var.m2049u(ug1Var, c0955vn)) {
                                            e62VarM2046o.f3350d = c0955vn.m8017j();
                                            cw1Var.m2052x(e62VarM2046o);
                                        }
                                    } else {
                                        i6 = 0;
                                    }
                                    c0955vn2 = new C0955vn(i6);
                                    if (cw1Var.m2048t(ug1Var, c0955vn2)) {
                                        e62VarM2046o.f3350d = c0955vn2.m8017j();
                                        cw1Var.m2052x(e62VarM2046o);
                                    } else {
                                        ug1Var.f12785b = i32;
                                        cw1Var.m2033B(e62VarM2046o);
                                        cw1Var.m2044l(cw1.m2030r(ug1Var));
                                    }
                                } else {
                                    int iM7702o3 = ug1Var.m7702o();
                                    if (iM7702o3 == 81) {
                                        String strM7704q3 = ug1Var.m7704q();
                                        int iIndexOf2 = strM7704q3.indexOf("\\E");
                                        if (iIndexOf2 >= 0) {
                                            strM7704q3 = strM7704q3.substring(0, iIndexOf2);
                                        }
                                        ug1Var.f12785b = strM7704q3.length() + ug1Var.f12785b + 2;
                                        for (int i33 = 0; i33 < strM7704q3.length(); i33++) {
                                            cw1Var.m2044l(strM7704q3.charAt(i33));
                                        }
                                    } else if (iM7702o3 == 98) {
                                        cw1Var.m2047p(11);
                                    } else if (iM7702o3 != 122) {
                                        switch (iM7702o3) {
                                            case 65:
                                                cw1Var.m2047p(9);
                                                break;
                                            case 66:
                                                cw1Var.m2047p(12);
                                                break;
                                            case 67:
                                                throw new C0961vt("invalid escape sequence", "\\C");
                                            default:
                                                ug1Var.f12785b = i32;
                                                e62VarM2046o = cw1Var.m2046o(4);
                                                e62VarM2046o.f3348b = cw1Var.f2738b;
                                                if (ug1Var.m7698j("\\p")) {
                                                    i6 = 0;
                                                    c0955vn = new C0955vn(0);
                                                    if (cw1Var.m2049u(ug1Var, c0955vn)) {
                                                        e62VarM2046o.f3350d = c0955vn.m8017j();
                                                        cw1Var.m2052x(e62VarM2046o);
                                                    } else {
                                                        c0955vn2 = new C0955vn(i6);
                                                        if (cw1Var.m2048t(ug1Var, c0955vn2)) {
                                                            e62VarM2046o.f3350d = c0955vn2.m8017j();
                                                            cw1Var.m2052x(e62VarM2046o);
                                                        } else {
                                                            ug1Var.f12785b = i32;
                                                            cw1Var.m2033B(e62VarM2046o);
                                                            cw1Var.m2044l(cw1.m2030r(ug1Var));
                                                        }
                                                    }
                                                } else {
                                                    i6 = 0;
                                                    c0955vn = new C0955vn(0);
                                                    if (cw1Var.m2049u(ug1Var, c0955vn)) {
                                                        e62VarM2046o.f3350d = c0955vn.m8017j();
                                                        cw1Var.m2052x(e62VarM2046o);
                                                    } else {
                                                        c0955vn2 = new C0955vn(i6);
                                                        if (cw1Var.m2048t(ug1Var, c0955vn2)) {
                                                            e62VarM2046o.f3350d = c0955vn2.m8017j();
                                                            cw1Var.m2052x(e62VarM2046o);
                                                        } else {
                                                            ug1Var.f12785b = i32;
                                                            cw1Var.m2033B(e62VarM2046o);
                                                            cw1Var.m2044l(cw1.m2030r(ug1Var));
                                                        }
                                                    }
                                                }
                                                break;
                                        }
                                    } else {
                                        cw1Var.m2047p(10);
                                    }
                                }
                            } else if (iM7701n != 123) {
                                if (iM7701n != 124) {
                                    switch (iM7701n) {
                                        case 40:
                                            if ((cw1Var.f2738b & 64) == 0 || !ug1Var.m7698j("(?")) {
                                                int i34 = i14;
                                                e62 e62VarM2047p = cw1Var.m2047p(20);
                                                int i35 = cw1Var.f2739c + 1;
                                                cw1Var.f2739c = i35;
                                                e62VarM2047p.f3353g = i35;
                                                i9 = i34;
                                                ug1Var.m7705r(i9);
                                            } else {
                                                int i36 = ug1Var.f12785b;
                                                String strM7704q4 = ug1Var.m7704q();
                                                if (strM7704q4.startsWith("(?P<")) {
                                                    int iIndexOf3 = strM7704q4.indexOf(62);
                                                    if (iIndexOf3 < 0) {
                                                        throw new C0961vt("invalid named capture", strM7704q4);
                                                    }
                                                    String strSubstring2 = strM7704q4.substring(4, iIndexOf3);
                                                    ug1Var.f12785b = strSubstring2.length() + ug1Var.f12785b;
                                                    ug1Var.m7705r(5);
                                                    if (!strSubstring2.isEmpty()) {
                                                        int i37 = 0;
                                                        while (i37 < strSubstring2.length()) {
                                                            char cCharAt = strSubstring2.charAt(i37);
                                                            int i38 = i14;
                                                            if (cCharAt == '_' || xk1.m8597o(cCharAt)) {
                                                                i37++;
                                                                i14 = i38;
                                                            }
                                                        }
                                                        i10 = i14;
                                                        e62 e62VarM2047p2 = cw1Var.m2047p(20);
                                                        int i39 = cw1Var.f2739c + 1;
                                                        cw1Var.f2739c = i39;
                                                        e62VarM2047p2.f3353g = i39;
                                                        if (map.put(strSubstring2, Integer.valueOf(i39)) != null) {
                                                            throw new C0961vt("duplicate capture group name", strSubstring2);
                                                        }
                                                        e62VarM2047p2.f3354h = strSubstring2;
                                                    }
                                                    throw new C0961vt("invalid named capture", strM7704q4.substring(0, iIndexOf3));
                                                }
                                                i10 = i14;
                                                ug1Var.m7705r(2);
                                                int i40 = cw1Var.f2738b;
                                                while (true) {
                                                    i11 = 0;
                                                    while (true) {
                                                        if (ug1Var.m7699k()) {
                                                            iM7702o2 = ug1Var.m7702o();
                                                            if (iM7702o2 != 41) {
                                                                if (iM7702o2 != 45) {
                                                                    if (iM7702o2 != 58) {
                                                                        if (iM7702o2 == 85) {
                                                                            i40 |= 32;
                                                                        } else if (iM7702o2 == 105) {
                                                                            i40 |= 1;
                                                                        } else if (iM7702o2 == 109) {
                                                                            i40 &= -17;
                                                                        } else if (iM7702o2 == 115) {
                                                                            i40 |= 8;
                                                                        }
                                                                        i11 = i10;
                                                                    }
                                                                } else if (i14 >= 0) {
                                                                    i40 = ~i40;
                                                                    i14 = -1;
                                                                }
                                                            }
                                                        }
                                                        throw new C0961vt("invalid or unsupported Perl syntax", ug1Var.m7695g(i36));
                                                    }
                                                }
                                                if (i14 < 0) {
                                                    if (i11 == 0) {
                                                        throw new C0961vt("invalid or unsupported Perl syntax", ug1Var.m7695g(i36));
                                                    }
                                                    i40 = ~i40;
                                                }
                                                if (iM7702o2 == 58) {
                                                    cw1Var.m2047p(20);
                                                }
                                                cw1Var.f2738b = i40;
                                                i2 = i10;
                                            }
                                            break;
                                        case 41:
                                            cw1Var.m2037d();
                                            if (cw1Var.m2034D()) {
                                                cw1Var.m2050v();
                                            }
                                            cw1Var.m2035a();
                                            if (aw1Var.size() < 2) {
                                                throw new C0961vt("regexp/syntax: internal error", "stack underflow");
                                            }
                                            e62 e62VarM2050v = cw1Var.m2050v();
                                            e62 e62VarM2050v2 = cw1Var.m2050v();
                                            if (e62VarM2050v2.f3347a != 20) {
                                                throw new C0961vt("missing closing )", str2);
                                            }
                                            cw1Var.f2738b = e62VarM2050v2.f3348b;
                                            if (e62VarM2050v2.f3353g == 0) {
                                                cw1Var.m2052x(e62VarM2050v);
                                            } else {
                                                e62VarM2050v2.f3347a = 13;
                                                e62VarM2050v2.f3349c = new e62[]{e62VarM2050v};
                                                cw1Var.m2052x(e62VarM2050v2);
                                            }
                                            ug1Var.m7705r(i14);
                                            i2 = i14;
                                            break;
                                            break;
                                        case 42:
                                        case 43:
                                            i2 = i14;
                                            i3 = ug1Var.f12785b;
                                            iM7702o = ug1Var.m7702o();
                                            if (iM7702o != 42) {
                                                i18 = 14;
                                            } else if (iM7702o != 43) {
                                                if (iM7702o != 63) {
                                                    i4 = 0;
                                                }
                                                cw1Var.m2032A(i4, i16, s, i3, ug1Var, i17);
                                                s = s;
                                            } else {
                                                i18 = 15;
                                            }
                                            i4 = i18;
                                            cw1Var.m2032A(i4, i16, s, i3, ug1Var, i17);
                                            s = s;
                                            break;
                                        default:
                                            cw1Var.m2044l(ug1Var.m7702o());
                                            i2 = i14;
                                            break;
                                    }
                                } else {
                                    i9 = i14;
                                    cw1Var.m2037d();
                                    if (!cw1Var.m2034D()) {
                                        cw1Var.m2047p(21);
                                    }
                                    ug1Var.m7705r(i9);
                                }
                                i2 = i9;
                            } else {
                                int i41 = i14;
                                i3 = ug1Var.f12785b;
                                if (ug1Var.m7699k() && ug1Var.m7697i('{')) {
                                    ug1Var.m7705r(i41);
                                    int iM2031s2 = cw1.m2031s(ug1Var);
                                    if (iM2031s2 != -1 && ug1Var.m7699k()) {
                                        if (ug1Var.m7697i(',')) {
                                            ug1Var.m7705r(1);
                                            if (!ug1Var.m7699k()) {
                                                i8 = -1;
                                                i2 = 1;
                                                i7 = -1;
                                            } else if (ug1Var.m7697i('}')) {
                                                iM2031s = -1;
                                            } else {
                                                iM2031s = cw1.m2031s(ug1Var);
                                                i7 = -1;
                                                if (iM2031s == -1) {
                                                    i8 = -1;
                                                    i2 = 1;
                                                } else if (ug1Var.m7699k() || !ug1Var.m7697i('}')) {
                                                    i2 = 1;
                                                } else {
                                                    i2 = 1;
                                                    ug1Var.m7705r(1);
                                                    if (iM2031s2 < 0 || iM2031s2 > 1000 || iM2031s == -2 || iM2031s > 1000 || (iM2031s >= 0 && iM2031s2 > iM2031s)) {
                                                        throw new C0961vt("invalid repeat count", ug1Var.m7695g(i3));
                                                    }
                                                    i8 = (iM2031s & 65535) | (iM2031s2 << 16);
                                                }
                                            }
                                        } else {
                                            iM2031s = iM2031s2;
                                        }
                                        i7 = -1;
                                        if (ug1Var.m7699k()) {
                                        }
                                        i2 = 1;
                                    } else {
                                        i8 = -1;
                                        i2 = 1;
                                        i7 = -1;
                                    }
                                    if (i8 < 0) {
                                        ug1Var.f12785b = i3;
                                        cw1Var.m2044l(ug1Var.m7702o());
                                    } else {
                                        i16 = i8 >> 16;
                                        s = (short) (i8 & 65535);
                                        cw1Var.m2032A(17, i16, s, i3, ug1Var, i17);
                                        s = s;
                                    }
                                } else {
                                    i2 = i41;
                                    i7 = -1;
                                }
                                i8 = i7;
                                if (i8 < 0) {
                                    ug1Var.f12785b = i3;
                                    cw1Var.m2044l(ug1Var.m7702o());
                                } else {
                                    i16 = i8 >> 16;
                                    s = (short) (i8 & 65535);
                                    cw1Var.m2032A(17, i16, s, i3, ug1Var, i17);
                                    s = s;
                                }
                            }
                        } else {
                            i2 = i14;
                            if ((cw1Var.f2738b & 16) != 0) {
                                cw1Var.m2047p(9);
                            } else {
                                cw1Var.m2047p(7);
                            }
                            ug1Var.m7705r(i2);
                        }
                        i17 = i3;
                        i14 = i2;
                    } else {
                        i2 = i14;
                        if ((cw1Var.f2738b & 8) != 0) {
                            cw1Var.m2047p(6);
                        } else {
                            cw1Var.m2047p(5);
                        }
                        ug1Var.m7705r(i2);
                    }
                    s = s;
                    i17 = -1;
                    i14 = i2;
                } else {
                    i = i14;
                    cw1Var.m2037d();
                    if (cw1Var.m2034D()) {
                        cw1Var.m2050v();
                    }
                    cw1Var.m2035a();
                    if (aw1Var.size() != i) {
                        throw new C0961vt("missing closing )", str2);
                    }
                    ((e62) aw1Var.get(0)).f3355i = map;
                    e62Var = (e62) aw1Var.get(0);
                }
            }
        }
        int iM2601b = e62Var.m2601b();
        e62 e62VarM8606x = xk1.m8606x(e62Var);
        ja2 ja2Var = new ja2(i);
        C0361ft c0361ftM4430t = ja2Var.m4430t(e62VarM8606x);
        C0250cs c0250cs = (C0250cs) ja2Var.f6097b;
        c0250cs.m1848j(c0361ftM4430t.f4205b, ja2Var.m4434z(6).f4204a);
        c0250cs.f2550c = c0361ftM4430t.f4204a;
        n32 n32Var = new n32(str, c0250cs, iM2601b, false);
        StringBuilder sb = new StringBuilder();
        int i42 = c0250cs.f2550c;
        d61 d61Var = ((d61[]) c0250cs.f2552e)[i42];
        while (true) {
            int i43 = d61Var.f2867a;
            if (i43 != 7 && i43 != 3) {
                if (8 <= i43 && i43 <= 11 && d61Var.f2870d.length == i) {
                    while (true) {
                        int i44 = d61Var.f2867a;
                        if (8 <= i44 && i44 <= 11) {
                            int[] iArr6 = d61Var.f2870d;
                            if (iArr6.length == i && (d61Var.f2869c & i) == 0) {
                                sb.appendCodePoint(iArr6[0]);
                                int i45 = d61Var.f2868b;
                                d61Var = ((d61[]) c0250cs.f2552e)[i45];
                                while (true) {
                                    int i46 = d61Var.f2867a;
                                    if (i46 == 7 || i46 == 3) {
                                        d61Var = ((d61[]) c0250cs.f2552e)[i45];
                                        i45 = d61Var.f2868b;
                                    }
                                }
                            }
                        }
                    }
                }
                String string = sb.toString();
                n32Var.f8179f = string;
                try {
                    string.getBytes("UTF-8");
                    if (!n32Var.f8179f.isEmpty()) {
                        n32Var.f8180g = n32Var.f8179f.codePointAt(0);
                    }
                    return new kw1(str, n32Var);
                } catch (UnsupportedEncodingException unused) {
                    C0933v1.m7860g("can't happen");
                    return null;
                }
            }
            d61 d61Var2 = ((d61[]) c0250cs.f2552e)[i42];
            d61Var = d61Var2;
            i42 = d61Var2.f2868b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4893b(String str) {
        n32 n32Var = this.f6983b;
        int[] iArr = new int[(n32Var.f8177d * 2) + 2];
        ja2 ja2Var = new ja2(23, false);
        ja2Var.f6097b = str;
        return n32Var.m5540a(ja2Var, 0, str.length(), 2, iArr, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kw1.class == obj.getClass() && this.f6982a.equals(((kw1) obj).f6982a);
    }

    public final int hashCode() {
        return this.f6982a.hashCode() * 31;
    }

    public final String toString() {
        return this.f6982a;
    }
}
