package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class bl2 extends r43 {
    /* JADX INFO: renamed from: w */
    public static String m1098w(String str) {
        Comparable comparable;
        String strSubstring;
        List listM263R = al2.m263R(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM263R) {
            if (!al2.m260O((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!lt2.m5145A(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM263R.size();
        int size2 = listM263R.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM263R) {
            int i3 = i + 1;
            if (i < 0) {
                AbstractC0654ns.m5684G();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i == 0 || i == size2) && al2.m260O(str3)) {
                strSubstring = null;
            } else {
                str3.getClass();
                if (iIntValue < 0) {
                    C0933v1.m7864k(li2.m5066g("Requested character count ", iIntValue, " is less than zero."));
                    return null;
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        AbstractC0617ms.m5429O(arrayList3, sb, "\n", "", "", "...", null);
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public static String m1099x(String str) {
        if (al2.m260O("|")) {
            pt1.m6581o("marginPrefix must be non-blank string.");
            return null;
        }
        List listM263R = al2.m263R(str);
        int length = str.length();
        listM263R.size();
        int size = listM263R.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listM263R) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC0654ns.m5684G();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && al2.m260O(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!lt2.m5145A(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && il2.m4152F(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        AbstractC0617ms.m5429O(arrayList, sb, "\n", "", "", "...", null);
        return sb.toString();
    }
}
