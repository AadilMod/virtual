package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class lk0 extends zl0 {

    /* JADX INFO: renamed from: a */
    public final kk0 f7316a;

    /* JADX INFO: renamed from: b */
    public final gx2 f7317b;

    /* JADX INFO: renamed from: c */
    public final nk0 f7318c;

    public lk0(nk0 nk0Var, kk0 kk0Var, gx2 gx2Var) {
        this.f7318c = nk0Var;
        this.f7316a = kk0Var;
        this.f7317b = gx2Var;
    }

    /* JADX INFO: renamed from: e */
    public static lk0 m5091e(nk0 nk0Var, kk0 kk0Var, gx2 gx2Var) {
        boolean zEquals = nk0Var.equals(nk0.f8512b);
        char c = 1;
        kk0 kk0Var2 = kk0.ARRAY_CONTAINS_ANY;
        kk0 kk0Var3 = kk0.ARRAY_CONTAINS;
        kk0 kk0Var4 = kk0.NOT_IN;
        kk0 kk0Var5 = kk0.IN;
        int i = 0;
        if (zEquals) {
            if (kk0Var == kk0Var5) {
                return new pa1(nk0Var, gx2Var, 0);
            }
            if (kk0Var == kk0Var4) {
                return new pa1(nk0Var, gx2Var, 1);
            }
            iw2.m4271v((kk0Var == kk0Var3 || kk0Var == kk0Var2) ? false : true, kk0Var.f6824a.concat("queries don't make sense on document keys"), new Object[0]);
            return new pa1(nk0Var, kk0Var, gx2Var);
        }
        if (kk0Var == kk0Var3) {
            return new C0342fa(nk0Var, kk0Var3, gx2Var, c == true ? 1 : 0);
        }
        if (kk0Var == kk0Var5) {
            w41 w41Var = new w41(nk0Var, kk0Var5, gx2Var);
            iw2.m4271v(rx2.m7139y(gx2Var), "InFilter expects an ArrayValue", new Object[0]);
            return w41Var;
        }
        if (kk0Var == kk0Var2) {
            C0342fa c0342fa = new C0342fa(nk0Var, kk0Var2, gx2Var, i);
            iw2.m4271v(rx2.m7139y(gx2Var), "ArrayContainsAnyFilter expects an ArrayValue", new Object[0]);
            return c0342fa;
        }
        if (kk0Var != kk0Var4) {
            return new lk0(nk0Var, kk0Var, gx2Var);
        }
        C0342fa c0342fa2 = new C0342fa(nk0Var, kk0Var4, gx2Var, 2);
        iw2.m4271v(rx2.m7139y(gx2Var), "NotInFilter expects an ArrayValue", new Object[0]);
        return c0342fa2;
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: a */
    public final String mo5092a() {
        return this.f7318c.mo5642q() + this.f7316a.f6824a + rx2.m7115a(this.f7317b);
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: b */
    public final List mo5093b() {
        return Collections.singletonList(this);
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: c */
    public final List mo5094c() {
        return Collections.singletonList(this);
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: d */
    public boolean mo3011d(kp1 kp1Var) {
        gx2 gx2VarM9255e = kp1Var.f6894e.m9255e(this.f7318c);
        kk0 kk0Var = this.f7316a;
        kk0 kk0Var2 = kk0.NOT_EQUAL;
        gx2 gx2Var = this.f7317b;
        if (kk0Var == kk0Var2) {
            return (gx2VarM9255e == null || gx2VarM9255e.m3564Y() || !m5096g(rx2.m7117c(gx2VarM9255e, gx2Var))) ? false : true;
        }
        return gx2VarM9255e != null && rx2.m7114K(gx2VarM9255e) == rx2.m7114K(gx2Var) && m5096g(rx2.m7117c(gx2VarM9255e, gx2Var));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof lk0)) {
            return false;
        }
        lk0 lk0Var = (lk0) obj;
        return this.f7316a == lk0Var.f7316a && this.f7318c.equals(lk0Var.f7318c) && this.f7317b.equals(lk0Var.f7317b);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5095f() {
        return Arrays.asList(kk0.LESS_THAN, kk0.LESS_THAN_OR_EQUAL, kk0.GREATER_THAN, kk0.GREATER_THAN_OR_EQUAL, kk0.NOT_EQUAL, kk0.NOT_IN).contains(this.f7316a);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5096g(int i) {
        kk0 kk0Var = this.f7316a;
        int iOrdinal = kk0Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            if (iOrdinal != 5) {
                                iw2.m4262l("Unknown FieldFilter operator: %s", kk0Var);
                                throw null;
                            }
                            if (i < 0) {
                                return false;
                            }
                        } else if (i <= 0) {
                            return false;
                        }
                    } else if (i == 0) {
                        return false;
                    }
                } else if (i != 0) {
                    return false;
                }
            } else if (i > 0) {
                return false;
            }
        } else if (i >= 0) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f7317b.hashCode() + ((this.f7318c.hashCode() + ((this.f7316a.hashCode() + 1147) * 31)) * 31);
    }

    public final String toString() {
        return mo5092a();
    }
}
