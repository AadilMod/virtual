package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qs1 extends ts1 {
    @Override // p000.gs2
    /* JADX INFO: renamed from: b */
    public final gx2 mo1033b(gx2 gx2Var, fr2 fr2Var) {
        double dM3550K;
        long jM3554O;
        gx2 gx2VarMo1034c = mo1034c(gx2Var);
        boolean zM7104A = rx2.m7104A(gx2VarMo1034c);
        gx2 gx2Var2 = this.f12517a;
        if (zM7104A || rx2.m7104A(gx2Var2)) {
            double dM7136v = rx2.m7136v(gx2Var2) + rx2.m7136v(gx2VarMo1034c);
            if (Double.isNaN(dM7136v)) {
                return rx2.m7135u("NaN");
            }
            if (dM7136v == Double.POSITIVE_INFINITY) {
                return rx2.m7135u("Infinity");
            }
            if (dM7136v == Double.NEGATIVE_INFINITY) {
                return rx2.m7135u("-Infinity");
            }
            if (Double.doubleToRawLongBits(dM7136v) == Double.doubleToRawLongBits(-0.0d)) {
                return rx2.m7135u("-0");
            }
            long j = (long) dM7136v;
            return ((double) j) == dM7136v ? rx2.m7135u(String.valueOf(j)) : rx2.m7135u(Double.toString(dM7136v));
        }
        long j2 = Long.MAX_VALUE;
        if (rx2.m7106C(gx2VarMo1034c)) {
            int iM3554O = (int) gx2VarMo1034c.m3555P().m7006y("__int__").m3554O();
            if (rx2.m7105B(gx2Var2)) {
                double dM3550K2 = gx2Var2.m3550K();
                fx2 fx2VarM3539b0 = gx2.m3539b0();
                fx2VarM3539b0.m3191i(dM3550K2 + ((double) iM3554O));
                return (gx2) fx2VarM3539b0.m3525b();
            }
            if (rx2.m7107D(gx2Var2)) {
                long j3 = iM3554O;
                long jM3554O2 = gx2Var2.m3554O();
                long j4 = j3 + jM3554O2;
                if (((j3 ^ j4) & (jM3554O2 ^ j4)) >= 0) {
                    j2 = j4;
                } else if (j4 >= 0) {
                    j2 = Long.MIN_VALUE;
                }
                fx2 fx2VarM3539b1 = gx2.m3539b0();
                fx2VarM3539b1.m3192j(j2);
                return (gx2) fx2VarM3539b1.m3525b();
            }
            if (!rx2.m7106C(gx2Var2)) {
                iw2.m4262l("Unexpected operand type: " + gx2Var2, new Object[0]);
                throw null;
            }
            int iM3554O2 = (int) gx2Var2.m3555P().m7006y("__int__").m3554O();
            int i = iM3554O + iM3554O2;
            if (((iM3554O2 ^ i) & (iM3554O ^ i)) < 0) {
                i = i >= 0 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            return rx2.m7137w(i);
        }
        if (!rx2.m7107D(gx2VarMo1034c) || (!rx2.m7107D(gx2Var2) && !rx2.m7106C(gx2Var2))) {
            if (rx2.m7107D(gx2VarMo1034c)) {
                double dM7136v2 = rx2.m7136v(gx2Var2) + gx2VarMo1034c.m3554O();
                fx2 fx2VarM3539b2 = gx2.m3539b0();
                fx2VarM3539b2.m3191i(dM7136v2);
                return (gx2) fx2VarM3539b2.m3525b();
            }
            double dM7136v3 = rx2.m7136v(gx2Var2) + gx2VarMo1034c.m3550K();
            fx2 fx2VarM3539b3 = gx2.m3539b0();
            fx2VarM3539b3.m3191i(dM7136v3);
            return (gx2) fx2VarM3539b3.m3525b();
        }
        long jM3554O3 = gx2VarMo1034c.m3554O();
        gx2Var2.getClass();
        if (rx2.m7107D(gx2Var2)) {
            jM3554O = gx2Var2.m3554O();
        } else if (rx2.m7106C(gx2Var2)) {
            Object obj = gx2Var2.m3555P().m7004w().get("__int__");
            obj.getClass();
            jM3554O = ((gx2) obj).m3554O();
        } else {
            if (rx2.m7105B(gx2Var2)) {
                dM3550K = gx2Var2.m3550K();
            } else {
                if (!rx2.m7104A(gx2Var2)) {
                    p41.m6413m(gx2Var2, "getLong was called with a non-numeric argument: ");
                    return null;
                }
                Object obj2 = gx2Var2.m3555P().m7004w().get("__decimal128__");
                obj2.getClass();
                String strM3557R = ((gx2) obj2).m3557R();
                strM3557R.getClass();
                dM3550K = Double.parseDouble(strM3557R);
            }
            jM3554O = (long) dM3550K;
        }
        long j5 = jM3554O3 + jM3554O;
        if (((jM3554O3 ^ j5) & (jM3554O ^ j5)) >= 0) {
            j2 = j5;
        } else if (j5 >= 0) {
            j2 = Long.MIN_VALUE;
        }
        fx2 fx2VarM3539b4 = gx2.m3539b0();
        fx2VarM3539b4.m3192j(j2);
        return (gx2) fx2VarM3539b4.m3525b();
    }

    @Override // p000.ts1, p000.gs2
    /* JADX INFO: renamed from: c */
    public final gx2 mo1034c(gx2 gx2Var) {
        if (rx2.m7111H(gx2Var)) {
            return gx2Var;
        }
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3192j(0L);
        return (gx2) fx2VarM3539b0.m3525b();
    }
}
