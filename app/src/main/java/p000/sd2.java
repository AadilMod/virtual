package p000;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class sd2 {

    /* JADX INFO: renamed from: a */
    public static final Class f11929a;

    /* JADX INFO: renamed from: b */
    public static final mu2 f11930b;

    /* JADX INFO: renamed from: c */
    public static final mu2 f11931c;

    static {
        Class<?> cls;
        Class<?> cls2;
        v02 v02Var = v02.f13073c;
        mu2 mu2Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f11929a = cls;
        try {
            v02 v02Var2 = v02.f13073c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                mu2Var = (mu2) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f11930b = mu2Var;
        f11931c = new mu2();
    }

    /* JADX INFO: renamed from: a */
    public static int m7238a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3476j = 0;
        for (int i = 0; i < size; i++) {
            iM3476j += C0397gs.m3476j(((Integer) list.get(i)).intValue());
        }
        return iM3476j;
    }

    /* JADX INFO: renamed from: b */
    public static int m7239b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0397gs.m3474h(i) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m7240c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0397gs.m3474h(i) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m7241d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3476j = 0;
        for (int i = 0; i < size; i++) {
            iM3476j += C0397gs.m3476j(((Integer) list.get(i)).intValue());
        }
        return iM3476j;
    }

    /* JADX INFO: renamed from: e */
    public static int m7242e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3476j = 0;
        for (int i = 0; i < size; i++) {
            iM3476j += C0397gs.m3476j(((Long) list.get(i)).longValue());
        }
        return iM3476j;
    }

    /* JADX INFO: renamed from: f */
    public static int m7243f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3475i = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iM3475i += C0397gs.m3475i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM3475i;
    }

    /* JADX INFO: renamed from: g */
    public static int m7244g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3476j = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iM3476j += C0397gs.m3476j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iM3476j;
    }

    /* JADX INFO: renamed from: h */
    public static int m7245h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3475i = 0;
        for (int i = 0; i < size; i++) {
            iM3475i += C0397gs.m3475i(((Integer) list.get(i)).intValue());
        }
        return iM3475i;
    }

    /* JADX INFO: renamed from: i */
    public static int m7246i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM3476j = 0;
        for (int i = 0; i < size; i++) {
            iM3476j += C0397gs.m3476j(((Long) list.get(i)).longValue());
        }
        return iM3476j;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k */
    public static void m7248k(mu2 mu2Var, Object obj, Object obj2) {
        mu2Var.getClass();
        lw0 lw0Var = (lw0) obj;
        lu2 lu2Var = lw0Var.unknownFields;
        lu2 lu2Var2 = ((lw0) obj2).unknownFields;
        lu2 lu2Var3 = lu2.f7461f;
        if (!lu2Var3.equals(lu2Var2)) {
            if (lu2Var3.equals(lu2Var)) {
                int i = lu2Var.f7462a + lu2Var2.f7462a;
                int[] iArrCopyOf = Arrays.copyOf(lu2Var.f7463b, i);
                System.arraycopy(lu2Var2.f7463b, 0, iArrCopyOf, lu2Var.f7462a, lu2Var2.f7462a);
                Object[] objArrCopyOf = Arrays.copyOf(lu2Var.f7464c, i);
                System.arraycopy(lu2Var2.f7464c, 0, objArrCopyOf, lu2Var.f7462a, lu2Var2.f7462a);
                lu2Var = new lu2(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                lu2Var.getClass();
                if (!lu2Var2.equals(lu2Var3)) {
                    if (!lu2Var.f7466e) {
                        pt1.m6570b();
                        return;
                    }
                    int i2 = lu2Var.f7462a + lu2Var2.f7462a;
                    lu2Var.m5184a(i2);
                    System.arraycopy(lu2Var2.f7463b, 0, lu2Var.f7463b, lu2Var.f7462a, lu2Var2.f7462a);
                    System.arraycopy(lu2Var2.f7464c, 0, lu2Var.f7464c, lu2Var.f7462a, lu2Var2.f7462a);
                    lu2Var.f7462a = i2;
                }
            }
        }
        lw0Var.unknownFields = lu2Var;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m7249l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m7250m(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3492o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3++;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3490m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m7251n(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                c0397gs.getClass();
                c0397gs.m3497t(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3 += 8;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3498u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m7252o(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3499v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3476j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM3476j += C0397gs.m3476j(((Integer) list.get(i3)).intValue());
        }
        c0397gs.m3480D(iM3476j);
        while (i2 < list.size()) {
            c0397gs.m3500w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m7253p(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3495r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3 += 4;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3496s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m7254q(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3497t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3 += 8;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3498u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m7255r(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                c0397gs.getClass();
                c0397gs.m3495r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3 += 4;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3496s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m7256s(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3499v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3476j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM3476j += C0397gs.m3476j(((Integer) list.get(i3)).intValue());
        }
        c0397gs.m3480D(iM3476j);
        while (i2 < list.size()) {
            c0397gs.m3500w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m7257t(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3481E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3476j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM3476j += C0397gs.m3476j(((Long) list.get(i3)).longValue());
        }
        c0397gs.m3480D(iM3476j);
        while (i2 < list.size()) {
            c0397gs.m3482F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m7258u(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3495r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3 += 4;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3496s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m7259v(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3497t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C0397gs.f4668f;
            i3 += 8;
        }
        c0397gs.m3480D(i3);
        while (i2 < list.size()) {
            c0397gs.m3498u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m7260w(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                c0397gs.m3479C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3475i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iM3475i += C0397gs.m3475i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0397gs.m3480D(iM3475i);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            c0397gs.m3480D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m7261x(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                c0397gs.m3481E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3476j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iM3476j += C0397gs.m3476j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0397gs.m3480D(iM3476j);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            c0397gs.m3482F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m7262y(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3479C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3475i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM3475i += C0397gs.m3475i(((Integer) list.get(i3)).intValue());
        }
        c0397gs.m3480D(iM3475i);
        while (i2 < list.size()) {
            c0397gs.m3480D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m7263z(int i, List list, my0 my0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c0397gs.m3481E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c0397gs.m3478B(i, 2);
        int iM3476j = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM3476j += C0397gs.m3476j(((Long) list.get(i3)).longValue());
        }
        c0397gs.m3480D(iM3476j);
        while (i2 < list.size()) {
            c0397gs.m3482F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m7247j(Object obj, int i, y61 y61Var, Object obj2, mu2 mu2Var) {
        return obj2;
    }
}
