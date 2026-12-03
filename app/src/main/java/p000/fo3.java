package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class fo3 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final ry0 f4083i;

    public fo3(ry0 ry0Var, vg3 vg3Var) throws GeneralSecurityException {
        mg3 mg3Var = (mg3) ry0Var.f11744d;
        if ((mg3Var == mg3.f7773d || mg3Var == mg3.f7774e) && vg3Var == null) {
            xv2.m8669l("SecretKeyAccess is required");
        }
        this.f4083i = ry0Var;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: I */
    public final hg3 mo1801I() {
        ry0 ry0Var = this.f4083i;
        return new eo3((String) ry0Var.f11742b, (pg3) ry0Var.f11745e);
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: K */
    public final Integer mo1802K() {
        return (Integer) this.f4083i.f11746f;
    }

    /* JADX INFO: renamed from: O */
    public final sa3 m3116O() {
        ry0 ry0Var = this.f4083i;
        pg3 pg3Var = (pg3) ry0Var.f11745e;
        Integer num = (Integer) ry0Var.f11746f;
        pg3 pg3Var2 = (pg3) ry0Var.f11745e;
        if (pg3Var.equals(pg3.f10319e)) {
            return sa3.m7230a(new byte[0]);
        }
        if (pg3Var2.equals(pg3.f10317c)) {
            return po3.m6555b(num.intValue());
        }
        if (pg3Var2.equals(pg3.f10318d) || pg3Var2.equals(pg3.f10320f)) {
            return po3.m6554a(num.intValue());
        }
        xv2.m8669l("Unknown output prefix type");
        return null;
    }
}
