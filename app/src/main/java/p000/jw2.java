package p000;

import java.security.SecureRandom;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class jw2 {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f6436a = new SecureRandom();

    /* JADX INFO: renamed from: b */
    public static final xv2 f6437b = new xv2();

    /* JADX INFO: renamed from: a */
    public static Object m4604a(Iterator it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static int m4605b(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < iMin; i++) {
            int i2 = bArr[i] & 255;
            int i3 = bArr2[i] & 255;
            if (i2 < i3) {
                return -1;
            }
            if (i2 > i3) {
                return 1;
            }
        }
        return Integer.compare(bArr.length, bArr2.length);
    }

    /* JADX INFO: renamed from: c */
    public static int m4606c(AbstractC0074bl abstractC0074bl, AbstractC0074bl abstractC0074bl2) {
        int iMin = Math.min(abstractC0074bl.size(), abstractC0074bl2.size());
        for (int i = 0; i < iMin; i++) {
            int iMo1090s = abstractC0074bl.mo1090s(i) & 255;
            int iMo1090s2 = abstractC0074bl2.mo1090s(i) & 255;
            if (iMo1090s < iMo1090s2) {
                return -1;
            }
            if (iMo1090s > iMo1090s2) {
                return 1;
            }
        }
        return Integer.compare(abstractC0074bl.size(), abstractC0074bl2.size());
    }

    /* JADX INFO: renamed from: d */
    public static int m4607d(String str, String str2) {
        if (str == str2) {
            return 0;
        }
        int iMin = Math.min(str.length(), str2.length());
        for (int i = 0; i < iMin; i++) {
            char cCharAt = str.charAt(i);
            char cCharAt2 = str2.charAt(i);
            if (cCharAt != cCharAt2) {
                if (Character.isSurrogate(cCharAt) == Character.isSurrogate(cCharAt2)) {
                    return Character.compare(cCharAt, cCharAt2);
                }
                return Character.isSurrogate(cCharAt) ? 1 : -1;
            }
        }
        return Integer.compare(str.length(), str2.length());
    }

    /* JADX INFO: renamed from: e */
    public static vm0 m4608e(ak2 ak2Var) {
        ak2Var.getClass();
        ck2 ck2Var = new ck2(ak2Var);
        return new vm0(ck2Var.getMessage(), (um0) um0.f12884q.get(ak2Var.f312a.f15587a, um0.UNKNOWN), ck2Var);
    }

    /* JADX INFO: renamed from: f */
    public static StringBuilder m4609f(CharSequence charSequence, int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (i != 0) {
            sb.append(charSequence);
            for (int i2 = 1; i2 < i; i2++) {
                sb.append((CharSequence) str);
                sb.append(charSequence);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: g */
    public static String m4610g(AbstractC0074bl abstractC0074bl) {
        int size = abstractC0074bl.size();
        StringBuilder sb = new StringBuilder(size * 2);
        for (int i = 0; i < size; i++) {
            byte bMo1090s = abstractC0074bl.mo1090s(i);
            sb.append(Character.forDigit((bMo1090s & 255) >>> 4, 16));
            sb.append(Character.forDigit(bMo1090s & 15, 16));
        }
        return sb.toString();
    }
}
