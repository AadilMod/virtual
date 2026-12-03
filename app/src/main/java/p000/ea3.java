package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ea3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final ea3 zzd;
    private int zze;
    private hd3 zzf = hd3.f4940b;

    static {
        ea3 ea3Var = new ea3();
        zzd = ea3Var;
        qd3.m6731k(ea3.class, ea3Var);
    }

    /* JADX INFO: renamed from: v */
    public static da3 m2623v() {
        return (da3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static ea3 m2624w(hd3 hd3Var, md3 md3Var) {
        return (ea3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m2625y(ea3 ea3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        ea3Var.zzf = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new ea3();
        }
        if (i2 == 4) {
            return new da3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m2626u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final hd3 m2627x() {
        return this.zzf;
    }
}
