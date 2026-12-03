package p000;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: mg */
/* JADX INFO: loaded from: classes.dex */
public class C0605mg {

    /* JADX INFO: renamed from: d */
    public static final C0531kg f7763d = new C0531kg("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* JADX INFO: renamed from: e */
    public static final C0494jg f7764e;

    /* JADX INFO: renamed from: a */
    public final C0458ig f7765a;

    /* JADX INFO: renamed from: b */
    public final Character f7766b;

    /* JADX INFO: renamed from: c */
    public volatile C0605mg f7767c;

    static {
        new C0531kg("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new C0605mg("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new C0605mg("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f7764e = new C0494jg(new C0458ig("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public C0605mg(C0458ig c0458ig, Character ch) {
        boolean z;
        c0458ig.getClass();
        this.f7765a = c0458ig;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = c0458ig.f5518g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        wx0.m8382f(ch, "Padding character %s was already in alphabet", z);
        this.f7766b = ch;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5333a(String str) {
        try {
            CharSequence charSequenceM5336g = m5336g(str);
            int length = (int) (((((long) this.f7765a.f5515d) * ((long) charSequenceM5336g.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iMo4472b = mo4472b(bArr, charSequenceM5336g);
            if (iMo4472b == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iMo4472b];
            System.arraycopy(bArr, 0, bArr2, 0, iMo4472b);
            return bArr2;
        } catch (C0568lg e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public int mo4472b(byte[] bArr, CharSequence charSequence) throws C0568lg {
        CharSequence charSequenceM5336g = m5336g(charSequence);
        int length = charSequenceM5336g.length();
        C0458ig c0458ig = this.f7765a;
        boolean[] zArr = c0458ig.f5519h;
        int i = c0458ig.f5515d;
        int i2 = c0458ig.f5516e;
        if (!zArr[length % i2]) {
            throw new C0568lg("Invalid input length " + charSequenceM5336g.length());
        }
        int i3 = 0;
        for (int i4 = 0; i4 < charSequenceM5336g.length(); i4 += i2) {
            long jM4087a = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                jM4087a <<= i;
                if (i4 + i6 < charSequenceM5336g.length()) {
                    jM4087a |= (long) c0458ig.m4087a(charSequenceM5336g.charAt(i5 + i4));
                    i5++;
                }
            }
            int i7 = c0458ig.f5517f;
            int i8 = (i7 * 8) - (i5 * i);
            int i9 = (i7 - 1) * 8;
            while (i9 >= i8) {
                bArr[i3] = (byte) ((jM4087a >>> i9) & 255);
                i9 -= 8;
                i3++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public final String m5334c(byte[] bArr) {
        int length = bArr.length;
        wx0.m8390n(0, length, bArr.length);
        C0458ig c0458ig = this.f7765a;
        int i = c0458ig.f5516e;
        int i2 = c0458ig.f5517f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(wx0.m8398v(length, i2) * i);
        try {
            mo4473e(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            C0933v1.m7857d(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5335d(StringBuilder sb, byte[] bArr, int i, int i2) {
        wx0.m8390n(i, i + i2, bArr.length);
        C0458ig c0458ig = this.f7765a;
        int i3 = c0458ig.f5517f;
        int i4 = c0458ig.f5515d;
        int i5 = 0;
        wx0.m8384h(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(c0458ig.f5513b[((int) (j >>> (i7 - i5))) & c0458ig.f5514c]);
            i5 += i4;
        }
        Character ch = this.f7766b;
        if (ch != null) {
            while (i5 < c0458ig.f5517f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo4473e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        wx0.m8390n(0, i, bArr.length);
        while (i2 < i) {
            C0458ig c0458ig = this.f7765a;
            m5335d(sb, bArr, i2, Math.min(c0458ig.f5517f, i - i2));
            i2 += c0458ig.f5517f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0605mg) {
            C0605mg c0605mg = (C0605mg) obj;
            if (this.f7765a.equals(c0605mg.f7765a) && Objects.equals(this.f7766b, c0605mg.f7766b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C0605mg mo4474f(C0458ig c0458ig, Character ch) {
        return new C0605mg(c0458ig, ch);
    }

    /* JADX INFO: renamed from: g */
    public final CharSequence m5336g(CharSequence charSequence) {
        Character ch = this.f7766b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b1 A[EDGE_INSN: B:47:0x00b1->B:49:0x00b7 BREAK  A[LOOP:0: B:5:0x000b->B:48:0x00b3]] */
    /* JADX INFO: renamed from: h */
    public final C0605mg m5337h() {
        int i;
        boolean z;
        C0605mg c0605mgMo4474f = this.f7767c;
        if (c0605mgMo4474f == null) {
            C0458ig c0458ig = this.f7765a;
            char[] cArr = c0458ig.f5513b;
            for (char c : cArr) {
                if (c >= 'a' && c <= 'z') {
                    int length = cArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i2];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                    wx0.m8393q("Cannot call upperCase() on a mixed-case alphabet", !z);
                    char[] cArr2 = new char[cArr.length];
                    for (int i3 = 0; i3 < cArr.length; i3++) {
                        char c3 = cArr[i3];
                        if (c3 >= 'a' && c3 <= 'z') {
                            c3 = (char) (c3 ^ ' ');
                        }
                        cArr2[i3] = c3;
                    }
                    C0458ig c0458ig2 = new C0458ig(li2.m5071l(new StringBuilder(), c0458ig.f5512a, ".upperCase()"), cArr2);
                    if (!c0458ig.f5520i) {
                        c0458ig = c0458ig2;
                        break;
                    }
                    byte[] bArr = c0458ig2.f5518g;
                    if (!c0458ig2.f5520i) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i = 65; i <= 90; i++) {
                            int i4 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i4];
                            if (b == -1) {
                                bArrCopyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i4;
                                if (!(b2 == -1)) {
                                    C0933v1.m7860g(lt2.m5146B("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                bArrCopyOf[i4] = b;
                            }
                        }
                        c0458ig = new C0458ig(li2.m5071l(new StringBuilder(), c0458ig2.f5512a, ".ignoreCase()"), c0458ig2.f5513b, bArrCopyOf, true);
                        break;
                    }
                    c0458ig = c0458ig2;
                    break;
                }
            }
            c0605mgMo4474f = c0458ig == this.f7765a ? this : mo4474f(c0458ig, this.f7766b);
            this.f7767c = c0605mgMo4474f;
        }
        return c0605mgMo4474f;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f7766b) ^ this.f7765a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C0458ig c0458ig = this.f7765a;
        sb.append(c0458ig);
        if (8 % c0458ig.f5515d != 0) {
            Character ch = this.f7766b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public C0605mg(String str, String str2) {
        this(new C0458ig(str, str2.toCharArray()), (Character) '=');
    }
}
