package p000;

import android.util.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class lj0 implements gc2 {
    /* JADX INFO: renamed from: f */
    public static final Object m5085f(ij0 ij0Var, Object obj) {
        wk2 wk2Var = ij0Var.f5619q;
        if (wk2Var != null) {
            obj = (String) wk2Var.f13952c.get(((Integer) obj).intValue());
            if (obj == null && wk2Var.f13951b.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static final void m5086g(StringBuilder sb, ij0 ij0Var, Object obj) {
        int i = ij0Var.f5610b;
        if (i == 11) {
            Class cls = ij0Var.f5616n;
            do0.m2306i(cls);
            sb.append(((lj0) cls.cast(obj)).toString());
        } else {
            if (i != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(y91.m8769a((String) obj));
            sb.append("\"");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Map mo3041a();

    /* JADX INFO: renamed from: b */
    public Object mo3820b(ij0 ij0Var) {
        String str = ij0Var.f5614f;
        if (ij0Var.f5616n == null) {
            return mo3042c();
        }
        if (mo3042c() != null) {
            C0933v1.m7860g(li2.m5067h("Concrete field shouldn't be value object: ", str));
            return null;
        }
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            StringBuilder sb = new StringBuilder(String.valueOf(upperCase).length() + 3 + strSubstring.length());
            sb.append("get");
            sb.append(upperCase);
            sb.append(strSubstring);
            return getClass().getMethod(sb.toString(), null).invoke(this, null);
        } catch (Exception e) {
            qm0.m6797h(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public Object mo3042c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo3821d(ij0 ij0Var) {
        if (ij0Var.f5612d != 11) {
            return mo3043e();
        }
        if (ij0Var.f5613e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo3043e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        lj0 lj0Var = (lj0) obj;
        for (ij0 ij0Var : mo3041a().values()) {
            if (mo3821d(ij0Var)) {
                if (!lj0Var.mo3821d(ij0Var) || !gf2.m3360n(mo3820b(ij0Var), lj0Var.mo3820b(ij0Var))) {
                    return false;
                }
            } else if (lj0Var.mo3821d(ij0Var)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (ij0 ij0Var : mo3041a().values()) {
            if (mo3821d(ij0Var)) {
                Object objMo3820b = mo3820b(ij0Var);
                do0.m2306i(objMo3820b);
                iHashCode = (iHashCode * 31) + objMo3820b.hashCode();
            }
        }
        return iHashCode;
    }

    public String toString() {
        Map mapMo3041a = mo3041a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapMo3041a.keySet()) {
            ij0 ij0Var = (ij0) mapMo3041a.get(str);
            if (mo3821d(ij0Var)) {
                Object objM5085f = m5085f(ij0Var, mo3820b(ij0Var));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (objM5085f != null) {
                    switch (ij0Var.f5612d) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) objM5085f, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) objM5085f, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            xk1.m8574J(sb, (HashMap) objM5085f);
                            break;
                        default:
                            if (ij0Var.f5611c) {
                                ArrayList arrayList = (ArrayList) objM5085f;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        m5086g(sb, ij0Var, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                m5086g(sb, ij0Var, objM5085f);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
