package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class rq3 extends qd3 {
    private static final rq3 zza;
    private int zzd;
    private int zze;
    private vq3 zzf;
    private hd3 zzg = hd3.f4940b;

    static {
        rq3 rq3Var = new rq3();
        zza = rq3Var;
        qd3.m6731k(rq3.class, rq3Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m7075A(rq3 rq3Var, vq3 vq3Var) {
        rq3Var.zzf = vq3Var;
        rq3Var.zzd |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static qq3 m7076v() {
        return (qq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static rq3 m7077w() {
        return zza;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m7078z(rq3 rq3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        rq3Var.zzg = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new rq3();
        }
        if (i2 == 4) {
            return new qq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m7079u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final vq3 m7080x() {
        vq3 vq3Var = this.zzf;
        return vq3Var == null ? vq3.m8031w() : vq3Var;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m7081y() {
        return this.zzg;
    }
}
