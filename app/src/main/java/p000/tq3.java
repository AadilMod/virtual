package p000;

/* JADX INFO: loaded from: classes.dex */
public final class tq3 extends qd3 {
    private static final tq3 zza;
    private int zzd;
    private vq3 zze;
    private int zzf;

    static {
        tq3 tq3Var = new tq3();
        zza = tq3Var;
        qd3.m6731k(tq3.class, tq3Var);
    }

    /* JADX INFO: renamed from: v */
    public static sq3 m7580v() {
        return (sq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static tq3 m7581w() {
        return zza;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m7583z(tq3 tq3Var, vq3 vq3Var) {
        tq3Var.zze = vq3Var;
        tq3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new tq3();
        }
        if (i2 == 4) {
            return new sq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m7584u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final vq3 m7585x() {
        vq3 vq3Var = this.zze;
        return vq3Var == null ? vq3.m8031w() : vq3Var;
    }
}
