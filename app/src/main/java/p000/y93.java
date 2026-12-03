package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y93 extends qd3 {
    private static final y93 zza;
    private int zzd;
    private int zze;
    private ca3 zzf;
    private hd3 zzg = hd3.f4940b;

    static {
        y93 y93Var = new y93();
        zza = y93Var;
        qd3.m6731k(y93.class, y93Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m8771A(y93 y93Var, ca3 ca3Var) {
        y93Var.zzf = ca3Var;
        y93Var.zzd |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static x93 m8772v() {
        return (x93) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static y93 m8773w(hd3 hd3Var, md3 md3Var) {
        return (y93) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m8774z(y93 y93Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        y93Var.zzg = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new y93();
        }
        if (i2 == 4) {
            return new x93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m8775u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final ca3 m8776x() {
        ca3 ca3Var = this.zzf;
        return ca3Var == null ? ca3.m1369w() : ca3Var;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m8777y() {
        return this.zzg;
    }
}
