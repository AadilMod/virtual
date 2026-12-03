package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class il2 extends hl2 {
    /* JADX INFO: renamed from: B */
    public static boolean m4148B(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    /* JADX INFO: renamed from: C */
    public static boolean m4149C(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m4150D(int i, int i2, int i3, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* JADX INFO: renamed from: E */
    public static String m4151E(String str, boolean z, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int i = 0;
        int iM255J = al2.m255J(str, str2, 0, z);
        if (iM255J < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iM255J);
            sb.append(str3);
            i = iM255J + length;
            if (iM255J >= str.length()) {
                break;
            }
            iM255J = al2.m255J(str, str2, iM255J + i2, z);
        } while (iM255J > 0);
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    /* JADX INFO: renamed from: F */
    public static boolean m4152F(int i, String str, String str2, boolean z) {
        str.getClass();
        return !z ? str.startsWith(str2, i) : m4150D(i, 0, str2.length(), str, str2, z);
    }

    /* JADX INFO: renamed from: G */
    public static boolean m4153G(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : m4150D(0, 0, str2.length(), str, str2, z);
    }
}
