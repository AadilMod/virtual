package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hq3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final hq3 zzd;
    private int zze;
    private int zzf;
    private hd3 zzg = hd3.f4940b;
    private lq3 zzh;

    static {
        hq3 hq3Var = new hq3();
        zzd = hq3Var;
        qd3.m6731k(hq3.class, hq3Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m3825A(hq3 hq3Var, lq3 lq3Var) {
        hq3Var.zzh = lq3Var;
        hq3Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static gq3 m3826v() {
        return (gq3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static hq3 m3827w(hd3 hd3Var, md3 md3Var) {
        return (hq3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m3828z(hq3 hq3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        hq3Var.zzg = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new hq3();
        }
        if (i2 == 4) {
            return new gq3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m3829u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final lq3 m3830x() {
        lq3 lq3Var = this.zzh;
        return lq3Var == null ? lq3.m5137w() : lq3Var;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m3831y() {
        return this.zzg;
    }
}
