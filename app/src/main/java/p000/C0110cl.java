package p000;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: cl */
/* JADX INFO: loaded from: classes.dex */
public class C0110cl implements Serializable, Comparable {

    /* JADX INFO: renamed from: d */
    public static final C0110cl f1730d = new C0110cl(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final byte[] f1731a;

    /* JADX INFO: renamed from: b */
    public transient int f1732b;

    /* JADX INFO: renamed from: c */
    public transient String f1733c;

    public C0110cl(byte[] bArr) {
        bArr.getClass();
        this.f1731a = bArr;
    }

    /* JADX INFO: renamed from: D */
    public static C0110cl m1424D(C0110cl c0110cl, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = c0110cl.mo1437q();
        }
        return c0110cl.mo1429C(i, i2);
    }

    /* JADX INFO: renamed from: u */
    public static int m1425u(C0110cl c0110cl, C0110cl c0110cl2) {
        c0110cl.getClass();
        c0110cl2.getClass();
        return c0110cl.mo1439t(c0110cl2.mo1440v(), 0);
    }

    /* JADX INFO: renamed from: y */
    public static int m1426y(C0110cl c0110cl, C0110cl c0110cl2) {
        int iMo1437q = c0110cl.mo1437q();
        c0110cl.getClass();
        c0110cl2.getClass();
        return c0110cl.mo1442x(c0110cl2.mo1440v(), iMo1437q);
    }

    /* JADX INFO: renamed from: A */
    public boolean mo1427A(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.f1731a;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && do0.m2300c(i, i2, i3, bArr2, bArr);
    }

    /* JADX INFO: renamed from: B */
    public String mo1428B(Charset charset) {
        charset.getClass();
        return new String(this.f1731a, charset);
    }

    /* JADX INFO: renamed from: C */
    public C0110cl mo1429C(int i, int i2) {
        if (i < 0) {
            pt1.m6581o("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.f1731a;
        if (i2 > bArr.length) {
            C0933v1.m7855b(bArr.length, 41, "endIndex > length(");
            return null;
        }
        if (i2 - i >= 0) {
            return (i == 0 && i2 == bArr.length) ? this : new C0110cl(AbstractC0380gb.m3312V(bArr, i, i2));
        }
        pt1.m6581o("endIndex < beginIndex");
        return null;
    }

    /* JADX INFO: renamed from: E */
    public C0110cl mo1430E() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f1731a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new C0110cl(bArrCopyOf);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: F */
    public byte[] mo1431F() {
        byte[] bArr = this.f1731a;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: G */
    public final String m1432G() {
        String str = this.f1733c;
        if (str != null) {
            return str;
        }
        byte[] bArrMo1440v = mo1440v();
        bArrMo1440v.getClass();
        String str2 = new String(bArrMo1440v, AbstractC0077bo.f1357a);
        this.f1733c = str2;
        return str2;
    }

    /* JADX INFO: renamed from: H */
    public void mo1433H(C0802rj c0802rj, int i) {
        c0802rj.write(this.f1731a, 0, i);
    }

    /* JADX INFO: renamed from: a */
    public String mo1434a() {
        byte[] bArr = AbstractC0000a.f0a;
        byte[] bArr2 = this.f1731a;
        bArr2.getClass();
        bArr.getClass();
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr2[i];
            int i3 = i + 2;
            byte b2 = bArr2[i + 1];
            i += 3;
            byte b3 = bArr2[i3];
            bArr3[i2] = bArr[(b & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i4 = i2 + 3;
            bArr3[i2 + 2] = bArr[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 += 4;
            bArr3[i4] = bArr[b3 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b4 = bArr2[i];
            bArr3[i2] = bArr[(b4 & 255) >> 2];
            bArr3[i2 + 1] = bArr[(b4 & 3) << 4];
            bArr3[i2 + 2] = 61;
            bArr3[i2 + 3] = 61;
        } else if (length2 == 2) {
            int i5 = i + 1;
            byte b5 = bArr2[i];
            byte b6 = bArr2[i5];
            bArr3[i2] = bArr[(b5 & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i2 + 2] = bArr[(b6 & 15) << 2];
            bArr3[i2 + 3] = 61;
        }
        return new String(bArr3, AbstractC0077bo.f1357a);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0110cl c0110cl) {
        c0110cl.getClass();
        int iMo1437q = mo1437q();
        int iMo1437q2 = c0110cl.mo1437q();
        int iMin = Math.min(iMo1437q, iMo1437q2);
        for (int i = 0; i < iMin; i++) {
            int iMo1441w = mo1441w(i) & 255;
            int iMo1441w2 = c0110cl.mo1441w(i) & 255;
            if (iMo1441w != iMo1441w2) {
                return iMo1441w < iMo1441w2 ? -1 : 1;
            }
        }
        if (iMo1437q == iMo1437q2) {
            return 0;
        }
        return iMo1437q < iMo1437q2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: d */
    public C0110cl mo1436d(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f1731a, 0, mo1437q());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new C0110cl(bArrDigest);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0110cl) {
            C0110cl c0110cl = (C0110cl) obj;
            int iMo1437q = c0110cl.mo1437q();
            byte[] bArr = this.f1731a;
            if (iMo1437q == bArr.length && c0110cl.mo1427A(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f1732b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f1731a);
        this.f1732b = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: q */
    public int mo1437q() {
        return this.f1731a.length;
    }

    /* JADX INFO: renamed from: s */
    public String mo1438s() {
        byte[] bArr = this.f1731a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = iw2.f5850d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: t */
    public int mo1439t(byte[] bArr, int i) {
        bArr.getClass();
        byte[] bArr2 = this.f1731a;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (!do0.m2300c(iMax, 0, bArr.length, bArr2, bArr)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x01b6 A[EDGE_INSN: B:179:0x01b6->B:180:0x01b7 BREAK  A[LOOP:0: B:7:0x000e->B:241:0x000e]] */
    public String toString() {
        byte b;
        int i;
        C0110cl c0110cl = this;
        byte[] bArr = c0110cl.f1731a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i2 < length) {
            byte b2 = bArr[i2];
            if (b2 < 0) {
                if ((b2 >> 5) != -2) {
                    if ((b2 >> 4) != -2) {
                        if ((b2 >> 3) != -2) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i5 = i2 + 3;
                        if (length > i5) {
                            byte b3 = bArr[i2 + 1];
                            if ((b3 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b4 = bArr[i2 + 2];
                            if ((b4 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b5 = bArr[i5];
                            if ((b5 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i6 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << 18);
                            if (i6 <= 1114111) {
                                if (55296 <= i6 && i6 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                if (i6 >= 65536) {
                                    i = i4 + 1;
                                    if (i4 == 64) {
                                        break;
                                    }
                                    if ((i6 != 10 && i6 != 13 && ((i6 >= 0 && i6 < 32) || (127 <= i6 && i6 < 160))) || i6 == 65533) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 += i6 < 65536 ? 1 : 2;
                                    i2 += 4;
                                    i4 = i;
                                } else {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        int i7 = i2 + 2;
                        if (length > i7) {
                            byte b6 = bArr[i2 + 1];
                            if ((b6 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b7 = bArr[i7];
                            if ((b7 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i8 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b2 << 12);
                            if (i8 >= 2048) {
                                if (55296 <= i8 && i8 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                i = i4 + 1;
                                if (i4 == 64) {
                                    break;
                                }
                                if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                    i3 = -1;
                                    break;
                                }
                                i3 += i8 < 65536 ? 1 : 2;
                                i2 += 3;
                                i4 = i;
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    }
                } else {
                    int i9 = i2 + 1;
                    if (length > i9) {
                        byte b8 = bArr[i9];
                        if ((b8 & 192) != 128) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i10 = (b8 ^ 3968) ^ (b2 << 6);
                        if (i10 >= 128) {
                            i = i4 + 1;
                            if (i4 == 64) {
                                break;
                            }
                            if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                i3 = -1;
                                break;
                            }
                            i3 += i10 < 65536 ? 1 : 2;
                            i2 += 2;
                            i4 = i;
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        if (i4 == 64) {
                            break;
                        }
                        i3 = -1;
                        break;
                    }
                }
            } else {
                int i11 = i4 + 1;
                if (i4 == 64) {
                    break;
                }
                if ((b2 == 10 || b2 == 13 || ((b2 < 0 || b2 >= 32) && (127 > b2 || b2 >= 160))) && b2 != 65533) {
                    i3 += b2 < 65536 ? 1 : 2;
                    i2++;
                    while (true) {
                        i4 = i11;
                        if (i2 < length && (b = bArr[i2]) >= 0) {
                            i2++;
                            i11 = i4 + 1;
                            if (i4 == 64) {
                                break loop0;
                            }
                            if ((b == 10 || b == 13 || ((b < 0 || b >= 32) && (127 > b || b >= 160))) && b != 65533) {
                                i3 += b < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i3 = -1;
                break;
            }
        }
        if (i3 != -1) {
            String strM1432G = c0110cl.m1432G();
            String strM4151E = il2.m4151E(il2.m4151E(il2.m4151E(strM1432G.substring(0, i3), false, "\\", "\\\\"), false, "\n", "\\n"), false, "\r", "\\r");
            if (i3 >= strM1432G.length()) {
                return "[text=" + strM4151E + ']';
            }
            return "[size=" + bArr.length + " text=" + strM4151E + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + c0110cl.mo1438s() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            C0933v1.m7855b(bArr.length, 41, "endIndex > length(");
            return null;
        }
        if (64 != bArr.length) {
            c0110cl = new C0110cl(AbstractC0380gb.m3312V(bArr, 0, 64));
        }
        sb.append(c0110cl.mo1438s());
        sb.append("…]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    public byte[] mo1440v() {
        return this.f1731a;
    }

    /* JADX INFO: renamed from: w */
    public byte mo1441w(int i) {
        return this.f1731a[i];
    }

    /* JADX INFO: renamed from: x */
    public int mo1442x(byte[] bArr, int i) {
        bArr.getClass();
        byte[] bArr2 = this.f1731a;
        for (int iMin = Math.min(i, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (do0.m2300c(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public boolean mo1443z(int i, C0110cl c0110cl, int i2) {
        c0110cl.getClass();
        return c0110cl.mo1427A(0, this.f1731a, i, i2);
    }
}
