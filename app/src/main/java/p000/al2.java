package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class al2 extends il2 {
    /* JADX INFO: renamed from: H */
    public static boolean m253H(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (m258M(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (m256K(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m254I(CharSequence charSequence, char c) {
        charSequence.getClass();
        return m257L(charSequence, c, 0, 2) >= 0;
    }

    /* JADX INFO: renamed from: J */
    public static final int m255J(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? m256K(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    /* JADX INFO: renamed from: K */
    public static final int m256K(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        r61 r61Var;
        if (z2) {
            charSequence.getClass();
            int length = charSequence.length() - 1;
            if (i > length) {
                i = length;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            r61Var = new r61(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length2 = charSequence.length();
            if (i2 > length2) {
                i2 = length2;
            }
            r61Var = new t61(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = r61Var.f11382c;
        int i4 = r61Var.f11381b;
        int i5 = r61Var.f11380a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (m266U(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        return i5;
                    }
                    if (i5 != i4) {
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (il2.m4150D(0, i6, str.length(), str, (String) charSequence, z6)) {
                    return i6;
                }
                if (i6 != i4) {
                    i6 += i3;
                    z = z6;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: L */
    public static int m257L(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? m259N(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ int m258M(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m255J(charSequence, str, i, z);
    }

    /* JADX INFO: renamed from: N */
    public static final int m259N(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC0380gb.m3320d0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (lt2.m5178w(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static boolean m260O(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!lt2.m5145A(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public static int m261P(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = str.length() - 1;
        }
        return str.lastIndexOf(c, i);
    }

    /* JADX INFO: renamed from: Q */
    public static int m262Q(String str, int i, String str2) {
        int length = (i & 2) != 0 ? str.length() - 1 : 0;
        str2.getClass();
        return str.lastIndexOf(str2, length);
    }

    /* JADX INFO: renamed from: R */
    public static List m263R(String str) {
        str.getClass();
        fd1 fd1Var = new fd1(str);
        if (!fd1Var.hasNext()) {
            return hf0.f4949a;
        }
        Object next = fd1Var.next();
        if (!fd1Var.hasNext()) {
            return AbstractC0694on.m6243i(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (fd1Var.hasNext()) {
            arrayList.add(fd1Var.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: S */
    public static String m264S(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            pt1.m6581o(li2.m5066g("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: T */
    public static String m265T(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            pt1.m6581o(li2.m5066g("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: U */
    public static final boolean m266U(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!lt2.m5178w(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: V */
    public static String m267V(String str, String str2) {
        str.getClass();
        return il2.m4153G(str, str2, false) ? str.substring(str2.length()) : str;
    }

    /* JADX INFO: renamed from: W */
    public static final List m268W(CharSequence charSequence, String str) {
        int iM255J = m255J(charSequence, str, 0, false);
        if (iM255J == -1) {
            return AbstractC0694on.m6243i(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM255J).toString());
            length = str.length() + iM255J;
            iM255J = m255J(charSequence, str, length, false);
        } while (iM255J != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: X */
    public static List m269X(CharSequence charSequence, char[] cArr) {
        charSequence.getClass();
        int i = 1;
        if (cArr.length == 1) {
            return m268W(charSequence, String.valueOf(cArr[0]));
        }
        ue2 ue2Var = new ue2(new f70(charSequence, new yb2(cArr, i)));
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(ue2Var, 10));
        Iterator it = ue2Var.iterator();
        while (true) {
            e70 e70Var = (e70) it;
            if (!e70Var.hasNext()) {
                return arrayList;
            }
            t61 t61Var = (t61) e70Var.next();
            t61Var.getClass();
            arrayList.add(charSequence.subSequence(t61Var.f11380a, t61Var.f11381b + 1).toString());
        }
    }

    /* JADX INFO: renamed from: Y */
    public static List m270Y(String str, String[] strArr) {
        str.getClass();
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() > 0) {
                return m268W(str, str2);
            }
        }
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        ue2 ue2Var = new ue2(new f70(str, new yb2(listAsList, 2)));
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(ue2Var, 10));
        Iterator it = ue2Var.iterator();
        while (true) {
            e70 e70Var = (e70) it;
            if (!e70Var.hasNext()) {
                return arrayList;
            }
            t61 t61Var = (t61) e70Var.next();
            t61Var.getClass();
            arrayList.add(str.subSequence(t61Var.f11380a, t61Var.f11381b + 1).toString());
        }
    }

    /* JADX INFO: renamed from: Z */
    public static String m271Z(String str, String str2, String str3) {
        int iM258M = m258M(str, str2, 0, false, 6);
        return iM258M == -1 ? str3 : str.substring(str2.length() + iM258M, str.length());
    }

    /* JADX INFO: renamed from: a0 */
    public static String m272a0(String str, char c) {
        int iM257L = m257L(str, c, 0, 6);
        return iM257L == -1 ? str : str.substring(0, iM257L);
    }

    /* JADX INFO: renamed from: b0 */
    public static String m273b0(int i, String str) {
        str.getClass();
        if (i < 0) {
            C0933v1.m7864k(li2.m5066g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    /* JADX INFO: renamed from: c0 */
    public static String m274c0(int i, String str) {
        str.getClass();
        if (i < 0) {
            C0933v1.m7864k(li2.m5066g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }

    /* JADX INFO: renamed from: d0 */
    public static CharSequence m275d0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zM5145A = lt2.m5145A(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zM5145A) {
                    break;
                }
                length--;
            } else if (zM5145A) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    /* JADX INFO: renamed from: e0 */
    public static String m276e0(String str, char... cArr) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zM3306P = AbstractC0380gb.m3306P(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zM3306P) {
                    break;
                }
                length--;
            } else if (zM3306P) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }
}
