package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class rd2 {

    /* JADX INFO: renamed from: a */
    public static final Class f11480a;

    /* JADX INFO: renamed from: b */
    public static final vg3 f11481b;

    static {
        Class<?> cls;
        Class cls2 = AbstractC1010x4.f14227a;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f11480a = cls;
        f11481b = new vg3(6);
    }

    /* JADX INFO: renamed from: A */
    public static void m6952A(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof bg1;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2374L(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5863h = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5863h += oe3.m5863h(((Long) list.get(i3)).longValue());
            }
            oe3Var.mo2373K(iM5863h);
            while (i2 < list.size()) {
                oe3Var.mo2375M(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bg1 bg1Var = (bg1) list;
        if (!z) {
            while (i2 < 0) {
                oe3Var.mo2374L(i, bg1Var.m1043q(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5863h2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iM5863h2 += oe3.m5863h(bg1Var.m1043q(i4));
        }
        oe3Var.mo2373K(iM5863h2);
        while (i2 < 0) {
            oe3Var.mo2375M(bg1Var.m1043q(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m6953a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof o61)) {
            int iM5863h = 0;
            while (i < size) {
                iM5863h += oe3.m5863h(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM5863h;
        }
        o61 o61Var = (o61) list;
        int iM5863h2 = 0;
        while (i < size) {
            iM5863h2 += oe3.m5863h(o61Var.m5807s(i));
            i++;
        }
        return iM5863h2;
    }

    /* JADX INFO: renamed from: b */
    public static int m6954b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (oe3.m5861f(i) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m6955c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (oe3.m5861f(i) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m6956d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof o61)) {
            int iM5863h = 0;
            while (i < size) {
                iM5863h += oe3.m5863h(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM5863h;
        }
        o61 o61Var = (o61) list;
        int iM5863h2 = 0;
        while (i < size) {
            iM5863h2 += oe3.m5863h(o61Var.m5807s(i));
            i++;
        }
        return iM5863h2;
    }

    /* JADX INFO: renamed from: e */
    public static int m6957e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bg1)) {
            int iM5863h = 0;
            while (i < size) {
                iM5863h += oe3.m5863h(((Long) list.get(i)).longValue());
                i++;
            }
            return iM5863h;
        }
        bg1 bg1Var = (bg1) list;
        int iM5863h2 = 0;
        while (i < size) {
            iM5863h2 += oe3.m5863h(bg1Var.m1043q(i));
            i++;
        }
        return iM5863h2;
    }

    /* JADX INFO: renamed from: f */
    public static int m6958f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof o61)) {
            int iM5859d = 0;
            while (i < size) {
                iM5859d += oe3.m5859d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM5859d;
        }
        o61 o61Var = (o61) list;
        int iM5859d2 = 0;
        while (i < size) {
            iM5859d2 += oe3.m5859d(o61Var.m5807s(i));
            i++;
        }
        return iM5859d2;
    }

    /* JADX INFO: renamed from: g */
    public static int m6959g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bg1)) {
            int iM5860e = 0;
            while (i < size) {
                iM5860e += oe3.m5860e(((Long) list.get(i)).longValue());
                i++;
            }
            return iM5860e;
        }
        bg1 bg1Var = (bg1) list;
        int iM5860e2 = 0;
        while (i < size) {
            iM5860e2 += oe3.m5860e(bg1Var.m1043q(i));
            i++;
        }
        return iM5860e2;
    }

    /* JADX INFO: renamed from: h */
    public static int m6960h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof o61)) {
            int iM5862g = 0;
            while (i < size) {
                iM5862g += oe3.m5862g(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM5862g;
        }
        o61 o61Var = (o61) list;
        int iM5862g2 = 0;
        while (i < size) {
            iM5862g2 += oe3.m5862g(o61Var.m5807s(i));
            i++;
        }
        return iM5862g2;
    }

    /* JADX INFO: renamed from: i */
    public static int m6961i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bg1)) {
            int iM5863h = 0;
            while (i < size) {
                iM5863h += oe3.m5863h(((Long) list.get(i)).longValue());
                i++;
            }
            return iM5863h;
        }
        bg1 bg1Var = (bg1) list;
        int iM5863h2 = 0;
        while (i < size) {
            iM5863h2 += oe3.m5863h(bg1Var.m1043q(i));
            i++;
        }
        return iM5863h2;
    }

    /* JADX INFO: renamed from: j */
    public static Object m6962j(Object obj, int i, x61 x61Var, ca0 ca0Var, Object obj2, vg3 vg3Var) {
        if (ca0Var == null) {
            return obj2;
        }
        if (x61Var == null) {
            Iterator it = x61Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!ca0Var.m1367a(iIntValue)) {
                    obj2 = m6965m(obj, i, iIntValue, obj2, vg3Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = x61Var.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) x61Var.get(i3);
            int iIntValue2 = num.intValue();
            if (ca0Var.m1367a(iIntValue2)) {
                if (i3 != i2) {
                    x61Var.set(i2, num);
                }
                i2++;
            } else {
                obj2 = m6965m(obj, i, iIntValue2, obj2, vg3Var);
            }
        }
        if (i2 != size) {
            x61Var.subList(i2, size).clear();
        }
        return obj2;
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
    public static void m6963k(vg3 vg3Var, Object obj, Object obj2) {
        vg3Var.getClass();
        kw0 kw0Var = (kw0) obj;
        ku2 ku2Var = kw0Var.unknownFields;
        ku2 ku2Var2 = ((kw0) obj2).unknownFields;
        ku2 ku2Var3 = ku2.f6956f;
        if (!ku2Var3.equals(ku2Var2)) {
            if (ku2Var3.equals(ku2Var)) {
                int i = ku2Var.f6957a + ku2Var2.f6957a;
                int[] iArrCopyOf = Arrays.copyOf(ku2Var.f6958b, i);
                System.arraycopy(ku2Var2.f6958b, 0, iArrCopyOf, ku2Var.f6957a, ku2Var2.f6957a);
                Object[] objArrCopyOf = Arrays.copyOf(ku2Var.f6959c, i);
                System.arraycopy(ku2Var2.f6959c, 0, objArrCopyOf, ku2Var.f6957a, ku2Var2.f6957a);
                ku2Var = new ku2(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                ku2Var.getClass();
                if (!ku2Var2.equals(ku2Var3)) {
                    if (!ku2Var.f6961e) {
                        pt1.m6570b();
                        return;
                    }
                    int i2 = ku2Var.f6957a + ku2Var2.f6957a;
                    ku2Var.m4873a(i2);
                    System.arraycopy(ku2Var2.f6958b, 0, ku2Var.f6958b, ku2Var.f6957a, ku2Var2.f6957a);
                    System.arraycopy(ku2Var2.f6959c, 0, ku2Var.f6959c, ku2Var.f6957a, ku2Var2.f6957a);
                    ku2Var.f6957a = i2;
                }
            }
        }
        kw0Var.unknownFields = ku2Var;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m6964l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static Object m6965m(Object obj, int i, int i2, Object obj2, vg3 vg3Var) {
        if (obj2 == null) {
            vg3Var.getClass();
            obj2 = vg3.m7985t(obj);
        }
        vg3Var.getClass();
        ((ku2) obj2).m4875d(i << 3, Long.valueOf(i2));
        return obj2;
    }

    /* JADX INFO: renamed from: n */
    public static void m6966n(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof AbstractC0913ui;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (z2) {
            if (z) {
                oe3Var.mo2371I(i, 2);
                oe3Var.mo2373K(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo2379u(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        oe3Var.mo2373K(i3);
        while (i2 < list.size()) {
            oe3Var.mo2378t(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m6967o(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof zb0;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                    oe3Var.getClass();
                    oe3Var.mo2363A(i, Double.doubleToRawLongBits(dDoubleValue));
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            oe3Var.mo2373K(i3);
            while (i2 < list.size()) {
                oe3Var.mo2364B(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zb0 zb0Var = (zb0) list;
        if (!z) {
            while (i2 < 0) {
                zb0Var.m9110q(i2);
                double d = zb0Var.f15367b[i2];
                oe3Var.getClass();
                oe3Var.mo2363A(i, Double.doubleToRawLongBits(d));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            zb0Var.m9110q(i6);
            double d2 = zb0Var.f15367b[i6];
            i5 += 8;
        }
        oe3Var.mo2373K(i5);
        while (i2 < 0) {
            zb0Var.m9110q(i2);
            oe3Var.mo2364B(Double.doubleToRawLongBits(zb0Var.f15367b[i2]));
            i2++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m6968p(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof o61;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2365C(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5863h = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5863h += oe3.m5863h(((Integer) list.get(i3)).intValue());
            }
            oe3Var.mo2373K(iM5863h);
            while (i2 < list.size()) {
                oe3Var.mo2366D(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        o61 o61Var = (o61) list;
        if (!z) {
            while (i2 < o61Var.f8874c) {
                oe3Var.mo2365C(i, o61Var.m5807s(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5863h2 = 0;
        for (int i4 = 0; i4 < o61Var.f8874c; i4++) {
            iM5863h2 += oe3.m5863h(o61Var.m5807s(i4));
        }
        oe3Var.mo2373K(iM5863h2);
        while (i2 < o61Var.f8874c) {
            oe3Var.mo2366D(o61Var.m5807s(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m6969q(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof o61;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2383y(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            oe3Var.mo2373K(i3);
            while (i2 < list.size()) {
                oe3Var.mo2384z(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        o61 o61Var = (o61) list;
        if (!z) {
            while (i2 < o61Var.f8874c) {
                oe3Var.mo2383y(i, o61Var.m5807s(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < o61Var.f8874c; i6++) {
            o61Var.m5807s(i6);
            i5 += 4;
        }
        oe3Var.mo2373K(i5);
        while (i2 < o61Var.f8874c) {
            oe3Var.mo2384z(o61Var.m5807s(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m6970r(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof bg1;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2363A(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            oe3Var.mo2373K(i3);
            while (i2 < list.size()) {
                oe3Var.mo2364B(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bg1 bg1Var = (bg1) list;
        if (!z) {
            while (i2 < 0) {
                oe3Var.mo2363A(i, bg1Var.m1043q(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            bg1Var.m1043q(i6);
            i5 += 8;
        }
        oe3Var.mo2373K(i5);
        while (i2 < 0) {
            oe3Var.mo2364B(bg1Var.m1043q(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m6971s(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof mo0;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    float fFloatValue = ((Float) list.get(i2)).floatValue();
                    oe3Var.getClass();
                    oe3Var.mo2383y(i, Float.floatToRawIntBits(fFloatValue));
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            oe3Var.mo2373K(i3);
            while (i2 < list.size()) {
                oe3Var.mo2384z(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        mo0 mo0Var = (mo0) list;
        if (!z) {
            while (i2 < 0) {
                mo0Var.m5387q(i2);
                float f = mo0Var.f7945b[i2];
                oe3Var.getClass();
                oe3Var.mo2383y(i, Float.floatToRawIntBits(f));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            mo0Var.m5387q(i6);
            float f2 = mo0Var.f7945b[i6];
            i5 += 4;
        }
        oe3Var.mo2373K(i5);
        while (i2 < 0) {
            mo0Var.m5387q(i2);
            oe3Var.mo2384z(Float.floatToRawIntBits(mo0Var.f7945b[i2]));
            i2++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m6972t(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof o61;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2365C(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5863h = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5863h += oe3.m5863h(((Integer) list.get(i3)).intValue());
            }
            oe3Var.mo2373K(iM5863h);
            while (i2 < list.size()) {
                oe3Var.mo2366D(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        o61 o61Var = (o61) list;
        if (!z) {
            while (i2 < o61Var.f8874c) {
                oe3Var.mo2365C(i, o61Var.m5807s(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5863h2 = 0;
        for (int i4 = 0; i4 < o61Var.f8874c; i4++) {
            iM5863h2 += oe3.m5863h(o61Var.m5807s(i4));
        }
        oe3Var.mo2373K(iM5863h2);
        while (i2 < o61Var.f8874c) {
            oe3Var.mo2366D(o61Var.m5807s(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m6973u(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof bg1;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2374L(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5863h = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5863h += oe3.m5863h(((Long) list.get(i3)).longValue());
            }
            oe3Var.mo2373K(iM5863h);
            while (i2 < list.size()) {
                oe3Var.mo2375M(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bg1 bg1Var = (bg1) list;
        if (!z) {
            while (i2 < 0) {
                oe3Var.mo2374L(i, bg1Var.m1043q(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5863h2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iM5863h2 += oe3.m5863h(bg1Var.m1043q(i4));
        }
        oe3Var.mo2373K(iM5863h2);
        while (i2 < 0) {
            oe3Var.mo2375M(bg1Var.m1043q(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m6974v(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof o61;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2383y(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            oe3Var.mo2373K(i3);
            while (i2 < list.size()) {
                oe3Var.mo2384z(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        o61 o61Var = (o61) list;
        if (!z) {
            while (i2 < o61Var.f8874c) {
                oe3Var.mo2383y(i, o61Var.m5807s(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < o61Var.f8874c; i6++) {
            o61Var.m5807s(i6);
            i5 += 4;
        }
        oe3Var.mo2373K(i5);
        while (i2 < o61Var.f8874c) {
            oe3Var.mo2384z(o61Var.m5807s(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m6975w(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof bg1;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2363A(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            oe3Var.mo2373K(i3);
            while (i2 < list.size()) {
                oe3Var.mo2364B(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bg1 bg1Var = (bg1) list;
        if (!z) {
            while (i2 < 0) {
                oe3Var.mo2363A(i, bg1Var.m1043q(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            bg1Var.m1043q(i6);
            i5 += 8;
        }
        oe3Var.mo2373K(i5);
        while (i2 < 0) {
            oe3Var.mo2364B(bg1Var.m1043q(i2));
            i2++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m6976x(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof o61;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    oe3Var.mo2372J(i, (iIntValue >> 31) ^ (iIntValue << 1));
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5859d = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5859d += oe3.m5859d(((Integer) list.get(i3)).intValue());
            }
            oe3Var.mo2373K(iM5859d);
            while (i2 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i2)).intValue();
                oe3Var.mo2373K((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i2++;
            }
            return;
        }
        o61 o61Var = (o61) list;
        if (!z) {
            while (i2 < o61Var.f8874c) {
                int iM5807s = o61Var.m5807s(i2);
                oe3Var.mo2372J(i, (iM5807s >> 31) ^ (iM5807s << 1));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5859d2 = 0;
        for (int i4 = 0; i4 < o61Var.f8874c; i4++) {
            iM5859d2 += oe3.m5859d(o61Var.m5807s(i4));
        }
        oe3Var.mo2373K(iM5859d2);
        while (i2 < o61Var.f8874c) {
            int iM5807s2 = o61Var.m5807s(i2);
            oe3Var.mo2373K((iM5807s2 >> 31) ^ (iM5807s2 << 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m6977y(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof bg1;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    oe3Var.mo2374L(i, (jLongValue >> 63) ^ (jLongValue << 1));
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5860e = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5860e += oe3.m5860e(((Long) list.get(i3)).longValue());
            }
            oe3Var.mo2373K(iM5860e);
            while (i2 < list.size()) {
                long jLongValue2 = ((Long) list.get(i2)).longValue();
                oe3Var.mo2375M((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i2++;
            }
            return;
        }
        bg1 bg1Var = (bg1) list;
        if (!z) {
            while (i2 < 0) {
                long jM1043q = bg1Var.m1043q(i2);
                oe3Var.mo2374L(i, (jM1043q >> 63) ^ (jM1043q << 1));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5860e2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iM5860e2 += oe3.m5860e(bg1Var.m1043q(i4));
        }
        oe3Var.mo2373K(iM5860e2);
        while (i2 < 0) {
            long jM1043q2 = bg1Var.m1043q(i2);
            oe3Var.mo2375M((jM1043q2 >> 63) ^ (jM1043q2 << 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m6978z(int i, List list, C0777qv c0777qv, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof o61;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    oe3Var.mo2372J(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            oe3Var.mo2371I(i, 2);
            int iM5862g = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM5862g += oe3.m5862g(((Integer) list.get(i3)).intValue());
            }
            oe3Var.mo2373K(iM5862g);
            while (i2 < list.size()) {
                oe3Var.mo2373K(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        o61 o61Var = (o61) list;
        if (!z) {
            while (i2 < o61Var.f8874c) {
                oe3Var.mo2372J(i, o61Var.m5807s(i2));
                i2++;
            }
            return;
        }
        oe3Var.mo2371I(i, 2);
        int iM5862g2 = 0;
        for (int i4 = 0; i4 < o61Var.f8874c; i4++) {
            iM5862g2 += oe3.m5862g(o61Var.m5807s(i4));
        }
        oe3Var.mo2373K(iM5862g2);
        while (i2 < o61Var.f8874c) {
            oe3Var.mo2373K(o61Var.m5807s(i2));
            i2++;
        }
    }
}
