package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class li2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7279a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: b */
    public static final int f7280b = 1;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m5060a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        return i - i2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m5061b(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static int m5062c(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    /* JADX INFO: renamed from: d */
    public static int m5063d(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: e */
    public static ClassCastException m5064e(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: f */
    public static String m5065f(String str, int i, int i2, String str2) {
        return str + i + str2 + i2;
    }

    /* JADX INFO: renamed from: g */
    public static String m5066g(String str, int i, String str2) {
        return str + i + str2;
    }

    /* JADX INFO: renamed from: h */
    public static String m5067h(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: i */
    public static String m5068i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: j */
    public static String m5069j(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* JADX INFO: renamed from: k */
    public static String m5070k(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public static String m5071l(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public static StringBuilder m5072m(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: n */
    public static StringBuilder m5073n(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* JADX INFO: renamed from: o */
    public static StringBuilder m5074o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* JADX INFO: renamed from: p */
    public static HashMap m5075p(Class cls, C0381gc c0381gc) {
        HashMap map = new HashMap();
        map.put(cls, c0381gc);
        return map;
    }

    /* JADX INFO: renamed from: q */
    public static Map m5076q(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m5077r(Object obj) {
        if (obj == null) {
            return;
        }
        qm0.m6792b();
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ String m5078s(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ int m5079t(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ String m5080u(int i) {
        switch (i) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ String m5081v(int i) {
        if (i == 1) {
            return "CHILD_REMOVED";
        }
        if (i == 2) {
            return "CHILD_ADDED";
        }
        if (i == 3) {
            return "CHILD_MOVED";
        }
        if (i != 4) {
            return i != 5 ? "null" : "VALUE";
        }
        return "CHILD_CHANGED";
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ int[] m5082w(int i) {
        int[] iArr = new int[i];
        System.arraycopy(f7279a, 0, iArr, 0, i);
        return iArr;
    }
}
