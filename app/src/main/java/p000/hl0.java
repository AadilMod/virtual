package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.aadil.virtual.helper.NativeBridge;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hl0 {
    /* JADX INFO: renamed from: a */
    public static final void m3736a(View view, int i) {
        view.getClass();
        int iM5079t = li2.m5079t(i);
        if (iM5079t == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (at0.m668F(2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iM5079t == 1) {
            if (at0.m668F(2)) {
                view.toString();
            }
            view.setVisibility(0);
        } else if (iM5079t == 2) {
            if (at0.m668F(2)) {
                view.toString();
            }
            view.setVisibility(8);
        } else {
            if (iM5079t != 3) {
                return;
            }
            if (at0.m668F(2)) {
                view.toString();
            }
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m3737b(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return -1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m3738c(int i) {
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4 || i == 5) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static ClassCastException m3739d(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: e */
    public static String m3740e(int i, String str) {
        return str + i;
    }

    /* JADX INFO: renamed from: f */
    public static String m3741f(String str, hs0 hs0Var, String str2) {
        return str + hs0Var + str2;
    }

    /* JADX INFO: renamed from: g */
    public static String m3742g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: h */
    public static String m3743h(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* JADX INFO: renamed from: i */
    public static String m3744i(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Iterator m3745j() {
        try {
            return Arrays.asList(new be2(), new qv1(), new t32(), new tx1()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m3746k(int i, String str) {
        if (i != 0) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ String m3747l(int i) {
        switch (i) {
            case 1:
                return "NULL_VALUE";
            case 2:
                return "BOOLEAN_VALUE";
            case 3:
                return "INTEGER_VALUE";
            case 4:
                return "DOUBLE_VALUE";
            case 5:
                return "TIMESTAMP_VALUE";
            case 6:
                return "STRING_VALUE";
            case 7:
                return "BYTES_VALUE";
            case 8:
                return "REFERENCE_VALUE";
            case 9:
                return "GEO_POINT_VALUE";
            case 10:
                return "ARRAY_VALUE";
            case 11:
                return "MAP_VALUE";
            case 12:
                return "FIELD_REFERENCE_VALUE";
            case 13:
                return "VARIABLE_REFERENCE_VALUE";
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return "FUNCTION_VALUE";
            case 15:
                return "PIPELINE_VALUE";
            case 16:
                return "VALUETYPE_NOT_SET";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ String m3748m(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "V2";
        }
        return "V1";
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ String m3749n(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "PLAINTEXT";
        }
        return "TLS";
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ String m3750o(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "OUTBOUND";
        }
        return "INBOUND";
    }
}
