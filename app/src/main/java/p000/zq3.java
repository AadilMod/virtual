package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zq3 extends qd3 {
    private static final zq3 zza;
    private int zzd;
    private br3 zze;
    private int zzf;

    static {
        zq3 zq3Var = new zq3();
        zza = zq3Var;
        qd3.m6731k(zq3.class, zq3Var);
    }

    /* JADX INFO: renamed from: v */
    public static yq3 m9230v() {
        return (yq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static zq3 m9231w(hd3 hd3Var, md3 md3Var) {
        return (zq3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m9233z(zq3 zq3Var, br3 br3Var) {
        zq3Var.zze = br3Var;
        zq3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zq3();
        }
        if (i2 == 4) {
            return new yq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m9234u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final br3 m9235x() {
        br3 br3Var = this.zze;
        return br3Var == null ? br3.m1160w() : br3Var;
    }
}
