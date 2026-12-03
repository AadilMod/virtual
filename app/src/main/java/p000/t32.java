package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t32 extends ue1 {
    /* JADX INFO: renamed from: d */
    public static up1 m7416d(Map map) {
        Long lValueOf;
        List list = null;
        if (map.containsKey("subsetSize")) {
            Object obj = map.get("subsetSize");
            if (obj instanceof Double) {
                Double d = (Double) obj;
                long jLongValue = d.longValue();
                if (jLongValue != d.doubleValue()) {
                    throw new ClassCastException("Number expected to be long: " + d);
                }
                lValueOf = Long.valueOf(jLongValue);
            } else {
                if (!(obj instanceof String)) {
                    p41.m6410j("value '%s' for key '%s' is not a long integer", new Object[]{obj, "subsetSize"});
                    return null;
                }
                try {
                    lValueOf = Long.valueOf(Long.parseLong((String) obj));
                } catch (NumberFormatException unused) {
                    p41.m6410j("value '%s' for key '%s' is not a long integer", new Object[]{obj, "subsetSize"});
                    return null;
                }
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return new up1(ak2.f309n.m242h("Subset size missing in random_subsetting_experimental, LB policy config=" + map));
        }
        List listM2084n = cy0.m2084n(map, "childPolicy");
        if (listM2084n != null) {
            cy0.m2079h(listM2084n);
            list = listM2084n;
        }
        up1 up1VarM5751I = o01.m5751I(list);
        ak2 ak2Var = up1VarM5751I.f12912a;
        if (ak2Var != null) {
            return new up1(ak2.f309n.m242h("Failed to parse child in random_subsetting_experimental, LB policy config=" + map).m241g(ak2Var.m238a()));
        }
        long jLongValue2 = lValueOf.longValue();
        wx0.m8383g("Subset size must be greater than 0", jLongValue2 > 0);
        int iM8976q = yx0.m8976q(jLongValue2);
        Object obj2 = up1VarM5751I.f12913b;
        wx0.m8388l(obj2, "childConfig");
        wx0.m8393q("Subset size must be set before building the config", ((long) iM8976q) != 0);
        return new up1(new s32(iM8976q, obj2));
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: a */
    public final String mo1027a() {
        return "random_subsetting_experimental";
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: b */
    public final v41 mo1028b(f40 f40Var) {
        return new ko0(f40Var);
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: c */
    public final up1 mo1029c(Map map) {
        try {
            return m7416d(map);
        } catch (RuntimeException e) {
            return new up1(ak2.f309n.m241g(e).m242h("Failed parsing configuration for random_subsetting_experimental"));
        }
    }
}
