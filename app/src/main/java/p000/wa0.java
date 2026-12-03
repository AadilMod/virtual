package p000;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public final class wa0 {

    /* JADX INFO: renamed from: a */
    public final String f13788a;

    /* JADX INFO: renamed from: b */
    public final int f13789b;

    /* JADX INFO: renamed from: c */
    public int f13790c;

    /* JADX INFO: renamed from: d */
    public int f13791d;

    /* JADX INFO: renamed from: e */
    public int f13792e;

    /* JADX INFO: renamed from: f */
    public int f13793f;

    /* JADX INFO: renamed from: g */
    public char[] f13794g;

    public wa0(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f13788a = name;
        this.f13789b = name.length();
    }

    /* JADX INFO: renamed from: a */
    public final int m8216a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        int i5 = this.f13789b;
        String str = this.f13788a;
        if (i4 >= i5) {
            qm0.m6794d(str, "Malformed DN: ");
            return 0;
        }
        char[] cArr = this.f13794g;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                qm0.m6794d(str, "Malformed DN: ");
                return 0;
            }
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                qm0.m6794d(str, "Malformed DN: ");
                return 0;
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    /* JADX INFO: renamed from: b */
    public final char m8217b() {
        int i;
        int i2;
        int i3 = this.f13790c + 1;
        this.f13790c = i3;
        int i4 = this.f13789b;
        if (i3 == i4) {
            p41.m6412l(this.f13788a, "Unexpected end of DN: ");
            return (char) 0;
        }
        char c = this.f13794g[i3];
        if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
            switch (c) {
                default:
                    switch (c) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int iM8216a = m8216a(i3);
                            this.f13790c++;
                            if (iM8216a < 128) {
                                return (char) iM8216a;
                            }
                            if (iM8216a < 192 || iM8216a > 247) {
                                return '?';
                            }
                            if (iM8216a <= 223) {
                                i = iM8216a & 31;
                                i2 = 1;
                            } else if (iM8216a <= 239) {
                                i = iM8216a & 15;
                                i2 = 2;
                            } else {
                                i = iM8216a & 7;
                                i2 = 3;
                            }
                            for (int i5 = 0; i5 < i2; i5++) {
                                int i6 = this.f13790c;
                                int i7 = i6 + 1;
                                this.f13790c = i7;
                                if (i7 == i4 || this.f13794g[i7] != '\\') {
                                    return '?';
                                }
                                int i8 = i6 + 2;
                                this.f13790c = i8;
                                int iM8216a2 = m8216a(i8);
                                this.f13790c++;
                                if ((iM8216a2 & 192) != 128) {
                                    return '?';
                                }
                                i = (i << 6) + (iM8216a2 & 63);
                            }
                            return (char) i;
                    }
                case '*':
                case '+':
                case ',':
                    return c;
            }
        }
        return c;
    }

    /* JADX INFO: renamed from: c */
    public final String m8218c() {
        int i;
        int i2;
        int i3;
        char c;
        int i4;
        char c2;
        char c3;
        while (true) {
            i = this.f13790c;
            i2 = this.f13789b;
            if (i >= i2 || this.f13794g[i] != ' ') {
                break;
            }
            this.f13790c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.f13791d = i;
        this.f13790c = i + 1;
        while (true) {
            i3 = this.f13790c;
            if (i3 >= i2 || (c3 = this.f13794g[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.f13790c = i3 + 1;
        }
        String str = this.f13788a;
        if (i3 >= i2) {
            qm0.m6794d(str, "Unexpected end of DN: ");
            return null;
        }
        this.f13792e = i3;
        if (this.f13794g[i3] == ' ') {
            while (true) {
                i4 = this.f13790c;
                if (i4 >= i2 || (c2 = this.f13794g[i4]) == '=' || c2 != ' ') {
                    break;
                }
                this.f13790c = i4 + 1;
            }
            if (this.f13794g[i4] != '=' || i4 == i2) {
                qm0.m6794d(str, "Unexpected end of DN: ");
                return null;
            }
        }
        this.f13790c++;
        while (true) {
            int i5 = this.f13790c;
            if (i5 >= i2 || this.f13794g[i5] != ' ') {
                break;
            }
            this.f13790c = i5 + 1;
        }
        int i6 = this.f13792e;
        int i7 = this.f13791d;
        if (i6 - i7 > 4) {
            char[] cArr = this.f13794g;
            if (cArr[i7 + 3] == '.' && (((c = cArr[i7]) == 'O' || c == 'o') && ((cArr[i7 + 1] == 'I' || cArr[i7 + 1] == 'i') && (cArr[i7 + 2] == 'D' || cArr[i7 + 2] == 'd')))) {
                this.f13791d = i7 + 4;
            }
        }
        char[] cArr2 = this.f13794g;
        int i8 = this.f13791d;
        return new String(cArr2, i8, i6 - i8);
    }
}
