package p000;

/* JADX INFO: loaded from: classes.dex */
public final class mr3 extends qd3 {
    private static final mr3 zza;
    private int zzd;
    private int zze;

    static {
        mr3 mr3Var = new mr3();
        zza = mr3Var;
        qd3.m6731k(mr3.class, mr3Var);
    }

    /* JADX INFO: renamed from: w */
    public static lr3 m5420w() {
        return (lr3) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static mr3 m5421x(hd3 hd3Var, md3 md3Var) {
        return (mr3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzd"});
        }
        if (i2 == 3) {
            return new mr3();
        }
        if (i2 == 4) {
            return new lr3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m5423u() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: v */
    public final int m5424v() {
        return this.zze;
    }
}
