package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qv1 extends ue1 {
    /* JADX INFO: renamed from: d */
    public static up1 m6871d(Map map) {
        Long lM2092v = cy0.m2092v(map, "interval");
        Long lM2092v2 = cy0.m2092v(map, "baseEjectionTime");
        Long lM2092v3 = cy0.m2092v(map, "maxEjectionTime");
        Integer numM2088r = cy0.m2088r(map, "maxEjectionPercentage");
        iv1 iv1Var = new iv1();
        iv1Var.f5825a = 10000000000L;
        iv1Var.f5826b = 30000000000L;
        iv1Var.f5827c = 300000000000L;
        iv1Var.f5828d = 10;
        if (lM2092v != null) {
            iv1Var.f5825a = lM2092v.longValue();
        }
        if (lM2092v2 != null) {
            iv1Var.f5826b = lM2092v2.longValue();
        }
        if (lM2092v3 != null) {
            iv1Var.f5827c = lM2092v3.longValue();
        }
        if (numM2088r != null) {
            iv1Var.f5828d = numM2088r.intValue();
        }
        Map mapM2089s = cy0.m2089s(map, "successRateEjection");
        if (mapM2089s != null) {
            jv1 jv1Var = new jv1();
            jv1Var.f6417a = 1900;
            jv1Var.f6418b = 100;
            jv1Var.f6419c = 5;
            jv1Var.f6420d = 100;
            Integer numM2088r2 = cy0.m2088r(mapM2089s, "stdevFactor");
            Integer numM2088r3 = cy0.m2088r(mapM2089s, "enforcementPercentage");
            Integer numM2088r4 = cy0.m2088r(mapM2089s, "minimumHosts");
            Integer numM2088r5 = cy0.m2088r(mapM2089s, "requestVolume");
            if (numM2088r2 != null) {
                jv1Var.f6417a = numM2088r2.intValue();
            }
            if (numM2088r3 != null) {
                int iIntValue = numM2088r3.intValue();
                wx0.m8384h(iIntValue >= 0 && iIntValue <= 100);
                jv1Var.f6418b = iIntValue;
            }
            if (numM2088r4 != null) {
                int iIntValue2 = numM2088r4.intValue();
                wx0.m8384h(iIntValue2 >= 0);
                jv1Var.f6419c = iIntValue2;
            }
            if (numM2088r5 != null) {
                int iIntValue3 = numM2088r5.intValue();
                wx0.m8384h(iIntValue3 >= 0);
                jv1Var.f6420d = iIntValue3;
            }
            jv1 jv1Var2 = new jv1();
            jv1Var2.f6417a = jv1Var.f6417a;
            jv1Var2.f6418b = jv1Var.f6418b;
            jv1Var2.f6419c = jv1Var.f6419c;
            jv1Var2.f6420d = jv1Var.f6420d;
            iv1Var.f5829e = jv1Var2;
        }
        Map mapM2089s2 = cy0.m2089s(map, "failurePercentageEjection");
        if (mapM2089s2 != null) {
            jv1 jv1Var3 = new jv1();
            jv1Var3.f6417a = 85;
            jv1Var3.f6418b = 100;
            jv1Var3.f6419c = 5;
            jv1Var3.f6420d = 50;
            Integer numM2088r6 = cy0.m2088r(mapM2089s2, "threshold");
            Integer numM2088r7 = cy0.m2088r(mapM2089s2, "enforcementPercentage");
            Integer numM2088r8 = cy0.m2088r(mapM2089s2, "minimumHosts");
            Integer numM2088r9 = cy0.m2088r(mapM2089s2, "requestVolume");
            if (numM2088r6 != null) {
                int iIntValue4 = numM2088r6.intValue();
                wx0.m8384h(iIntValue4 >= 0 && iIntValue4 <= 100);
                jv1Var3.f6417a = iIntValue4;
            }
            if (numM2088r7 != null) {
                int iIntValue5 = numM2088r7.intValue();
                wx0.m8384h(iIntValue5 >= 0 && iIntValue5 <= 100);
                jv1Var3.f6418b = iIntValue5;
            }
            if (numM2088r8 != null) {
                int iIntValue6 = numM2088r8.intValue();
                wx0.m8384h(iIntValue6 >= 0);
                jv1Var3.f6419c = iIntValue6;
            }
            if (numM2088r9 != null) {
                int iIntValue7 = numM2088r9.intValue();
                wx0.m8384h(iIntValue7 >= 0);
                jv1Var3.f6420d = iIntValue7;
            }
            jv1 jv1Var4 = new jv1();
            jv1Var4.f6417a = jv1Var3.f6417a;
            jv1Var4.f6418b = jv1Var3.f6418b;
            jv1Var4.f6419c = jv1Var3.f6419c;
            jv1Var4.f6420d = jv1Var3.f6420d;
            iv1Var.f5830f = jv1Var4;
        }
        List listM2084n = cy0.m2084n(map, "childPolicy");
        if (listM2084n == null) {
            listM2084n = null;
        } else {
            cy0.m2079h(listM2084n);
        }
        up1 up1VarM5751I = o01.m5751I(listM2084n);
        ak2 ak2Var = up1VarM5751I.f12912a;
        if (ak2Var != null) {
            return new up1(x01.m8429h(zj2.UNAVAILABLE, "Failed to parse child in outlier_detection_experimental", ak2Var));
        }
        Object obj = up1VarM5751I.f12913b;
        if (obj == null) {
            throw new IllegalStateException();
        }
        iv1Var.f5831g = obj;
        if (obj != null) {
            return new up1(new kv1(iv1Var));
        }
        throw new IllegalStateException();
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: a */
    public final String mo1027a() {
        return "outlier_detection_experimental";
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: b */
    public final v41 mo1028b(f40 f40Var) {
        return new pv1(f40Var);
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: c */
    public final up1 mo1029c(Map map) {
        try {
            return m6871d(map);
        } catch (RuntimeException e) {
            return new up1(ak2.f309n.m241g(e).m242h("Failed parsing configuration for outlier_detection_experimental"));
        }
    }
}
