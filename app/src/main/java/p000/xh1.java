package p000;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xh1 {

    /* JADX INFO: renamed from: g */
    public static final mg3 f14415g = new mg3(4, "io.grpc.internal.ManagedChannelServiceConfig.MethodInfo", false);

    /* JADX INFO: renamed from: a */
    public final Long f14416a;

    /* JADX INFO: renamed from: b */
    public final Boolean f14417b;

    /* JADX INFO: renamed from: c */
    public final Integer f14418c;

    /* JADX INFO: renamed from: d */
    public final Integer f14419d;

    /* JADX INFO: renamed from: e */
    public final ca2 f14420e;

    /* JADX INFO: renamed from: f */
    public final b21 f14421f;

    public xh1(Map map, boolean z, int i, int i2) {
        long j;
        boolean z2;
        ca2 ca2Var;
        b21 b21Var;
        this.f14416a = cy0.m2092v(map, "timeout");
        this.f14417b = cy0.m2083m(map, "waitForReady");
        Integer numM2088r = cy0.m2088r(map, "maxResponseMessageBytes");
        this.f14418c = numM2088r;
        if (numM2088r != null) {
            wx0.m8382f(numM2088r, "maxInboundMessageSize %s exceeds bounds", numM2088r.intValue() >= 0);
        }
        Integer numM2088r2 = cy0.m2088r(map, "maxRequestMessageBytes");
        this.f14419d = numM2088r2;
        if (numM2088r2 != null) {
            wx0.m8382f(numM2088r2, "maxOutboundMessageSize %s exceeds bounds", numM2088r2.intValue() >= 0);
        }
        Map mapM2089s = z ? cy0.m2089s(map, "retryPolicy") : null;
        if (mapM2089s == null) {
            j = 0;
            ca2Var = null;
            z2 = true;
        } else {
            Integer numM2088r3 = cy0.m2088r(mapM2089s, "maxAttempts");
            wx0.m8388l(numM2088r3, "maxAttempts cannot be empty");
            int iIntValue = numM2088r3.intValue();
            wx0.m8381e(iIntValue, "maxAttempts must be greater than 1: %s", iIntValue >= 2);
            int iMin = Math.min(iIntValue, i);
            Long lM2092v = cy0.m2092v(mapM2089s, "initialBackoff");
            wx0.m8388l(lM2092v, "initialBackoff cannot be empty");
            long jLongValue = lM2092v.longValue();
            wx0.m8385i(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            Long lM2092v2 = cy0.m2092v(mapM2089s, "maxBackoff");
            wx0.m8388l(lM2092v2, "maxBackoff cannot be empty");
            long jLongValue2 = lM2092v2.longValue();
            j = 0;
            z2 = true;
            wx0.m8385i(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double dM2087q = cy0.m2087q(mapM2089s, "backoffMultiplier");
            wx0.m8388l(dM2087q, "backoffMultiplier cannot be empty");
            double dDoubleValue = dM2087q.doubleValue();
            wx0.m8382f(dM2087q, "backoffMultiplier must be greater than 0: %s", dDoubleValue > 0.0d);
            Long lM2092v3 = cy0.m2092v(mapM2089s, "perAttemptRecvTimeout");
            wx0.m8382f(lM2092v3, "perAttemptRecvTimeout cannot be negative: %s", lM2092v3 == null || lM2092v3.longValue() >= 0);
            Set setM3362p = gf2.m3362p(mapM2089s, "retryableStatusCodes");
            yx0.m8981v("retryableStatusCodes", "%s is required in retry policy", setM3362p != null);
            yx0.m8981v("retryableStatusCodes", "%s must not contain OK", !setM3362p.contains(zj2.OK));
            wx0.m8383g("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", (lM2092v3 == null && setM3362p.isEmpty()) ? false : true);
            ca2Var = new ca2(iMin, jLongValue, jLongValue2, dDoubleValue, lM2092v3, setM3362p);
        }
        this.f14420e = ca2Var;
        Map mapM2089s2 = z ? cy0.m2089s(map, "hedgingPolicy") : null;
        if (mapM2089s2 == null) {
            b21Var = null;
        } else {
            Integer numM2088r4 = cy0.m2088r(mapM2089s2, "maxAttempts");
            wx0.m8388l(numM2088r4, "maxAttempts cannot be empty");
            int iIntValue2 = numM2088r4.intValue();
            wx0.m8381e(iIntValue2, "maxAttempts must be greater than 1: %s", iIntValue2 >= 2 ? z2 : false);
            int iMin2 = Math.min(iIntValue2, i2);
            Long lM2092v4 = cy0.m2092v(mapM2089s2, "hedgingDelay");
            wx0.m8388l(lM2092v4, "hedgingDelay cannot be empty");
            long jLongValue3 = lM2092v4.longValue();
            wx0.m8385i(jLongValue3 >= j ? z2 : false, "hedgingDelay must not be negative: %s", jLongValue3);
            Set setM3362p2 = gf2.m3362p(mapM2089s2, "nonFatalStatusCodes");
            if (setM3362p2 == null) {
                setM3362p2 = Collections.unmodifiableSet(EnumSet.noneOf(zj2.class));
            } else {
                yx0.m8981v("nonFatalStatusCodes", "%s must not contain OK", !setM3362p2.contains(zj2.OK));
            }
            b21Var = new b21(iMin2, jLongValue3, setM3362p2);
        }
        this.f14421f = b21Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xh1)) {
            return false;
        }
        xh1 xh1Var = (xh1) obj;
        return Objects.equals(this.f14416a, xh1Var.f14416a) && Objects.equals(this.f14417b, xh1Var.f14417b) && Objects.equals(this.f14418c, xh1Var.f14418c) && Objects.equals(this.f14419d, xh1Var.f14419d) && Objects.equals(this.f14420e, xh1Var.f14420e) && Objects.equals(this.f14421f, xh1Var.f14421f);
    }

    public final int hashCode() {
        return Objects.hash(this.f14416a, this.f14417b, this.f14418c, this.f14419d, this.f14420e, this.f14421f);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f14416a, "timeoutNanos");
        y90VarM8980u.m8760d(this.f14417b, "waitForReady");
        y90VarM8980u.m8760d(this.f14418c, "maxInboundMessageSize");
        y90VarM8980u.m8760d(this.f14419d, "maxOutboundMessageSize");
        y90VarM8980u.m8760d(this.f14420e, "retryPolicy");
        y90VarM8980u.m8760d(this.f14421f, "hedgingPolicy");
        return y90VarM8980u.toString();
    }
}
