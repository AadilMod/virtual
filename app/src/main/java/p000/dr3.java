package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dr3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final dr3 zzd;
    private int zze;
    private hd3 zzf = hd3.f4940b;

    static {
        dr3 dr3Var = new dr3();
        zzd = dr3Var;
        qd3.m6731k(dr3.class, dr3Var);
    }

    /* JADX INFO: renamed from: v */
    public static cr3 m2358v() {
        return (cr3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static dr3 m2359w(hd3 hd3Var, md3 md3Var) {
        return (dr3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m2360y(dr3 dr3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        dr3Var.zzf = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new dr3();
        }
        if (i2 == 4) {
            return new cr3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m2361u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final hd3 m2362x() {
        return this.zzf;
    }
}
