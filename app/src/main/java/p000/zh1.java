package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zh1 {

    /* JADX INFO: renamed from: a */
    public final xh1 f15539a;

    /* JADX INFO: renamed from: b */
    public final Map f15540b;

    /* JADX INFO: renamed from: c */
    public final Map f15541c;

    /* JADX INFO: renamed from: d */
    public final y92 f15542d;

    /* JADX INFO: renamed from: e */
    public final Object f15543e;

    /* JADX INFO: renamed from: f */
    public final Map f15544f;

    public zh1(xh1 xh1Var, HashMap map, HashMap map2, y92 y92Var, Object obj, Map map3) {
        this.f15539a = xh1Var;
        this.f15540b = li2.m5076q(map);
        this.f15541c = li2.m5076q(map2);
        this.f15542d = y92Var;
        this.f15543e = obj;
        this.f15544f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    /* JADX INFO: renamed from: a */
    public static zh1 m9213a(Map map, boolean z, int i, int i2, Object obj) {
        y92 y92Var;
        Map mapM2089s;
        y92 y92Var2;
        if (z) {
            if (map == null || (mapM2089s = cy0.m2089s(map, "retryThrottling")) == null) {
                y92Var2 = null;
            } else {
                float fFloatValue = cy0.m2087q(mapM2089s, "maxTokens").floatValue();
                float fFloatValue2 = cy0.m2087q(mapM2089s, "tokenRatio").floatValue();
                wx0.m8393q("maxToken should be greater than zero", fFloatValue > 0.0f);
                wx0.m8393q("tokenRatio should be greater than zero", fFloatValue2 > 0.0f);
                y92Var2 = new y92(fFloatValue, fFloatValue2);
            }
            y92Var = y92Var2;
        } else {
            y92Var = null;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map mapM2089s2 = map == null ? null : cy0.m2089s(map, "healthCheckConfig");
        List<Map> listM2084n = cy0.m2084n(map, "methodConfig");
        if (listM2084n == null) {
            listM2084n = null;
        } else {
            cy0.m2079h(listM2084n);
        }
        if (listM2084n == null) {
            return new zh1(null, map2, map3, y92Var, obj, mapM2089s2);
        }
        xh1 xh1Var = null;
        for (Map map4 : listM2084n) {
            xh1 xh1Var2 = new xh1(map4, z, i, i2);
            List<Map> listM2084n2 = cy0.m2084n(map4, "name");
            if (listM2084n2 == null) {
                listM2084n2 = null;
            } else {
                cy0.m2079h(listM2084n2);
            }
            if (listM2084n2 != null && !listM2084n2.isEmpty()) {
                for (Map map5 : listM2084n2) {
                    String strM2091u = cy0.m2091u(map5, "service");
                    String strM2091u2 = cy0.m2091u(map5, "method");
                    if (AbstractC0694on.m6247o(strM2091u)) {
                        wx0.m8382f(strM2091u2, "missing service name for method %s", AbstractC0694on.m6247o(strM2091u2));
                        wx0.m8382f(map, "Duplicate default method config in service config %s", xh1Var == null);
                        xh1Var = xh1Var2;
                    } else if (AbstractC0694on.m6247o(strM2091u2)) {
                        wx0.m8382f(strM2091u, "Duplicate service %s", !map3.containsKey(strM2091u));
                        map3.put(strM2091u, xh1Var2);
                    } else {
                        String strM6512a = pn1.m6512a(strM2091u, strM2091u2);
                        wx0.m8382f(strM6512a, "Duplicate method name %s", !map2.containsKey(strM6512a));
                        map2.put(strM6512a, xh1Var2);
                    }
                }
            }
        }
        return new zh1(xh1Var, map2, map3, y92Var, obj, mapM2089s2);
    }

    /* JADX INFO: renamed from: b */
    public final yh1 m9214b() {
        if (this.f15541c.isEmpty() && this.f15540b.isEmpty() && this.f15539a == null) {
            return null;
        }
        return new yh1(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zh1.class == obj.getClass()) {
            zh1 zh1Var = (zh1) obj;
            if (Objects.equals(this.f15539a, zh1Var.f15539a) && Objects.equals(this.f15540b, zh1Var.f15540b) && Objects.equals(this.f15541c, zh1Var.f15541c) && Objects.equals(this.f15542d, zh1Var.f15542d) && Objects.equals(this.f15543e, zh1Var.f15543e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f15539a, this.f15540b, this.f15541c, this.f15542d, this.f15543e);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f15539a, "defaultMethodConfig");
        y90VarM8980u.m8760d(this.f15540b, "serviceMethodMap");
        y90VarM8980u.m8760d(this.f15541c, "serviceMap");
        y90VarM8980u.m8760d(this.f15542d, "retryThrottling");
        y90VarM8980u.m8760d(this.f15543e, "loadBalancingConfig");
        return y90VarM8980u.toString();
    }
}
