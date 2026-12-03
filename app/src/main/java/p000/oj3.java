package p000;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class oj3 extends bi3 {

    /* JADX INFO: renamed from: i */
    public final qj3 f9104i;

    /* JADX INFO: renamed from: j */
    public final sa3 f9105j;

    /* JADX INFO: renamed from: k */
    public final Integer f9106k;

    public oj3(qj3 qj3Var, sa3 sa3Var, Integer num) {
        this.f9104i = qj3Var;
        this.f9105j = sa3Var;
        this.f9106k = num;
    }

    /* JADX INFO: renamed from: P */
    public static oj3 m5883P(qj3 qj3Var, Integer num) throws GeneralSecurityException {
        sa3 sa3VarM7230a;
        gf3 gf3Var = qj3Var.f11028b;
        if (gf3Var == gf3.f4479o) {
            if (num == null) {
                xv2.m8669l("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            sa3VarM7230a = sa3.m7230a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (gf3Var != gf3.f4480p) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(gf3Var.f4485b));
            }
            if (num != null) {
                xv2.m8669l("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            sa3VarM7230a = sa3.m7230a(new byte[0]);
        }
        return new oj3(qj3Var, sa3VarM7230a, num);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final /* synthetic */ hg3 mo1801I() {
        return this.f9104i;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return this.f9106k;
    }

    @Override // p000.bi3
    /* JADX INFO: renamed from: O */
    public final sa3 mo1065O() {
        return this.f9105j;
    }
}
