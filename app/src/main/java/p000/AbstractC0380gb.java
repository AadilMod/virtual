package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: gb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0380gb extends ye3 {
    /* JADX INFO: renamed from: O */
    public static qe2 m3305O(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? kf0.f6759a : new C0417hb(objArr, 0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    /* JADX INFO: renamed from: P */
    public static boolean m3306P(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m3307Q(Object[] objArr, Object obj) {
        int i;
        objArr.getClass();
        if (obj == null) {
            int length = objArr.length;
            i = 0;
            while (i < length) {
                if (objArr[i] != null) {
                    i++;
                }
            }
            i = -1;
        } else {
            int length2 = objArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (obj.equals(objArr[i2])) {
                    i = i2;
                }
            }
            i = -1;
        }
        return i >= 0;
    }

    /* JADX INFO: renamed from: R */
    public static void m3308R(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: S */
    public static void m3309S(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: T */
    public static void m3310T(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ void m3311U(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        m3310T(0, i, i2, objArr, objArr2);
    }

    /* JADX INFO: renamed from: V */
    public static byte[] m3312V(byte[] bArr, int i, int i2) {
        bArr.getClass();
        ye3.m8837e(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: W */
    public static Object[] m3313W(int i, int i2, Object[] objArr) {
        objArr.getClass();
        ye3.m8837e(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: X */
    public static void m3314X(int i, int i2, Object[] objArr) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    /* JADX INFO: renamed from: Y */
    public static ArrayList m3315Y(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Z */
    public static Object m3316Z(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    /* JADX INFO: renamed from: a0 */
    public static Object m3317a0(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* JADX INFO: renamed from: b0 */
    public static String m3318b0(byte[] bArr, String str, vt0 vt0Var, int i) {
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            vt0Var = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (vt0Var != null) {
                sb.append((CharSequence) vt0Var.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c0 */
    public static String m3319c0(Object[] objArr, lw1 lw1Var, int i) {
        String str = (i & 2) != 0 ? "" : "[";
        String str2 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            lw1Var = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) ",");
            }
            r43.m6895c(sb, obj, lw1Var);
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d0 */
    public static char m3320d0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        pt1.m6581o("Array has more than one element.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: e0 */
    public static List m3321e0(byte[] bArr) {
        bArr.getClass();
        int length = bArr.length;
        if (length == 0) {
            return hf0.f4949a;
        }
        if (length == 1) {
            return AbstractC0694on.m6243i(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f0 */
    public static List m3322f0(long[] jArr) {
        jArr.getClass();
        int length = jArr.length;
        if (length == 0) {
            return hf0.f4949a;
        }
        if (length == 1) {
            return AbstractC0694on.m6243i(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g0 */
    public static List m3323g0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return hf0.f4949a;
        }
        if (length == 1) {
            return AbstractC0694on.m6243i(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }
}
